package com.demo.comentoStatistic.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MonthLoginDto {
    private int totalCount;
    private String yearMonth;
    private Boolean isSuccess;
}
