# 개념 자가 진단

<br>
<hr>

<br>

### 1. Spring Framework와 Spring Boot의 차이는 무엇일까?

<hr>

Spring Framework는 IoC, DI, AOP, Spring MVC 등 Java 애플리케이션 개발에 필요한 핵심 기능을 제공한다.

Spring Boot는 설정이 복잡한 Spring을 더 쉽게 사용할 수 있게 자동 설정, 내장 웹 서버 등을 제공하여 개발자가 최소한의 설정으로 빠르게 애플리케이션을 실행할 수 있도록 도와준다.

<br>

### 2. IoC와 DI의 차이는 무엇인가요?

<hr>

IoC(Inversion Of Control)은 제어의 역전으로, 개발자가 직접 수행하던 객체 생성, 관리 및 의존 관계 설정 등의 제어권을 프레임워크에 위임하는 개념이다.

DI(Dependency Injection)은 의존성 주입으로, 객체가 필요로 하는 의존 객체를 직접 생성하지 않고 외부에서 전달받는 방식이다.

DI는 IoC를 실현하는 대표적인 방법 중 하나다.

<br>

### 3. Service 객체를 직접 new로 생성하지 않고 Spring에게 관리를 맡기는 이유는 무엇인가?

<hr>

Spring에게 객체 관리를 맡기면 Spring Container가 객체의 생성, 의존성 주입, 생명주기 등을 관리해 준다.

객체가 필요한 의존성을 직접 생성하지 않고 외부에서 주입받기 때문에 객체 생성에 대한 책임이 분리되며, 구현체 교체와 테스트가 쉬워진다.

또한 Spring이 관리하는 Bean은 AOP, 트랜잭션 등의 기능을 적용받을 수 있다.

<br>

### 4. Bean과 일반 Java 객체의 차이는 무엇인가?

<hr>

Spring Bean은 Spring Container에 등록되어 Spring의 관리를 받는 Java 객체이다.

일반 Java 객체는 개발자가 직접 생성하고 사용하지만, Spring Bean은 Container가 생성 및 의존성 주입, 생명주기 등을 관리한다.

모든 Spring Bean은 객체이지만, 모든 Java 객체가 Spring Bean인 것은 아니다.

<br>

### 5. Tomcat과 Spring Container는 각각 어떤 역할을 하나요?

<hr>

Tomcat은 웹 서버이자 Servlet Container로, 클라이언트의 HTTP 요청을 받고 Servlet을 실행 및 관리하며 HTTP 응답을 클라이언트에게 전달한다.

Spring Container는 Spring Bean의 생성, 의존성 주입, 생명주기 등을 관리하는 역할을 한다.

Tomcat은 웹 요청과 Servlet을 관리하고, Spring Container는 애플리케이션의 객체를 관리한다.

<br>

### 6. DispatcherServlet이 없다면 개발자는 어떤 작업을 직접 해야 할까요?

<hr>

DispatcherServlet은 Spring MVC에서 HTTP 요청을 중앙에서 받아 적절한 Controller로 전달하고, 요청 처리 결과가 응답으로 반환될 수 있도록 전체 처리 흐름을 조정하는 Front Controller이다.

DispatcherServlet을 비롯한 Spring MVC를 사용하지 않는다면 개발자는 Servlet을 직접 작성하거나 별도의 웹 프레임워크를 사용하여 URL 매핑, HTTP 메서드 구분, 요청 파라미터 처리, 응답 데이터 변환, 예외 처리 등의 작업을 구현해야 한다.

- `DispatcherServlet` : Spring MVC의 중앙 요청 처리 진입점이다. 적절한 요청 처리 대상을 찾고 실행하기 위해 다른 MVC 구성 요소에 작업을 위임한다.

<br>

### 7. @SpringBootApplication과 SpringApplication.run()은 각각 어떤 역할을 하나요?

<hr>

`@SpringBootApplication`은 Spring Boot의 핵심 설정을 활성화하는 어노테이션으로, `@SpringBootConfiguration`, `@EnableAutoConfiguration`, `@ComponentScan`을 포함한다.

`SpringApplication.run()`은 이러한 설정을 기반으로 Spring 애플리케이션을 실행하는 메서드이다. ApplicationContext를 생성하고 초기화하며 Bean 등록 및 의존성 주입을 수행하도록 하고, 웹 애플리케이션이라면 내장 웹 서버를 시작하는 과정도 진행한다.

- `@SpringBootApplication` : 어떤 설정을 사용할 것인지 정의한다.
- `SpringApplication.run()` : 해당 설정을 기반으로 실제 애플리케이션을 시작한다.

<br>

### 8. AOP와 PSA는 각각 어떤 문제를 해결하기 위해 사용하나요?

<hr>

AOP(Aspect Oriented Programming)는 여러 비즈니스 로직에서 공통적으로 사용되는 로깅, 트랜잭션, 실행 시간 측정 등의 횡단 관심사를 핵심 비즈니스 로직과 분리하는 프로그래밍 방식이다. 이를 통해 중복 코드를 줄이고 비즈니스 로직의 가독성과 유지보수성을 높일 수 있다.

PSA(Portable Service Abstraction)는 서로 다른 기술이나 구현체를 Spring이 제공하는 일관된 추상화 방식으로 사용할 수 있도록 하는 개념이다.

<br>

