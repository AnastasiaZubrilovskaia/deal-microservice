package com.zubrilovskaya.deal.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanStatementRequestDto {
    @NotNull
    @DecimalMin("200000")
    @DecimalMax("5000000")
    private BigDecimal amount;

    @NotNull
    @Min(6)
    @Max(360)
    private Integer term;

    @NotBlank
    @Pattern(regexp = "^[A-Za-zА-Яа-яЁё-]{2,30}$")
    private String firstName;

    @NotBlank
    @Pattern(regexp = "^[A-Za-zА-Яа-яЁё-]{2,30}$")
    private String lastName;

    @Pattern(regexp = "^[A-Za-zА-Яа-яЁё-]{2,30}$")
    private String middleName;

    @NotNull
    private LocalDate birthdate;

    @NotNull
    @Pattern(regexp = "^\\d{4}$")
    private String passportSeries;

    @NotNull
    @Pattern(regexp = "^\\d{6}$")
    private String passportNumber;

    @NotBlank
    @Email
    private String email;

    @JsonIgnore
    @Schema(hidden = true)
    @AssertTrue(message = "Возраст должен быть от 18 до 65 лет")
    public boolean isAgeValid() {
        if (birthdate == null) {
            return true;
        }
        int age = Period.between(birthdate, LocalDate.now()).getYears();
        return age >= 18 && age <= 65;
    }
}
