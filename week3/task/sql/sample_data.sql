-- 요청 정보
INSERT INTO statistic.requestInfo (requestID, requestCode, userID, createDate)
VALUES (1, 'L', 'AAA', '2008180520'),
       (2, 'O', 'DDD', '2004040404'),
       (3, 'L', 'BBB', '2006220920'),
       (4, 'L', 'CCC', '1906220920'),
       (5, 'L', 'AAA', '2008180520'),
       (6, 'O', 'DDD', '2004040404'),
       (7, 'L', 'BBB', '2006220920'),
       (8, 'L', 'CCC', '1906220920'),
       (9, 'L', 'EEE', '2009180520'),
       (10, 'O', 'FFF', '2004040304'),
       (11, 'L', 'GGG', '2006220820'),
       (12, 'L', 'HHH', '1906220720');

-- 사용자 정보 (임의의 데이터)
INSERT INTO statistic.user (userID, hr_organ, username)
VALUES ('AAA', 'IT', '사용자1'),
       ('BBB', 'IT', '사용자2'),
       ('CCC', 'HR', '사용자3'),
       ('DDD', 'HR', '사용자4'),
       ('EEE', 'SALES', '사용자5'),
       ('FFF', 'SALES', '사용자6'),
       ('GGG', 'IT', '사용자7'),
       ('HHH', 'SALES', '사용자8');
