package com.zubrilovskaya.deal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanOfferDto {
    @JsonProperty("statementId")
    private UUID statementId;

    @JsonProperty("requestedAmount")
    private BigDecimal requestedAmount;

    @JsonProperty("totalAmount")
    private BigDecimal totalAmount;

    @JsonProperty("term")
    private Integer term;

    @JsonProperty("monthlyPayment")
    private BigDecimal monthlyPayment;

    @JsonProperty("rate")
    private BigDecimal rate;

    @JsonProperty("isInsuranceEnabled")
    private Boolean isInsuranceEnabled;

    @JsonProperty("isSalaryClient")
    private Boolean isSalaryClient;
}
