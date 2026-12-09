# 개념 자가 진단

<br>
<hr>

<br>

### 1. ORM, JPA, Hibernate, Spring Data JPA

<hr>

- 네 가지의 역할은 각각 무엇인가요? Repository의 `save()` 메서드를 호출하면 실제 SQL을 생성하는 것은 누구인가요?

→

- ORM(Object-Relational Mapping) : 객체와 DB 테이블을 자동으로 매핑하여, 개발자가 SQL 없이 객체 중심으로 데이터를 다룰 수 있게 해준다.
- Hibernate : ORM 개념을 구현한 가장 대표적인 프레임워크, 개발자가 객체 중심 코드를 작성하면 Hibernate가 적절한 SQL을 생성하고 실행한다.
- JPA : 데이터베이스 영속성을 다루는 자바 기술에 대한 API 명세이다. JPA 자체는 실제 동작하지 않는다.
- Spring Data JPA : Hibernate 같은 JPA 구현체를 더 쉽게 사용할 수 있도록, Repository 인터페이스만으로도 개발이 가능하게 만든 스프링 프레임워크의 모듈

save() 메서드를 호출하면 Spring Data JPA가 받은 뒤 Hibernate(ORM)을 통해 객체와 DB가 연결된다.

<br>

### 2. Entity와 Flyway

<hr>

- Flyway로 테이블을 생성하고 관리하는 프로젝트에서 Entity에 새로운 필드를 추가했습니다. Entity만 수정하면 실제 DB에도 컬럼이 추가될까요? `ddl-auto` 설정과 연관 지어 설명해 보세요.

→

(잘 모르겠다 ㅠㅠ)

<br>

### 3. JpaRepository

<hr>

- Repository 인터페이스를 작성하고 별도의 구현 클래스를 만들지 않았는데도 `save()`, `findById()` 등을 사용할 수 있는 이유는 무엇인가요?

→

JpaRepository 인터페이스의 주요 기본 제공 메서드로 따로 정의하지 않아도 JpaRepository 인터페이스를 상속받으면 사용할 수 있다.

<br>

### 4. HikariCP

<hr>

- DB 커넥션 풀이 무엇이며, API 요청마다 새로운 DB 커넥션을 생성하는 방식과 비교했을 때 어떤 장점이 있나요?

→ 

- DB 커넥션 풀: 데이터베이스 접속 객체를 미리 여러 개 만들어, 풀(pool)에 저장해두고 필요할 때마다 빌려 쓰고 반납하는 기술이다.

매번 요청이 올 때마다 새로운 연결을 만드는 비싼 과정(TCP/IP 핸드셰이크, DB 인증 등)을 생략하여 애플리케이션의 전반적인 응답 속도와 성능을 크게 향상시킨다.

