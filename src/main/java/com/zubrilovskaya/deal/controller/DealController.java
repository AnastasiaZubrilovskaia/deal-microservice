package com.zubrilovskaya.deal.controller;

import com.zubrilovskaya.deal.dto.LoanOfferDto;
import com.zubrilovskaya.deal.dto.LoanStatementRequestDto;
import com.zubrilovskaya.deal.service.DealService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@Tag(name = "Микросервис заявок")
@RestController
@RequestMapping("/deal")
@RequiredArgsConstructor
public class DealController {
    private final DealService dealService;

    @Operation(summary = "Создать заявку")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Заявка создана успешно"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные")
    })
    @PostMapping("/statement")
    public ResponseEntity<List<LoanOfferDto>> createStatement(@Valid @RequestBody LoanStatementRequestDto request) {
        log.info("POST /deal/statement: сумма={}, срок={}", request.getAmount(), request.getTerm());
        return ResponseEntity.ok(dealService.createStatement(request));
    }

    @Operation(summary = "Выбрать предложение")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Кредит рассчитан успешно"),
            @ApiResponse(responseCode = "404", description = "Заявка не найдена")
    })
    @PostMapping("/offer/select")
    public ResponseEntity<Void> select(@Valid @RequestBody LoanOfferDto request) {
        log.info("POST /deal/offer/select: statementId={}", request.getStatementId());
        dealService.selectOffer(request);
        return  ResponseEntity.ok().build();
    }

}
