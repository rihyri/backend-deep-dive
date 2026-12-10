# 개념 자가 진단

<br>
<hr>

<br>

### 1. ORM, JPA, Hibernate, Spring Data JPA

<hr>

- 네 가지의 역할은 각각 무엇인가요? Repository의 `save()` 메서드를 호출하면 실제 SQL을 생성하는 것은 누구인가요?

→

- `ORM` : Java 객체와 관계형 데이터베이스의 테이블을 매핑하여 객체 중심으로 데이터를 다룰 수 있도록 하는 기술이다.
- `JPA` : Java에서 ORM 및 데이터 영속성을 다루기 위한 표준 API 명세이다.
- `Hibernate` : JPA 명세를 실제로 구현한 ORM 프레임워크로, SQL 생성 및 실행, Entity 관리 등을 담당한다.
- `Spring Data JPA` : JPA를 편리하게 사용할 수 있도록 Repository 구현체와 기본 CRUD 기능 등을 제공하는 Spring Data의 모듈이다.

Repository의 `save()`를 호출하면 Spring Data JPA가 API를 이용하고, Hibernate가 실제 SQL을 생성하여 JDBC를 통해 DB에 전달된다.

<br>

### 2. Entity와 Flyway

<hr>

- Flyway로 테이블을 생성하고 관리하는 프로젝트에서 Entity에 새로운 필드를 추가했습니다. Entity만 수정하면 실제 DB에도 컬럼이 추가될까요? `ddl-auto` 설정과 연관 지어 설명해 보세요.

→

Entity에 새로운 필드를 추가한다고 해서 반드시 실제 DB에 컬럼이 추가되는 것이 아니다. Hibernate의 `ddl-auto` 설정에 따라 DB 스키마 변경 여부가 달라진다.

`ddl-auto` : `update`에서는 Hibernate가 Entity 정보를 기반으로 DB 스키마를 변경할 수 있지만, `validate`에서는 매핑과 DB 스키마의 호환 여부만 검증한다.

Flyway를 사용하는 프로젝트에서는 `validate`로 설정하고, 새로운 마이그레이션 파일을 작성하여 DB 스키마를 변경하는 것이 좋다.

<br>

### 3. JpaRepository

<hr>

- Repository 인터페이스를 작성하고 별도의 구현 클래스를 만들지 않았는데도 `save()`, `findById()` 등을 사용할 수 있는 이유는 무엇인가요?

→

Spring Data JPA는 애플리케이션 실행 시 Repository 인터페이스를 탐색하여 프록시 객체를 생성하고 Spring Bean으로 등록한다.

기본 CRUD 메서드는 Spring Data JPA가 제공하는 `SimpleJpaRepository` 구현체를 통해 실행된다.

따라서 개발자가 직접 Repository 구현 클래스를 작성하지 않아도 `save()`, `findById()`, `findAll()` 등의 메서드를 사용할 수 있다.

<br>

### 4. HikariCP

<hr>

- DB 커넥션 풀이 무엇이며, API 요청마다 새로운 DB 커넥션을 생성하는 방식과 비교했을 때 어떤 장점이 있나요?

→ 

DB 커넥션 풀은 데이터베이스 연결 객체를 생성하여 풀에 보관하고, 필요할 때마다 빌려 쓰고 반납하는 기술이다.

매번 새로운 DB 연결을 생성할 필요가 없어 네트워크 연결 및 인증 과정에서 발생하는 비용을 줄일 수 있다.

HikariCP는 이러한 커넥션 풀을 관리하는 라이브러리로, Spring Boot에서 기본적으로 사용되는 커넥션 풀 구현체이다.

<br>