package com.demo.comentoStatistic.controller;

import com.demo.comentoStatistic.dto.YearCountDto;
import com.demo.comentoStatistic.service.StatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class StatisticController {

    @Autowired
    StatisticService statisticService;

    @RequestMapping(value="/api/v1/logins/{year}", produces = "application/json")
    @ResponseBody
    public ResponseEntity<YearCountDto> getYearLoginCount(@PathVariable("year") String year){

        return ResponseEntity.ok(statisticService.getYearLogins(year));
    }

    @RequestMapping(value="/api/v1/logins/{year}/{month}", produces = "application/json")
    @ResponseBody
    public Object getYearMonthLoginCount(@PathVariable("year") String year, @PathVariable("month") String month){

        return ResponseEntity.ok(statisticService.getYearMonthLogins(year, month));
    }

    // 월별 접속자 수(6자리), 일자별 접속자 수(8자리)
    @RequestMapping(value="/api/rest/login/{date}", produces = "application/json")
    @ResponseBody
    public Object getLoginCount(@PathVariable("date") String date){
        if (date.length() == 6) {
            return ResponseEntity.ok(statisticService.getMonthLogins(date));
        }
        if (date.length() == 8) {
            return ResponseEntity.ok(statisticService.getDateLogins(date));
        }

        return ResponseEntity.badRequest().build();
    }

    // 평균 하루 로그인 수
    @RequestMapping(value="/api/rest/login/{yearMonth}/average", produces = "application/json")
    @ResponseBody
    public Object getAverageLoginCount(@PathVariable("yearMonth") String yearMonth){

        return ResponseEntity.ok(statisticService.getAverageLogins(yearMonth));
    }

    // 휴일을 제외한 로그인 수
    @RequestMapping(value="/api/rest/login/{yearMonth}/weekday", produces = "application/json")
    @ResponseBody
    public Object getWeekdayLoginCount(@PathVariable("yearMonth") String yearMonth){

        return ResponseEntity.ok(statisticService.getWeekdayLogins(yearMonth));
    }

    // 부서별 월별 로그인 수
    @RequestMapping(value="/api/rest/login/{yearMonth}/department/{department}", produces = "application/json")
    @ResponseBody
    public Object getDepartmentLoginCount(@PathVariable("yearMonth") String yearMonth, @PathVariable("department") String department){

        return ResponseEntity.ok(statisticService.getDepartmentLogins(yearMonth, department));
    }

}
