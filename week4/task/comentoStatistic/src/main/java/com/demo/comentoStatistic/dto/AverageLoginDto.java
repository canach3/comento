package com.demo.comentoStatistic.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AverageLoginDto {
    private double averageCount;
    private String yearMonth;
    private Boolean isSuccess;
}
