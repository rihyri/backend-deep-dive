# 실험 및 검증

<br>
<hr>

## 실험 1. Bean 등록 제거하기

### 생각해볼 질문
- 애플리케이션이 정상적으로 실행되나요?
- 오류가 발생한다면 API 호출 시점인가요, 서버 실행 시점인가요?
- Spring은 왜 해당 객체를 찾지 못했을까요?
- 단순히 Java 클래스가 존재하는 것과 Bean으로 등록되어 있는 것은 어떤 차이가 있나요?

→

- `@Service`를 제거하면 애플리케이션이 정상적으로 실행되지 않는다.
- 오류는 API 호출 시점이 아닌 애플리케이션 실행 시점에서 발생한다.
- Spring Container에 DeliveryService가 Bean으로 등록되지 않았기 때문에 Controller에 의존성을 주입할 수 없다.
- Java 클래스만으로 존재하는 것으로는 Spring의 관리 대상이 되지 않는다.


<br>
<hr>

## 실험 2. Spring 없이 객체 생성하기 

### 생각해볼 질문
- 두 방식 모두 API가 정상적으로 동작하나요?
- 정상적으로 동작한다면 굳이 Spring을 사용해야 하는 이유는 무엇인가요?
- 배송비 계산 객체를 다른 구현체로 교체한다면 어떤 차이가 발생할까요?
- 각각의 방식에서 객체 생성과 관리의 책임은 누구에게 있나요?

→

두 방식 모두 API가 정상적으로 동작한다. 하지만 객체 생성과 관리의 책임이 다르다. 

직접 생성의 경우 책임은 Controller, 생명 주기 관리는 개발자가 담당한다.

Spring DI의 경우 객체 생성 책임은 Spring Container, 생명주기 관리 또한 Spring Container가 담당한다. Spring을 사용하면 객체 생성과 관리의 책임을 분리할 수 있어 유지보수와 테스트에 유리하다.

단, 구현체 교체의 유연성은 인터페이스 사용 등 객체 설계 방식에도 영향을 받는다.

<br>
<hr>

## 실험 3. Bean은 언제 생성 되는가?

### 생각해 볼 질문

- Bean은 HTTP 요청을 받을 때마다 생성되나요?
- API를 여러 번 호출해도 같은 객체를 사용하나요?
- 여러 요청이 하나의 Service 객체를 공유한다면 인스턴스 변수에 고객별 데이터를 저장해도 괜찮을까요?

→

Spring Bean은 기본적으로 Singleton Scope를 사용한다. 일반적인 Singleton Bean은 애플리케이션 초기화 과정에서 생성되며, 동일한 Spring Container 내에서 같은 Bean 객체를 사용한다.

따라서 HTTP 요청마다 DeliveryService 객체를 새롭게 생성하지 않는다.

<br>
<hr>

## 실험 4. Component Scan 범위 확인하기 

### 생각해 볼 질문

- Bean 등록 어노테이션이 붙어 있는데도 오류가 발생하나요? 
- Spring은 프로젝트에 존재하는 모든 Java 클래스를 탐색하나요?
- @SpringBootApplication이 붙은 클래스의 위치가 중요한 이유는 무엇인가요?

→

week01과 동일한 위치에 week2(임시) 패키지를 만든 뒤 service 코드를 옮겼더니 아래와 같은 오류가 생겼다.

```text
Parameter 0 of constructor in com.rihyri.backend_deep_dive.week01.day01.practice.controller.DeliveryController required a bean of type 'com.rihyri.backend_deep_dive.week01.day01.practice.service.DeliveryService' that could not be found.
```

day01과 동일한 위치의 패키지도 위 오류와 동일하게 나타났다.

`@Service` 어노테이션이 존재하더라도 Component Scan 범위에 포함되지 않으면 Bean으로 자동 등록되지 않는다.

기본적으로 `@SpringBootApplication`이 선언된 클래스의 패키지와 하위 패키지를 탐색하기 때문이다. 

필요하다면 `@ComponentScan`이나 `scanBasePackages`를 이용하여 탐색 범위를 변경할 수 있다.


<br>
<hr>

## 실험 5. HTTP 요청 흐름 추적하기

### 생각해 볼 질문

- HTTP 요청을 가장 먼저 받는 구성 요소는 무엇인가요?
- DispatcherServlet은 어떤 Controller 메서드를 실행해야 하는지 어떻게 알까요?
- Java 메서드의 반환 객체는 어떤 과정을 통해 JSON으로 변환될까요?
- Tomcat이 직접 배송비 계산 로직을 실행하는 것인가요?

→

```text
Tomcat : 클라이언트의 HTTP 요청 수신
                ↓
DispatcherServlet : Spring MVC 요청 처리 흐름 조정
                ↓
HandlerMapping : URL에 해당하는 Controller 메서드 탐색
                ↓
HandlerAdapter : 파라미터 변환 및 Controller 호출 지원
                ↓
DeliveryController :  요청 처리 및 Service 호출
                ↓
DeliveryService : 배송비 계산 및 DTO 변환
                ↓
HttpMessageConverter : Jackson 등을 이용하여 DTO를 JSON으로 변환
                ↓
Tomcat → Client
```

- HTTP 요청을 가장 먼저 받는 곳은? : Tomcat
- 적절한 Controller 메서드를 찾는 방법은? : HandlerMapping을 이용
- Java 객체가 JSON으로 변환되는 방법은? : HttpMessageConverter와 Jackson 등을 이용
- Tomcat이 배송비를 직접 계산하는가? : 아니다. DeliveryService가 수행한다.

<br>

