package com.zubrilovskaya.deal;

import com.zubrilovskaya.deal.controller.DealController;
import com.zubrilovskaya.deal.dto.LoanOfferDto;
import com.zubrilovskaya.deal.service.DealService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DealController.class)
class DealControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DealService dealService;

    @Test
    void createStatement_shouldReturnOk() throws Exception {
        when(dealService.createStatement(any())).thenReturn(List.of(new LoanOfferDto()));

        mockMvc.perform(post("/deal/statement")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                          "amount": 300000,
                          "term": 12,
                          "firstName": "Иван",
                          "lastName": "Иванов",
                          "birthdate": "2000-01-01",
                          "passportSeries": "1234",
                          "passportNumber": "567890",
                          "email": "ivan@mail.ru"
                        }
                        """))
                .andExpect(status().isOk());

        verify(dealService).createStatement(any());
    }

    @Test
    void selectOffer_shouldReturnOk() throws Exception {
        mockMvc.perform(post("/deal/offer/select")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                          "statementId": "123e4567-e89b-12d3-a456-426614174000",
                          "requestedAmount": 300000,
                          "term": 12,
                          "isInsuranceEnabled": true,
                          "isSalaryClient": false
                        }
                        """))
                .andExpect(status().isOk());

        verify(dealService).selectOffer(any());
    }
}