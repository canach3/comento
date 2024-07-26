# 3주차 강의 정리

## API 가이드 문서 피드백
- 경로에 {}로 넣는 것은 Request Parameters가 아니라 Path Parameters이다.
- URL은 average-login처럼 소문자와 하이픈(-)을 사용하고, 동사는 사용하지 않는다.
- URL 앞에 /api를 붙여서 같은 API라는 걸 알 수 있게 한다.
- 평균, 휴일 제외 같은 특수한 조건은 경로 뒤로 빼거나 옵션(파라미터)으로 받는다.
  - ex) /rest/login/{yearMonth}/average
- 일자인지 연월인지 체크하는 로직도 필요하다. 숫자 8개는 일자, 6개는 연월
- 접속자 수는 중복 로그인을 허용해서 세고, 로그인 수는 로그인한 횟수를 그대로 센다.

### REST URL 규칙
- 마지막에 /를 붙이지 않는다. ex) /users/ (X) -> /users (O)
- 하는 일은 URL이 아니라 HTTP 메서드로 나타낸다. ex) /delete-user/1 (X) -> DELETE /users/1 (O)
- 파일 확장자를 넣지 않는다.
- 자원은 명사로 쓰고, 보통 복수형을 사용한다.
- 계층 관계는 /로 나타낸다. ex) /users/1/posts
- checkout, play처럼 실행을 나타낼 때는 예외로 동사를 쓰기도 한다.

## Spring MVC
- Model : 데이터
- View : 보여지는 화면
- Controller : 이 둘을 제어

### 요청이 처리되는 순서
1. DispatcherServlet이 요청을 가장 먼저 받는다. (Front Controller)
2. Handler Mapping이 어떤 Controller로 갈지 결정한다. 주로 RequestMappingHandlerMapping을 사용한다.
3. Handler Adapter가 Controller를 실행한다.
4. View Resolver가 실제로 사용할 View를 찾는다. ex) return "name" -> name.jsp
5. 화면을 응답한다.

### Filter와 Interceptor
- Filter : DispatcherServlet 전에 실행된다.
  - ex) 인코딩 필터, 로그인 정책 필터
  - 필터가 여러 개면 URL에 맞는 필터만 순서대로 실행된다. (필터 체인)
- Interceptor : DispatcherServlet 다음, Controller 전과 후에 실행된다.
  - preHandle : Controller 실행 전
  - postHandle : Controller 실행 후, 화면을 만들기 전
  - afterCompletion : 화면까지 만든 후
- 둘 다 인코딩 변환, 로그인 체크, 권한 체크, XSS 방어처럼 공통으로 필요한 작업에 사용한다.

### 에러 페이지
500 에러가 발생하면 code500 화면을 띄우도록 설정할 수 있다. 사용자가 어떤 에러인지 알 수 있다.

## web.xml
웹 애플리케이션의 설정 파일. 톰캣이 실행되면 먼저 읽는다.
- servlet : DispatcherServlet이 어떤 URL을 받을지 등록한다. ex) *.do
  - 설정 파일을 따로 지정하지 않으면 {servlet-name}-servlet.xml을 사용한다.
- listener : ContextLoaderListener를 등록한다. 공통으로 사용할 빈 설정을 읽는다.
  - 설정 파일을 따로 지정하지 않으면 WEB-INF/applicationContext.xml을 사용한다.
- filter : 필터와 필터를 적용할 URL
- session-config : 세션 유지 시간 (분 단위)
- security-constraint : 사용하지 않는 HTTP 메서드 막기
- error-page : 응답 코드에 따라 보여줄 에러 페이지

### ContextLoaderListener와 DispatcherServlet
- ContextLoaderListener (부모) : Service, DAO 같은 공통 빈
- DispatcherServlet (자식) : Controller, View 쪽

### 웹 애플리케이션이 실행되는 순서
1. 톰캣이 web.xml을 읽는다.
2. ContextLoaderListener가 만들어지고 공통 설정 파일을 읽는다.
3. 첫 번째 스프링 컨테이너(ROOT)가 만들어진다. Service, DAO가 여기에 있다.
4. 요청이 들어오면 DispatcherServlet이 만들어지고 자기 설정 파일을 읽는다. (load-on-startup을 설정하면 톰캣이 실행될 때 미리 만들어진다.)
5. 두 번째 스프링 컨테이너가 만들어지고 요청에 맞는 Controller가 실행된다.
6. Controller가 ROOT에 있는 Service, DAO를 사용해서 요청을 처리한다.

### 세션, 쿠키, 캐시
- 쿠키 : 브라우저에 저장하는 작은 데이터
- 세션 : 서버에 저장하는 사용자 정보. 유지 시간이 지나면 사라진다. ex) 로그인
- 캐시 : 자주 쓰는 데이터를 따로 저장해두고 빠르게 꺼내 쓰는 것

## AOP
- 권한 체크, 로그 남기기처럼 여러 곳에서 똑같이 쓰는 부분을 따로 뽑아서 관리하는 것
- 예전에는 xml로 설정했는데 요즘 스프링은 자바로 설정한다.

### Advice
따로 뽑아낸 공통 코드와 그 코드를 언제 실행할지 정한 것
- @Before : 메서드 실행 전
- @After : 메서드 실행 후 (성공, 에러 상관없이)
- @AfterReturning : 메서드가 성공한 후
- @AfterThrowing : 메서드에서 예외가 발생했을 때
- @Around : 메서드 실행 전과 후

### Pointcut
공통 코드를 어떤 메서드에 적용할지 정하는 것
- ex) `* com.example..*Impl.get*(..)` : Impl로 끝나는 클래스에서 get으로 시작하는 메서드

### Filter, Interceptor, AOP 비교
| | Filter | Interceptor | AOP |
|---|---|---|---|
| 실행 순서 | 1 | 2 | 3 |
| 적용 대상 | URL | URL | 메서드 |
| 설정 위치 | web.xml | xml 또는 자바 | xml 또는 자바 |

## 스프링 VS 스프링 부트
| | 스프링 (1차 과제) | 스프링 부트 (3차 과제) |
|---|---|---|
| 라이브러리 | 버전을 하나씩 직접 적음 | starter를 추가하면 버전까지 맞춰줌 |
| 설정 | web.xml, applicationContext xml 작성 | application.properties |
| 서버 | Jetty 플러그인 추가 | 톰캣이 내장되어 있음 |
| 실행 | jetty:run | main 메서드 실행 |
