package com.demo.comentoStatistic.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class DateLoginDto {
    private int totalCount;
    private String date;
    private Boolean isSuccess;
}
