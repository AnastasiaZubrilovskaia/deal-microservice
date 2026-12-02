package com.zubrilovskaya.deal.dto;

import com.zubrilovskaya.deal.entity.ApplicationStatus;
import com.zubrilovskaya.deal.entity.ChangeType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StatementStatusHistoryDto {

    private ApplicationStatus status;
    private LocalDateTime time;
    private ChangeType changeType;
}