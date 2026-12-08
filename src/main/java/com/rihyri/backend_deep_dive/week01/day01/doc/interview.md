# Week01 Day 01 - 기술 면접

<br>
<hr>

### 1. IoC와 DI의 차이점은 무엇인가요?

IoC는 객체의 생성과 관리 등의 제어권을 프레임워크에 위임하는 개념이다.

DI는 객체가 필요로 하는 의존 객체를 직접 생성하지 않고 외부에서 전달받는 방식이다.

DI는 IoC를 실현하는 대표적인 방법 중 하나이다.

<br>

### 2. 생성자 주입을 사용하는 이유는 무엇인가요?

- 객체 생성 시점에 필수 의존성을 전달받을 수 있다.
- final을 사용하여 의존 객체의 참조 변경을 방지할 수 있다.
- Spring Container 없이도 테스트용 객체를 주입하기 쉽다.

`@RequiredArgsConstructor`는 Lombok을 통해 필요한 생성자를 자동으로 만들어 준다. Spring Bean에 생성자가 하나만 존재하면 `@Autowired`를 생략해도 의존성 주입이 이루어진다.

<br>

### 3. DeliveryService는 Bean으로 등록하면서 DeliveryDto는 직접 생성하는 이유는 무엇인가요?

DeliveryService는 여러 요청에서 공통으로 사용하는 비즈니스 로직을 담당하기 때문에 Spring Bean으로 관리한다.

반면 DeliveryDto는 요청마다 서로 다른 데이터를 담는 객체이므로 Spring Container에서 관리할 필요 없이 직접 생성한다.

모든 Java 객체를 Spring Bean으로 등록할 필요는 없다.

<br>

### 4. Singleton Bean은 여러 사용자가 동시에 접근해도 안전한가요?

Singleton이라는 이유만으로 스레드 안정성이 보장되는 것은 아니다.

여러 요청이 동일한 Bean 객체를 공유하기 때문에 변경 가능한 인스턴스 변수에 요청별 데이터를 저장하면 동시성 문제가 발생할 수 있다.

현재 DeliveryService는 배송비 계산에 지역 변수를 사용하고 공유되는 가변 상태를 가지고 있지 않으므로 요청별로 독립적인 계산이 가능하다.

<br>

### 5. Tomcat과 Spring Container의 차이는 무엇인가요?

Tomcat은 HTTP 요청과 응답을 처리하고 Servlet을 실행 및 관리하는 웹 서버이자 Servlet Container이다.

Spring Container는 Bean의 생성, 의존성 주입, 생명주기 등을 관리한다.

두 Container는 관리 대상과 책임이 서로 다르다.

<br>

### 6. Spring MVC에서 HTTP 요청은 어떤 과정을 거쳐 처리되나요?

1. Tomcat이 HTTP 요청을 받는다.
2. DispatcherServlet이 요청 처리 흐름을 조정한다.
3. HandlerMapping을 통해 적절한 Controller 메서드를 찾는다.
4. HandlerAdapter를 통해 Controller 메서드를 실행한다.
5. Controller가 Service를 호출하여 비즈니스 로직을 수행한다.
6. HttpMessageConverter를 통해 반환 객체를 JSON으로 변환한다.
7. HTTP 응답을 클라이언트에게 전달한다.

<br>

### 7. @SpringBootApplication과 SpringApplication.run()의 역할은 무엇인가요?

`@SpringBootApplication`은 다음 세 가지 핵심 설정을 포함한다.

- @SpringBootConfigurations : Spring Boot 설정 클래스 지정
- @EnableAutoConfiguration : 조건에 따른 자동 설정
- @ComponentScan : Bean 등록 대상 탐색

`SpringApplication.run()`은 이러한 설정을 기반으로 ApplicationContext를 생성하고 초기화하며, Bean 생성과 의존성 주입 및 내장 웹 서버 실행 등을 진행한다.

<br>

### 8. AOP와 PSA는 각각 무엇인가요?

#### · AOP (Aspect Oriented Programming)

로깅, 트랜잭션, 실행 시간 측정 등 여러 기능에서 반복되는 공통 관심사를 비즈니스 로직과 분리하는 프로그래밍 방식이다.

#### · PSA (Portable Service Abstraction)

서로 다른 기술을 일관된 추상화 방식으로 사용할 수 있도록 하여 특정 기술의 세부 구현에 대한 의존성을 줄이는 개념이다. 대표적인 예로 Spring의 트랜잭션 추상화가 있다.

<br>

