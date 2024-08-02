package com.demo.comentoStatistic.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class DepartmentLoginDto {
    private int totalCount;
    private String department;
    private String yearMonth;
    private Boolean isSuccess;
}
