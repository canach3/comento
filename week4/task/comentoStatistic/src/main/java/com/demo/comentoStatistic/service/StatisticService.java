package com.demo.comentoStatistic.service;

import com.demo.comentoStatistic.dao.StatisticMapper;
import com.demo.comentoStatistic.dto.AverageLoginDto;
import com.demo.comentoStatistic.dto.DateLoginDto;
import com.demo.comentoStatistic.dto.DepartmentLoginDto;
import com.demo.comentoStatistic.dto.MonthLoginDto;
import com.demo.comentoStatistic.dto.YearCountDto;
import com.demo.comentoStatistic.dto.YearMonthCountDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatisticService {

    @Autowired
    StatisticMapper statisticMapper;

    public YearCountDto getYearLogins(String year){

        return statisticMapper.selectYearLogin(year);
    }

    public YearMonthCountDto getYearMonthLogins(String year, String month){

        return statisticMapper.selectYearMonthLogin(year+month);
    }

    // createDate가 yyMMddHHmm 형식이라 앞의 20을 빼고 조회한다.
    public MonthLoginDto getMonthLogins(String yearMonth){
        int totalCount = statisticMapper.selectMonthLogin(yearMonth.substring(2));

        return new MonthLoginDto(totalCount, yearMonth, true);
    }

    public DateLoginDto getDateLogins(String date){
        int totalCount = statisticMapper.selectDateLogin(date.substring(2));

        return new DateLoginDto(totalCount, date, true);
    }

    public AverageLoginDto getAverageLogins(String yearMonth){
        double averageCount = statisticMapper.selectAverageLogin(yearMonth.substring(2));

        return new AverageLoginDto(averageCount, yearMonth, true);
    }

    // 공휴일 목록을 먼저 조회한 다음 그 날짜를 제외하고 센다.
    public MonthLoginDto getWeekdayLogins(String yearMonth){
        List<String> holidays = statisticMapper.selectHolidays(yearMonth.substring(2));
        int totalCount = statisticMapper.selectWeekdayLogin(yearMonth.substring(2), holidays);

        return new MonthLoginDto(totalCount, yearMonth, true);
    }

    public DepartmentLoginDto getDepartmentLogins(String yearMonth, String department){
        int totalCount = statisticMapper.selectDepartmentLogin(yearMonth.substring(2), department);

        return new DepartmentLoginDto(totalCount, department, yearMonth, true);
    }

}
