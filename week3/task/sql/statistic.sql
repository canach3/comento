-- createDate : yyMMddHHmm, requestCode 'L' : 로그인

-- 1) 월별 접속자 수
select substr(createDate, 1, 4) as yearMonth, count(*) as totCnt
from statistic.requestInfo
where requestCode = 'L'
group by substr(createDate, 1, 4)
union
select '합계' as yearMonth, count(*) as totCnt
from statistic.requestInfo
where requestCode = 'L'
order by yearMonth;


-- 2) 일자별 접속자 수
select substr(createDate, 1, 6) as loginDate, count(*) as totCnt
from statistic.requestInfo
where requestCode = 'L'
group by substr(createDate, 1, 6)
order by loginDate;


-- 3) 평균 하루 로그인 수 (로그인 기록이 있는 날 기준)
select substr(loginDate, 1, 4) as yearMonth, avg(totCnt) as avgCnt
from (
    select substr(createDate, 1, 6) as loginDate, count(*) as totCnt
    from statistic.requestInfo
    where requestCode = 'L'
    group by substr(createDate, 1, 6)
) d
group by substr(loginDate, 1, 4)
order by yearMonth;


-- 4) 휴일을 제외한 로그인 수
-- 평일과 주말을 나눠서 조회한다. 공휴일은 4차 과제에서 처리
select substr(createDate, 1, 4) as yearMonth,
       case when dayofweek(concat('20', substr(createDate, 1, 6))) in (1, 7) then '주말'
            else '평일'
       end as dayType,
       count(*) as totCnt
from statistic.requestInfo
where requestCode = 'L'
group by yearMonth, dayType
order by yearMonth, dayType;


-- 5) 부서별 월별 로그인 수
select u.hr_organ as department, substr(r.createDate, 1, 4) as yearMonth, count(*) as totCnt
from statistic.requestInfo r
join statistic.user u on r.userID = u.userID
where r.requestCode = 'L'
group by u.hr_organ, substr(r.createDate, 1, 4)
order by department, yearMonth;
