package com.zubrilovskaya.deal.client;

import com.zubrilovskaya.deal.dto.CreditDto;
import com.zubrilovskaya.deal.dto.LoanOfferDto;
import com.zubrilovskaya.deal.dto.LoanStatementRequestDto;
import com.zubrilovskaya.deal.dto.ScoringDataDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class CalculatorClient {

    private final RestClient calculatorRestClient;

    public List<LoanOfferDto> getOffers(LoanStatementRequestDto request) {
        log.info("POST /calculator/offers: запрос предложений, сумма={}, срок={}", request.getAmount(), request.getTerm());
        List<LoanOfferDto> offers = calculatorRestClient.post()
                .uri("/calculator/offers")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(new ParameterizedTypeReference<List<LoanOfferDto>>() {
                });
        log.info("POST /calculator/offers: получено предложений: {}", offers == null ? 0 : offers.size());
        return offers == null ? List.of() : offers;
    }

    public CreditDto calculate(ScoringDataDto scoringData) {
        log.info("POST /calculator/calc: полный расчёт, сумма={}, срок={}", scoringData.getAmount(), scoringData.getTerm());
        CreditDto credit = calculatorRestClient.post()
                .uri("/calculator/calc")
                .contentType(MediaType.APPLICATION_JSON)
                .body(scoringData)
                .retrieve()
                .body(CreditDto.class);
        log.info("POST /calculator/calc: расчёт получен");
        return credit;
    }
}