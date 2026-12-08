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

DeliveryService에서 @Service 어노테이션을 지우니 서버 실행 시점에서 다음과 같은 오류가 나왔다.

```text
Parameter 0 of constructor in com.rihyri.backend_deep_dive.week01.day01.practice.controller.DeliveryController required a bean of type 'com.rihyri.backend_deep_dive.week01.day01.practice.service.DeliveryService' that could not be found.
```

@Bean 객체로 등록하지 않았는데, Controller에서 의존성 주입을 하려고 하니 찾을 수 없다는 에러가 생겼다. 


<br>
<hr>

## 실험 2. Spring 없이 객체 생성하기 

### 생각해볼 질문
- 두 방식 모두 API가 정상적으로 동작하나요?
- 정상적으로 동작한다면 굳이 Spring을 사용해야 하는 이유는 무엇인가요?
- 배송비 계산 객체를 다른 구현체로 교체한다면 어떤 차이가 발생할까요?
- 각각의 방식에서 객체 생성과 관리의 책임은 누구에게 있나요?

→

두 방식 모두 API가 정상적으로 동작한다.
Spring을 통하여 의존성을 주입할 경우 Bean 생명주기를 관리해주며 의존성 주입이 끝난 뒤 안전한 초기화와 종료 시 리소스 정리를 해주어 유지보수성을 높일 수 있다.

<br>
<hr>

## 실험 3. Bean은 언제 생성 되는가?

### 생각해 볼 질문

- Bean은 HTTP 요청을 받을 때마다 생성되나요?
- API를 여러 번 호출해도 같은 객체를 사용하나요?
- 여러 요청이 하나의 Service 객체를 공유한다면 인스턴스 변수에 고객별 데이터를 저장해도 괜찮을까요?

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

Week01Day01Application 라는 day01의 메인 메서드를 따로 만들어줬기 때문에 스캔하지 못하는 위치에 있을 경우에는 오류가 나타난다.


<br>
<hr>

## 실험 5. HTTP 요청 흐름 추적하기

### 생각해 볼 질문

- HTTP 요청을 가장 먼저 받는 구성 요소는 무엇인가요?
- DispatcherServlet은 어떤 Controller 메서드를 실행해야 하는지 어떻게 알까요?
- Java 메서드의 반환 객체는 어떤 과정을 통해 JSON으로 변환될까요?
- Tomcat이 직접 배송비 계산 로직을 실행하는 것인가요?

→

DeliveryController 가 가장 처음에 받는다.
orderAmount = 30000, remoteArea = false

(디버깅 모드를 통하여 전체 과정을 살펴봤는데 질문에 대답을 못 하겠다.. 특히 Controller, Service 코드를 다 이루고 나서 마지막에는 Spring 내부 코드들이 실행되는데 코드 양이 굉장히 많아서 정리를 할 수 없었다.)