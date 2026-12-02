package com.zubrilovskaya.deal.service;

import com.zubrilovskaya.deal.client.CalculatorClient;
import com.zubrilovskaya.deal.dto.CreditDto;
import com.zubrilovskaya.deal.dto.LoanOfferDto;
import com.zubrilovskaya.deal.dto.LoanStatementRequestDto;
import com.zubrilovskaya.deal.dto.ScoringDataDto;
import com.zubrilovskaya.deal.entity.*;
import com.zubrilovskaya.deal.exception.NotFoundException;
import com.zubrilovskaya.deal.repository.ClientRepository;
import com.zubrilovskaya.deal.repository.CreditRepository;
import com.zubrilovskaya.deal.repository.StatementRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class DealService {
    private final ClientRepository clientRepository;
    private final StatementRepository statementRepository;
    private final CreditRepository creditRepository;
    private final CalculatorClient calculatorClient;

    public List<LoanOfferDto> createStatement(LoanStatementRequestDto request) {
        Client client = clientRepository.save(toClient(request));
        log.info("Клиент сохранён: clientId={}", client.getClientId());

        Statement statement = new Statement();
        statement.setClient(client);
        statement.setCreationDate(LocalDateTime.now());
        statement.changeStatus(ApplicationStatus.PREAPPROVAL, ChangeType.AUTOMATIC);
        UUID statementId = statementRepository.save(statement).getStatementId();
        log.info("Заявка сохранена: statementId={}, статус={}", statementId, ApplicationStatus.PREAPPROVAL);

        List<LoanOfferDto> offers = calculatorClient.getOffers(request);
        offers.forEach(offer -> offer.setStatementId(statementId));
        log.info("Заявка statementId={}: сформировано предложений: {}", statementId, offers.size());
        return offers;
    }

    public void selectOffer(LoanOfferDto request) {
        UUID statementId = request.getStatementId();
        log.info("Выбор предложения: statementId={}, сумма={}, срок={}",
                statementId, request.getRequestedAmount(), request.getTerm());

        Statement statement = statementRepository.findById(statementId)
                .orElseThrow(() -> new NotFoundException("Заявка не найдена"));

        statement.changeStatus(ApplicationStatus.APPROVED, ChangeType.MANUAL);
        statement.setAppliedOffer(request);
        statement = statementRepository.save(statement);
        log.info("Заявка statementId={}: предложение принято, статус={}", statementId, ApplicationStatus.APPROVED);

        CreditDto creditDto = calculatorClient.calculate(toScoringData(statement.getClient(), request));

        Credit credit = creditRepository.save(toCredit(creditDto));
        log.info("Кредит сохранён: creditId={}", credit.getCreditId());

        statement.setCredit(credit);
        statement.changeStatus(ApplicationStatus.CC_APPROVED, ChangeType.AUTOMATIC);
        statementRepository.save(statement);
        log.info("Заявка statementId={}: расчёт завершён, статус={}", statementId, ApplicationStatus.CC_APPROVED);
    }

    private Client toClient(LoanStatementRequestDto request) {
        Client client = new Client();
        client.setLastName(request.getLastName());
        client.setFirstName(request.getFirstName());
        client.setMiddleName(request.getMiddleName());
        client.setBirthDate(request.getBirthdate());
        client.setEmail(request.getEmail());
        client.setPassport(new Passport(request.getPassportSeries(), request.getPassportNumber()));
        return client;
    }

    private ScoringDataDto toScoringData(Client client, LoanOfferDto offer) {
        return ScoringDataDto.builder()
                .amount(offer.getRequestedAmount())
                .term(offer.getTerm())
                .firstName(client.getFirstName())
                .lastName(client.getLastName())
                .middleName(client.getMiddleName())
                .birthdate(client.getBirthDate())
                .passportSeries(client.getPassport().getSeries())
                .passportNumber(client.getPassport().getNumber())
                .isInsuranceEnabled(offer.getIsInsuranceEnabled())
                .isSalaryClient(offer.getIsSalaryClient())
                .build();
    }

    private Credit toCredit(CreditDto dto) {
        Credit credit = new Credit();
        credit.setAmount(dto.getAmount());
        credit.setTerm(dto.getTerm());
        credit.setMonthlyPayment(dto.getMonthlyPayment());
        credit.setRate(dto.getRate());
        credit.setPsk(dto.getPsk());
        credit.setPaymentSchedule(dto.getPaymentSchedule());
        credit.setInsuranceEnabled(dto.getIsInsuranceEnabled());
        credit.setSalaryClient(dto.getIsSalaryClient());
        return credit;
    }
}
