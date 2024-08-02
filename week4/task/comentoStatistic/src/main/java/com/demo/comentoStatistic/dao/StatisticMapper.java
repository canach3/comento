package com.demo.comentoStatistic.dao;

import com.demo.comentoStatistic.dto.YearCountDto;
import com.demo.comentoStatistic.dto.YearMonthCountDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StatisticMapper {
    YearCountDto selectYearLogin(String year);
    YearMonthCountDto selectYearMonthLogin(String yearMonth);

    int selectMonthLogin(String yearMonth);
    int selectDateLogin(String date);
    double selectAverageLogin(String yearMonth);
    List<String> selectHolidays(String yearMonth);
    int selectWeekdayLogin(@Param("yearMonth") String yearMonth, @Param("holidays") List<String> holidays);
    int selectDepartmentLogin(@Param("yearMonth") String yearMonth, @Param("department") String department);
}
