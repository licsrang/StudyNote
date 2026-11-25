# Day08 — Spring Boot DB 연동 · JPA 기초 (기존 Day07 진도)

- 원문: [Notion 학습 기록](https://app.notion.com/p/4100776638c18153a6e2fd3abdc07f05)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

> 31일 커리큘럼 개편: 기존 Day07 진도를 **Day08로 이동**. Day07은 Day01\~06 학습 내용과 SSAFY 강의 자료를 대조하는 별도 심화 복습일로 신설함. 아래 기존 'Day07' 표기는 원래 학습 계획에서 이관된 내용이며, 현재는 Day08에 진행함. 이전에 추가된 'SSAFY 강의 연계 심화 복습 계획'은 새 Day07 복습 페이지를 우선 적용함.

> Day07 목표: Day06에서 구현한 메모리 기반 검사 이력 API를 실제 데이터베이스에 연결하고, 서버를 재시작해도 데이터가 유지되는 구조를 이해한다.

## 학습 준비

- [ ] STS에서 기존 `inspection-api` 프로젝트 실행 확인
- [ ] JDK 17 및 Gradle 빌드 확인
- [ ] 기존 POST `/api/inspection` / GET `/api/inspection/history` 동작 확인
- [ ] Day06 Repository의 `ArrayList` 저장 구조 복습
- [ ] DB 선택 및 연결 환경 점검 (초기 실습은 H2, 이후 MySQL로 확장 가능)

## 오늘의 핵심 개념

1. **데이터 영속성(Persistence)**: JVM 메모리와 DB 저장의 차이
2. **관계형 데이터베이스와 테이블**: 검사 이력을 행(row)과 열(column)로 저장
3. **JDBC · JPA · Spring Data JPA**: Java 코드에서 DB에 접근하는 방법의 차이
4. **Entity**: `@Entity`, `@Id`, `@GeneratedValue`의 의미
5. **JpaRepository**: `save()`, `findAll()`, `findById()` 기본 기능
6. **계층 구조 유지**: Controller → Service → Repository → DB
7. **검증**: POST 저장 → GET 조회 → 애플리케이션 재시작 후 조회

## 단계별 학습 및 실습

### 1강 — 메모리 저장과 영속성

- [ ] `ArrayList`가 재시작 시 사라지는 이유 설명
- [ ] DB와 파일 저장의 차이 이해
- [ ] 이해 확인 문제 1개

**내 답안:**

**채점 및 피드백:**

### 2강 — 관계형 DB와 JPA 기초

- [ ] 테이블·행·열·기본 키 개념
- [ ] JDBC, JPA, Hibernate, Spring Data JPA 관계
- [ ] 이해 확인 문제 1개

**내 답안:**

**채점 및 피드백:**

### 3강 — DB 의존성과 설정

- [ ] Gradle에 Spring Data JPA와 H2 의존성 추가
- [ ] `application.properties`의 DB 연결 설정 이해
- [ ] 서버 실행 및 연결 확인

**실습 결과 / 오류 기록:**

**채점 및 피드백:**

### 4강 — Inspection Entity

- [ ] 검사 이력 테이블과 필드 설계
- [ ] `@Entity`, `@Id`, `@GeneratedValue` 적용
- [ ] 기존 요청 DTO(`InspectionRequest`)와 Entity의 역할 구분

**실습 결과 / 오류 기록:**

**채점 및 피드백:**

### 5강 — JpaRepository

- [ ] `JpaRepository` 인터페이스 작성
- [ ] `save()`, `findAll()` 호출 방식 이해
- [ ] 기존 `ArrayList` Repository와 차이 비교

**실습 결과 / 오류 기록:**

**채점 및 피드백:**

### 6강 — Service · Controller DB 연동

- [ ] 기존 POST 검사 저장 API를 DB 저장으로 변경
- [ ] 기존 GET 검사 이력 조회 API를 DB 조회로 변경
- [ ] HTTP 201 응답 및 JSON 결과 확인

**실습 결과 / 오류 기록:**

**채점 및 피드백:**

### 7강 — 데이터 유지 검증 및 정리

- [ ] POST로 검사 이력 2건 저장
- [ ] GET으로 전체 이력 조회
- [ ] 재시작 후에도 데이터가 남는지 확인 (파일 기반 H2 설정 필요)
- [ ] 발생한 오류와 해결 과정 정리

**실습 결과 / 오류 기록:**

**채점 및 피드백:**

## Day07 최종 점검

- [ ] IoC/DI/Bean과 Repository 역할 설명
- [ ] Entity와 DTO 차이 설명
- [ ] `JpaRepository`의 기본 메서드 설명
- [ ] JVM 메모리와 영속 DB의 차이 설명
- [ ] POST → Service → Repository → DB → GET 전체 흐름 설명

**최종 점검 답안 원문:**

**문항별 점수 및 상세 피드백:**

**Day07 최종 완료 여부:** 미진행

## 학습 진행 방식

설명 → STS 직접 코딩 → 결과 확인 → 이해 확인 문제 한 문제씩 → 10점 만점 채점 → 답안 원문과 상세 피드백을 이 페이지에 기록. 미흡한 부분은 보충 설명과 재확인 후 다음 강의로 진행.

## 필기 요약 (학습 완료 후 작성)



## 다음 학습 연결

Day08에서는 Day07 DB 연동 결과를 바탕으로 예외 처리·유효성 검사 또는 실무 API 설계로 확장한다.

## SSAFY 강의 연계 심화 복습 계획 (2026-11-09 추가)

**학습 원칙:** Day07 1\~6강을 진행할 때 SSAFY 강의와 겹치는 주제는 해당 강의 노션 요약 및 원문 eBook과 대조해 깊게 복습한다. 개념 설명 → SSAFY 자료 비교 → `inspection-api` 실습 → 이해 확인 문제 1개씩 → 10점 채점 및 원문 답안·피드백 기록. 겹치지 않는 내용은 별도 신규 학습으로 구분한다.

| Day07 강의 | SSAFY 연계 자료 | 심화 복습 포인트 |
| --- | --- | --- |
| 1강 메모리 저장·영속성 | [18주차 SQL·모델링·JDBC](https://app.notion.com/p/4060776638c181caa107d6ab365f6cd9) · [DB 관통 프로젝트와 JDBC](https://app.notion.com/p/4080776638c18132b0b5d872b54eaa95) | 메모리와 DB 저장, 트랜잭션, commit/rollback |
| 2강 관계형 DB·JPA 개념 | [DB DDL·VIEW·JOIN](https://app.notion.com/p/4080776638c18115835ff99628f70f7c) · [18주차 SQL·모델링·JDBC](https://app.notion.com/p/4060776638c181caa107d6ab365f6cd9) | 테이블·PK/FK·DDL·모델링, JDBC와 JPA의 차이. JPA 자체는 별도 신규 학습 |
| 3강 DB 의존성·설정 | [DB 관통 프로젝트와 JDBC](https://app.notion.com/p/4080776638c18132b0b5d872b54eaa95) · [19주차 Spring Boot·MyBatis](https://app.notion.com/p/4060776638c181d2a9b8d63945baad76) | 드라이버·Connection·DataSource·설정, JDBC/MyBatis/JPA의 역할 구분 |
| 4강 Entity 설계 | [18주차 SQL·모델링·JDBC](https://app.notion.com/p/4060776638c181caa107d6ab365f6cd9) | ERD·기본 키·테이블 스키마와 Java Entity 대응. JPA 애너테이션은 별도 학습 |
| 5강 JpaRepository | [DB 관통 프로젝트와 JDBC](https://app.notion.com/p/4080776638c18132b0b5d872b54eaa95) · [19주차 Spring Boot·MyBatis](https://app.notion.com/p/4060776638c181d2a9b8d63945baad76) | DAO/Repository·Mapper와 `JpaRepository` 비교. MyBatis는 JPA와 다른 기술임 |
| 6강 Service·Controller DB 연동 | [DB 관통 프로젝트와 JDBC](https://app.notion.com/p/4080776638c18132b0b5d872b54eaa95) · [19주차 Spring Boot·MyBatis](https://app.notion.com/p/4060776638c181d2a9b8d63945baad76) | Controller→Service→DAO/Repository→DB 흐름, DTO·트랜잭션·예외 처리 |

**주의:** 19주차 SSAFY 강의 자료에는 11월 9\~13일 수업 일정과 교재 요약이 포함됨. 아직 수강하지 않은 내용은 '예습/참고'로 표시하고 수강 완료로 간주하지 않는다. Day07은 JPA 실습을 유지하되 SSAFY의 JDBC/MyBatis 교재와 공통점·차이점을 비교한다.

**각 강의별 추가 기록란:** SSAFY 자료에서 복습한 핵심 개념 / 기존에 이해한 내용 / 새로 알게 된 내용 / 코드 비교 / 오답 및 재확인 / 채점 결과.

## Day08 실제 학습 기록 — 2026-11-11

**진행 원칙:** 이론 → 예제 → 한 문제씩 답변 → 10점 만점 채점 → 부족한 개념 재도전. 사용자 답안 원문과 채점 근거를 이 페이지에 누적 기록.

### 1교시 — DB 연동 필요성과 JDBC/JPA 관계 (이론 설명 완료, 이해 확인 대기)

- ArrayList는 JVM 프로세스 메모리에 저장하므로 서버 종료 시 데이터가 소실됨. 일반적인 디스크 기반 관계형 DB에 커밋된 데이터는 애플리케이션 재시작 후에도 유지됨.
- JDBC: Java의 관계형 DB 접근 표준 API.
- JPA: 객체와 관계형 DB 매핑을 위한 ORM 표준 명세.
- Hibernate: 대표적인 JPA 구현체.
- Spring Data JPA: JpaRepository 등의 추상화로 JPA 기반 데이터 접근 코드를 간소화.
- SQL 직접 실행(`INSERT INTO inspections ...`)과 Spring Data JPA의 `repository.save(entity)`를 비교. JPA를 사용해도 SQL/인덱스 지식은 중요함.

**이해 확인 문제 1/1:** (1) ArrayList에 저장한 데이터가 서버 재시작 후 사라지는 이유 (2) JPA와 Hibernate의 차이 (3) Spring Data JPA를 사용하는 이점.

**사용자 답안:** (답변 대기)

**채점 및 피드백:** (답변 후 기록)

### 1교시 · 이해 확인 문제 1/3 — 채점 완료

**문제:** 기존 검사 이력 시스템의 ArrayList 저장을 실제 데이터베이스 저장으로 변경해야 하는 가장 중요한 이유는?

**사용자 답안 (원문)**

> ArrayList에 데이터를 저장하면 서버를 종료하고 다시 실행 할 때 새로운 ArrayList가 만들어져 기존 데이터가 사라져

> DataBase를 사용할 경우 영속성 저장소이기 때문에 제대로 커밋한 데이터에 대해서는 영구적으로 데이터를 보존해서 서버를 새로 시작하더라도 데이터를 안정적으로 보관할 수 있어

**채점: 10/10 — 정답, 통과**

- ArrayList는 JVM 프로세스 메모리에 저장되어 서버 종료·재시작 시 기존 데이터가 사라진다는 설명 정확.
- 일반적인 디스크 기반 DB에 정상 커밋한 데이터는 애플리케이션 재시작 후에도 유지된다는 설명 정확.
- '제대로 커밋한 데이터'라는 조건까지 명시한 점 우수.
- 보충: 영속성이 하드웨어 장애 등 모든 데이터 손실을 방지하는 것은 아니므로 실무에서는 백업이 필요함.

**진행:** Day08 1교시 문제 1/3 통과. 다음 문제 2/3 JDBC와 JPA의 차이.

### 1교시 · 문제 2/3 — JDBC와 JPA 심화 이론 복습

**사용자 요청 (원문)**

> 잘 모르겠어 이론 조금더 자세하게 알려줘

**진행 상태:** 답안 제출 전 이론 재설명 요청. 미채점, 문제 2/3 대기.

**추가 학습 내용:**

1. Java는 객체·필드로, 관계형 DB는 테이블·행·열로 데이터를 표현함.
2. JDBC는 Java DB 접근 표준 API. PreparedStatement에 SQL과 매개변수를 지정하고 executeUpdate/executeQuery 실행, ResultSet을 Java 객체로 변환하는 코드가 필요함.
3. JPA는 객체-관계 매핑(ORM) 표준 명세. @Entity, @Table, @Id, @GeneratedValue 등으로 매핑을 정의할 수 있음.
4. Hibernate는 대표적인 JPA 구현체로 객체 상태·매핑에 따라 SQL 생성 및 실행을 담당함. JPA가 JDBC를 없애는 것이 아니라 일반적으로 JDBC를 내부에서 사용함.
5. Spring Data JPA는 JpaRepository의 save/findAll 등 편의 기능을 제공. save()의 실제 SQL과 실행 시점은 엔티티 상태·ID 전략·트랜잭션 등에 따라 달라짐.
6. JPA를 사용해도 SQL/인덱스 지식은 필요하고, 복잡한 쿼리·대량 처리에서는 SQL 직접 사용이 유리할 수 있음.

**이해 확인 예정:** JDBC는 SQL을 직접 준비·실행하고 결과 매핑을 직접 다루는 반면, JPA는 Java 객체와 테이블 매핑을 통해 반복적인 SQL·객체 변환을 자동화할 수 있다는 점 설명.

### 1교시 · JDBC/JPA 이해 확인 문제 2/3 — 재도전 채점

**문제:** `inspectionRepository.save(inspection)`에서 개발자가 INSERT SQL을 직접 작성하지 않아도 되는 이유를 선택.

**사용자 답안 (원문)**

> Day08 1교시 JDBC/JPA 이해 확인 답: B

**채점: 10/10 — 정답, 재도전 통과**

- 정답 B: JPA 구현체가 객체의 매핑 정보와 상태를 바탕으로 필요한 SQL을 생성하고 실행할 수 있기 때문.
- A 오답: 관계형 DB 내부에서는 여전히 SQL이 사용됨.
- C 오답: 모든 Java 객체가 자동으로 DB에 저장되는 것은 아님. 엔티티 매핑과 저장 작업 등이 필요함.
- Spring Data JPA의 `save()`와 Hibernate 같은 JPA 구현체의 역할을 구분하는 핵심 개념 확인.

**진행:** 문제 2/3 통과. 다음 문제 3/3은 JDBC, JPA, Hibernate, Spring Data JPA의 역할 구분.

### 1교시 · 마지막 문제 3/3 — 최종 채점

**문제:** JPA, Hibernate, Spring Data JPA의 역할을 올바르게 설명한 선택지 고르기.

**사용자 답안 (원문)**

> Day08 1교시 마지막 문제 3/3 답: B

**채점: 10/10 — 정답**

- JPA: Java 객체와 관계형 DB를 매핑하는 ORM 표준 명세.
- Hibernate: JPA 명세를 구현하는 대표적인 ORM 프레임워크.
- Spring Data JPA: JpaRepository 등 JPA 기반 Repository 개발 편의 기능 제공.
- JDBC: Java의 DB 접근 표준 API이며 JPA 구현체가 내부적으로 활용할 수 있음.

**Day08 1교시 최종 완료:** 문제 1/3 ArrayList vs DB 영속성 10/10, 문제 2/3 JPA SQL 생성 원리 10/10, 문제 3/3 기술 역할 구분 10/10. JDBC/JPA 차이 심화 설명 후 정확하게 재도전 통과. 다음 2교시 @Entity, @Id, @GeneratedValue 학습.

### 2교시 · Entity 기본키 이해 확인 문제 1/3 — 채점 완료

**문제:** `@Id`와 `@GeneratedValue(strategy = GenerationType.IDENTITY)`의 역할을 각각 설명.

**사용자 답안 (원문)**

> @Id는 이 필드가 엔티티의 기본키 라는 것을 정의해 주는 역할이고, @GeneratedValue(strategy = GenerationType.IDENTITY)는 기본 키 값을 어떻게 생성할지 정의 해주는 역할이야

**채점: 10/10 — 정답, 통과**

- `@Id`는 엔티티의 기본키 필드를 지정한다는 설명 정확.
- `@GeneratedValue`는 기본키 생성 전략을 지정한다는 설명 정확.
- 추가 설명: `GenerationType.IDENTITY`는 일반적으로 DB의 자동 증가 기능을 이용하여 기본키를 생성함. 예: 검사 이력 ID 1, 2, 3.

**진행:** Day08 2교시 문제 1/3 통과. 다음 문제 2/3은 `@Entity`와 `@Table`의 차이.

### 2교시 · Entity와 Table 이해 확인 문제 2/3 — 최초 채점 및 복습

**문제:** (1) @Entity 역할 (2) @Table(name = "inspections") 역할 (3) @Entity만 붙이고 @Table을 생략하면 엔티티 관리가 불가능한가?

**사용자 답안 (원문)**

> 1. 엔티티 클래스 라는 것을 나타냄
> 2. inspections 테이블과 연결된 엔티티 라는 것을 나타냄
> 3. 어떤 테이블에 연결해야될지 모르니까 안될 것 같아

**채점: 7/10 — 1, 2번 정답; 3번 오답**

- 1번 정답: @Entity는 클래스를 JPA 관리 엔티티로 지정.
- 2번 정답: @Table(name = "inspections")는 매핑 테이블 이름을 명시.
- 3번 오답: @Table은 필수가 아니라 선택적 애너테이션. 생략하면 JPA가 엔티티 이름을 기반으로 기본 테이블 이름을 결정함. 예: Inspection → 기본 논리 테이블명 Inspection. Spring Boot의 물리적 네이밍 전략에 따라 실제 이름이 inspection 등으로 변환될 수 있음.
- 복습 핵심: @Entity는 필수, @Table은 선택. @Table을 생략해도 엔티티 관리 가능.

**진행:** 3번 오개념에 대한 재도전 대기. 통과 후 문제 3/3으로 진행.

### 2교시 · @Table 생략 재도전 — 채점 완료

**문제:** @Entity와 @Table의 필수 여부 및 @Table 생략 시 기본 이름 규칙에 대한 올바른 설명 선택.

**사용자 답안 (원문)**

> Day08 2교시 @Table 생략 재도전 답: C

**채점: 10/10 — 정답, 재도전 통과**

- C 정답: @Entity만 있어도 JPA 엔티티로 관리할 수 있고, @Table을 생략하면 기본 테이블 이름 지정 규칙을 적용함.
- @Entity는 JPA 엔티티 지정에 필요하며, @Table은 매핑 테이블명 등을 명시하는 선택적 애너테이션.
- 최초 7/10 → 재도전 10/10. 오개념 교정 완료.

**진행:** 2교시 문제 2/3 통과. 다음 문제 3/3은 JPA 기본 생성자의 역할.

### 2교시 · JPA 기본 생성자 문제 3/3 — 최초 채점 및 심화 복습

**문제:** (1) JPA 엔티티에 매개변수 없는 생성자가 필요한 이유 (2) private 접근 수준으로 선언 가능한가?

**사용자 답안 (원문)**

> 1. 매개변수가 없는 생성자가 필요하다는건 알겠는데 이유는 모르겠어
> 2. public protected 접근수준의 기본 생성자가 필요해 private는 안돼

**채점: 5/10 — 1번 이유 미설명, 2번 정답**

- 1번: JPA 구현체가 DB 조회 결과를 엔티티 객체로 생성·복원할 수 있도록 매개변수가 없는 생성자를 요구함. 객체 생성 후 조회한 데이터로 필드 상태를 구성하는 방식으로 이해 가능. 실제 구현은 리플렉션·프록시 등 활용.
- 2번: JPA 명세상 엔티티의 매개변수 없는 생성자는 public 또는 protected여야 함. private는 표준 요구 사항에 맞지 않음. 일부 Hibernate 구현에서 private 생성자 지원 가능성과 구분.
- 실무에서는 불필요한 외부 생성 호출을 제한하는 protected 기본 생성자를 흔히 사용. 별도로 public Inspection(String result) 등 업무용 생성자를 제공할 수 있음.

**진행:** 기본 생성자가 필요한 이유 재도전 대기. 통과하면 Day08 2교시 완료.

### 2교시 · JPA 기본 생성자 문제 3/3 — 재도전 채점

**재도전 질문:** DB에서 조회한 검사 이력을 JPA가 Inspection 객체로 반환할 때 매개변수 없는 생성자가 필요한 이유는?

**사용자 답안 (원문)**

> JPA 구현체가 객체를 생성하기 위해서

**채점: 8/10 — 핵심 정답, 설명 보완 필요**

- JPA 구현체가 엔티티 객체를 생성하기 위해 기본 생성자를 요구한다는 핵심은 맞음.
- 보완할 점: DB에서 조회한 행 데이터를 엔티티 객체로 복원하는 과정에서 기본 생성자를 이용해 객체를 생성하고 조회한 필드 값으로 상태를 구성할 수 있다는 맥락까지 설명하면 완전함.
- 최초 5/10 → 재도전 8/10. 사용자 요청에 따라 오개념·불충분한 설명은 복습 후 확인.

**진행:** 한 문장 보충 재도전 대기. 통과 후 2교시 완료.

### 2교시 · JPA 기본 생성자 문제 3/3 — 최종 재도전 통과

**질문:** 'JPA 구현체는 DB에서 조회한 데이터를 Java 객체로 \_\_\_\_\_\_하기 위해 매개변수가 없는 생성자를 사용한다.' 빈칸 채우기.

**사용자 답안 (원문)**

> 복원

**최종 채점: 10/10 — 정답, 통과**

- DB에서 조회한 행 데이터를 Java 엔티티 객체로 복원하는 과정에서 JPA 구현체가 매개변수 없는 생성자를 활용할 수 있다는 원리를 확인함.
- 문제 3/3 최초 5/10 → 재도전 8/10 → 최종 10/10.

**Day08 2교시 완료:** 문제 1/3 @Id·@GeneratedValue 10/10; 문제 2/3 @Entity·@Table 최초 7/10 → 재도전 10/10; 문제 3/3 JPA 기본 생성자 최초 5/10 → 8/10 → 최종 10/10.

**다음 학습:** 3교시 Gradle에 Spring Data JPA/H2 의존성 추가, [application.properties](http://application.properties) 설정, H2의 메모리 모드와 파일 모드 차이 이해.

## Day09부터 학습 방식 변경 — 프로젝트 중심 실습

**사용자 결정:** Day08까지는 기존 이론·문제 풀이 방식으로 진행. **Day09부터는 이론 자료를 노션에 참고용으로 정리하되, 실제 학습은 개발 환경 세팅과 프로젝트 구현부터 시작.** 모르는 이론은 실습 중 사용자가 질문하는 시점에 상황에 맞춰 설명한다. 불필요한 사전 퀴즈는 진행하지 않는다.

### 프로젝트 방향

- 주제: 머신 비전 검사 경험을 활용한 **검사 이력 관리 백엔드(Inspection Management API)**.
- 개발 환경: STS, Java 17, Gradle, Spring Boot. 기존 inspection-api 프로젝트를 기반으로 진행할지 새 프로젝트로 시작할지는 실습 시작 시 현재 상태 확인 후 결정.
- 학습 목표: 단순 CRUD 예제를 넘어 실무에서 활용 가능한 수준의 구조·품질·검증을 갖추고 취업 포트폴리오에 활용할 수 있는 프로젝트 완성.

### 운영 원칙

1. 각 Day의 핵심 이론·참고 링크·예제는 노션에 정리해 두고, 수업은 바로 실습 미션으로 시작.
2. 첫 단계는 IDE/JDK/Gradle/프로젝트/DB/실행·테스트 도구 등 환경 세팅 확인.
3. **한 번에 한 단계씩** 요구사항과 완료 조건을 제시. 사용자가 직접 구현하고 실행한 결과를 확인한 후 다음 단계로 진행.
4. 오류·막힘·궁금한 개념이 생기면 사용자가 질문하고, 그 상황에 맞춰 원인 분석·필요한 이론·해결 방법을 설명.
5. 기능 동작 후 코드 리뷰: 책임 분리, 입력 검증, 예외 처리, 트랜잭션, 테스트, DB 설계, 유지보수성 등을 점진적으로 도입.
6. 노션에 구현 내역, 사용자 질문, 오류 원인, 해결 과정, 테스트 결과, 다음 미션 기록. 사용자가 요청하지 않은 완성 코드 일괄 제공은 지양.

### 단계별 프로젝트 로드맵(초안)

- 환경 세팅 및 애플리케이션 실행
- DB 연결·Entity·Repository 구성
- 검사 이력 등록/조회 API 구현 및 재시작 후 데이터 유지 검증
- 입력 검증과 공통 예외 처리
- 설비별·기간별 조회, 페이징과 정렬
- OK/NG 집계 및 통계
- 서비스 계층 트랜잭션, 테스트 코드
- MySQL 전환, 환경별 설정, 로그, API 문서, 배포 및 README 정리

**평가:** 객관식 점수보다 미션 완료 조건, 실행 결과, 코드 이해, 오류 해결 과정과 코드 품질을 중심으로 피드백. 필요할 때만 이해 확인 질문.

### Day08 · 3교시 문제 1/3 — H2 저장 방식

**문제:** Spring Boot 서버를 종료하고 다시 실행해도 기존 검사 이력을 조회하려면 어떤 H2 연결 URL을 선택해야 하는가? A `jdbc:h2:mem:inspectiondb`, B `jdbc:h2:file:./data/inspectiondb`, C 둘 다 항상 유지.

**사용자 답안 (원문):** B

**채점: 10/10 — 정답.** 파일 기반 H2 연결 URL은 디스크에 DB를 저장하므로 정상 저장된 데이터가 서버 재시작 후에도 유지된다. 메모리 기반 H2는 일반적으로 앱 종료 시 데이터가 사라진다.

**다음 문제:** `application.properties`의 `spring.datasource.url` 설정 역할 이해.

### Day08 · 3교시 문제 2/3 — DB 연결 설정

**문제:** `application.properties`의 `spring.datasource.url`은 어떤 역할인가? A 데이터베이스에 연결할 주소와 방식을 지정, B 저장할 Java 클래스 이름 지정, C HTTP 포트 지정.

**사용자 답안 (원문):** A

**채점: 10/10 — 정답.** `spring.datasource.url=jdbc:h2:file:./data/inspectiondb`는 JDBC를 이용해 H2 파일 기반 DB에 연결할 위치와 방식을 지정한다. `server.port`는 HTTP 포트 설정이고 `@Entity`는 JPA 엔티티 지정이다.

**다음 문제:** `spring.jpa.hibernate.ddl-auto=update` 설정 의미와 주의점.

### Day08 · 3교시 문제 3/3 — ddl-auto=update (최초 답안)

**문제:** `spring.jpa.hibernate.ddl-auto=update`의 의미는? A 매 실행 시 테이블/데이터 전체 삭제 후 재생성, B 엔티티 매핑에 따라 필요한 스키마 변경 시도, C DB의 모든 데이터를 자동으로 최신 값으로 수정.

**사용자 답안 (원문):** C

**채점: 0/10 — 오답. 정답 B.** `ddl-auto=update`는 Hibernate가 엔티티 매핑과 DB 스키마를 비교하여 테이블·컬럼 등 구조 변경을 시도하는 설정이다. 실제 행 데이터의 값을 자동으로 최신화하는 기능은 아니다. DDL(CREATE/ALTER/DROP 등)과 DML(INSERT/UPDATE/DELETE 등)의 차이를 설명하고 재도전 예정. 기존 데이터를 보존하려는 방향으로 동작하지만 모든 스키마 변경의 안전성을 보장하지 않으므로 운영 환경에서는 마이그레이션 도구 사용 권장.

**상태:** 3교시 문제 3/3 미통과, 복습 후 재도전 필요.

### Day08 · 3교시 문제 3/3 — 재도전 통과

**재도전 문제:** Inspection 엔티티에 machineId 필드를 추가했을 때 `spring.jpa.hibernate.ddl-auto=update` 설정이 있으면 어떤 작업을 시도하는가? A 기존 result 값을 모두 OK로 변경, B machineId에 대응하는 컬럼을 추가하는 등 스키마 변경 시도, C 기존 테이블 및 데이터 삭제 후 재생성.

**사용자 답안 (원문):** B

**채점: 10/10 — 정답.** Hibernate가 엔티티와 DB 테이블의 구조를 비교해 컬럼 추가 등 스키마 변경을 시도한다는 개념을 이해함. DDL(구조 변경)과 DML(데이터 값 변경)을 구분함.

**문제 3/3 점수 변화:** 최초 C 0/10 → 재도전 B 10/10.

**Day08 3교시 완료:** 문제 1/3 B 10/10, 문제 2/3 A 10/10, 문제 3/3 최초 C 0/10 → 재도전 B 10/10.

**다음:** Day08 4교시 Spring Data JPA — JpaRepository를 통한 저장·조회 이해.

### Day08 · 4교시 문제 1/3 — JpaRepository 기본 메서드

**문제:** JpaRepository에서 기본 제공하지 않는 메서드는? A `save()` 엔티티 저장, B `findAll()` 전체 조회, C `sendEmail()` 이메일 발송.

**사용자 답안 (원문):** C

**채점: 10/10 — 정답.** JpaRepository는 데이터 저장·조회·삭제 등의 기본 CRUD 메서드(`save`, `findAll`, `findById`, `deleteById`, `count` 등)를 제공하지만 이메일 발송 `sendEmail`은 기본 제공하지 않는다. Repository의 책임은 데이터 접근이다.

**다음 문제:** `JpaRepository<Inspection, Long>`의 두 제네릭 타입 의미.

### Day08 · 4교시 문제 2/3 — JpaRepository 제네릭 타입 (최초 답안)

**문제:** `JpaRepository<Inspection, Long>`에서 `Inspection`과 `Long`은 각각 무엇을 의미하는가? A 테이블 이름/데이터 개수, B 엔티티 타입/기본키 타입, C 컨트롤러 클래스/HTTP 응답 코드 타입.

**사용자 답안 (원문):** A

**채점: 0/10 — 오답. 정답 B.** `JpaRepository<T, ID>`에서 T는 관리할 엔티티 Java 타입이고 ID는 그 엔티티의 `@Id` 필드 타입이다. 예를 들어 `@Id private Long id;`를 가진 `Inspection` 엔티티는 `JpaRepository<Inspection, Long>`으로 선언한다. 테이블 이름은 `@Table(name=...)` 등으로 매핑할 수 있고 Long은 저장할 데이터 개수가 아니다.

**상태:** 4교시 문제 2/3 미통과. 복습 후 재도전 예정.

### Day08 · 4교시 문제 2/3 — 재도전 통과

**재도전 문제:** `@Id private String inspectionCode;`를 가진 Inspection 엔티티의 올바른 Repository 선언은? A `JpaRepository<Inspection, Long>`, B `JpaRepository<String, Inspection>`, C `JpaRepository<Inspection, String>`.

**사용자 답안 (원문):** C

**채점: 10/10 — 정답.** `JpaRepository<엔티티 타입, 기본키 타입>` 규칙을 적용해 엔티티 타입 Inspection, @Id 필드 타입 String을 정확히 선택함.

**점수 변화:** 최초 A 0/10 → 재도전 C 10/10.

**상태:** 4교시 문제 2/3 통과. 다음 문제 3/3 진행.

### Day08 · 4교시 문제 3/3 — findById 조회

**문제:** InspectionRepository가 `JpaRepository<Inspection, Long>`을 상속하고 id 1/2/3 검사 이력이 저장되어 있을 때, 기본키 2인 이력 하나를 조회할 메서드는? A `repository.findAll()`, B `repository.findById(2L)`, C `repository.save(2L)`.

**사용자 답안 (원문):** B

**채점: 10/10 — 정답.** `findById(2L)`은 Long 기본키 2에 해당하는 엔티티를 조회하며 반환 타입은 `Optional<Inspection>`이다. `findAll()`은 전체 조회, `save(entity)`는 엔티티 저장/수정에 사용한다.

**Day08 4교시 완료:** 문제 1/3 C 10/10, 문제 2/3 최초 A 0/10 → 재도전 C 10/10, 문제 3/3 B 10/10. 다음은 5교시 Controller → Service → Repository → DB 요청 처리 흐름.

### Day08 · 5교시 문제 1/3 — 비즈니스 로직의 책임

**문제:** 검사 결과가 NG일 때 관리자에게 알림을 보내는 비즈니스 규칙을 처리할 책임이 가장 적절한 계층은? A Controller, B Service, C Repository.

**사용자 답안 (원문):** B

**채점: 10/10 — 정답.** Service는 검사 결과에 따른 조건 판단 및 알림 처리 같은 비즈니스 규칙을 담당한다. Controller는 HTTP 요청/응답, Repository는 데이터 접근을 담당한다. 실제 운영 시 DB 트랜잭션과 외부 알림 실패 처리를 추가로 고려할 필요가 있다.

**다음 문제:** Controller → Service → Repository → DB 요청 처리 순서.

### Day08 · 5교시 문제 1/3 — 비즈니스 로직 계층

**문제:** 검사 결과가 NG일 때 관리자에게 알림을 보내는 비즈니스 규칙은 어느 계층이 적절한가? A Controller, B Service, C Repository.

**사용자 답안 (원문):** B

**채점: 10/10 — 정답.** 비즈니스 규칙은 Service 계층에서 담당하며, 알림 발송 자체는 별도의 알림 컴포넌트에 위임할 수 있다. Controller는 HTTP 요청·응답, Repository는 데이터 접근을 담당한다.

### Day08 · 5교시 문제 2/3 — 사전 제출 답안

**사용자 답안 (원문):** A

**상태:** 2/3 문제의 질문·선택지가 아직 제시되지 않은 상태에서 제출되었으므로 채점 보류. 문제를 제시하고 재확인 후 채점 예정.

### Day08 · 5교시 문제 2/3 — HTTP 요청 처리 계층 (최종 답안)

**문제:** `POST /api/inspections`의 JSON 요청 본문을 Java 객체로 받아 Service에 전달하는 역할은 어느 계층인가? A Controller, B Repository, C Database.

**사용자 답안 (원문):** A

**채점: 10/10 — 정답.** Controller는 HTTP 요청을 받아 `@RequestBody`로 매핑된 Java 객체를 전달받고 Service에 위임한다. JSON 역직렬화 자체는 Spring MVC의 HttpMessageConverter(보통 Jackson 기반)가 담당한다. Repository는 DB 접근, Database는 저장을 담당한다.

**상태:** 5교시 문제 1/3 B 10/10, 문제 2/3 A 10/10. 다음 문제 3/3 진행.

### Day08 · 5교시 문제 3/3 — 조회 요청 처리 흐름

**문제:** `GET /api/inspections/5` 요청이 들어올 때 조회 흐름으로 올바른 것은? A Database → Controller → Repository → Service, B Controller → Service → Repository → Database, C Controller → Database → Service → Repository.

**사용자 답안 (원문):** B

**채점: 10/10 — 정답.** Controller가 HTTP 요청을 수신하고 Service의 비즈니스 로직을 호출하며 Repository가 DB 조회를 수행한다. 조회 결과는 Database → Repository → Service → Controller 순으로 반환된다.

**Day08 5교시 완료:** 문제 1/3 B 10/10, 문제 2/3 A 10/10, 문제 3/3 B 10/10.

**다음:** 6교시 전체 흐름 복습 및 Day09 프로젝트 실습 준비.

### Day08 · 6교시 최종 점검 문제 1/3 — 최초 답안

**문제:** 검사 결과를 POST 요청으로 전달하면 DB에 저장하고 저장된 검사 이력 ID를 반환한다. Controller, Service, Repository의 역할을 설명하라.

**사용자 답안 (원문):**

> Controller는 POST 요청을 처리하고 Service에서 조회 로직을 점검하고 Repository에서 데이터를 저장 및 조회해

**채점: 7/10 — 부분 정답, 재도전 필요.** Controller의 POST 요청 처리와 Repository의 DB 저장/조회 역할은 정확함. 다만 이번 요청은 '등록'이므로 Service가 조회 로직을 점검한다고 한 부분은 부정확함. Service는 요청 데이터 검증·등록 관련 비즈니스 규칙을 처리하고 Repository의 저장 기능을 호출하며 저장된 엔티티의 ID를 반환할 수 있음. Controller는 그 결과를 HTTP 응답으로 전달함.

**상태:** 문제 1/3 미통과. Service 역할을 중심으로 짧은 재도전 예정.

### Day08 · 6교시 최종 점검 문제 1/3 — 재도전 통과

**재도전 문제:** POST /api/inspections로 새로운 검사 결과를 등록할 때 Service 역할은? A HTTP 요청 수신 및 JSON 변환, B 등록 규칙 처리 후 Repository를 호출해 저장, C DB에 직접 SQL 실행만 담당.

**사용자 답안 (원문):** B

**채점: 10/10 — 정답.** Service는 비즈니스 규칙을 처리하고 Repository를 호출해 저장을 수행하며, Controller는 HTTP 요청/응답, Repository는 데이터 접근을 담당한다.

**점수 변화:** 최초 서술형 7/10 → 재도전 B 10/10.

**상태:** Day08 6교시 최종 점검 1/3 통과. 다음 문제 2/3 진행.

### Day08 · 6교시 최종 점검 문제 2/3 — Optional과 예외 처리

**문제:** `inspectionRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("검사 이력이 없습니다."))`에서 존재하지 않는 ID 999로 조회하면? A 새 검사 이력 자동 생성, B findById 조회 실패 후 orElseThrow에서 예외 발생, C 정상 Inspection 객체 항상 반환.

**사용자 답안 (원문):** B

**채점: 10/10 — 정답.** 존재하지 않는 ID 조회 시 `findById`는 `Optional.empty()`를 반환하고 `orElseThrow`에서 `IllegalArgumentException`이 발생한다. 이 예외가 자동으로 404로 매핑되는 것은 아니며, 별도 처리하지 않으면 일반적으로 500 응답이 될 수 있다. 실무 프로젝트에서 `@RestControllerAdvice` 등을 이용해 404로 매핑하는 방법을 다룰 예정.

**상태:** 6교시 최종 점검 1/3 재도전 10/10, 2/3 10/10. 마지막 3/3 진행 예정.

## Day08 · 6교시 최종 점검 문제 3/3 — 통과 및 Day08 전체 완료

**문제:** POST로 저장하고 GET으로 조회한 H2 데이터가 Spring Boot 서버 재시작 후 사라진다. 현재 설정 `spring.datasource.url=jdbc:h2:mem:inspectiondb`, `spring.jpa.hibernate.ddl-auto=create`. 재시작 후 데이터를 유지하려면? A 메모리 DB와 create 유지, B `jdbc:h2:file:./data/inspectiondb` 및 `ddl-auto=update`, C `server.port=8081` 추가.

**사용자 답안 (원문):** B

**채점: 10/10 — 정답.** 파일 기반 H2는 디스크에 데이터를 저장하여 정상 저장된 데이터를 재시작 후 유지할 수 있고, `ddl-auto=update`는 스키마 변경을 시도하면서 기존 데이터를 보존하는 방향으로 동작한다. 반면 `mem`은 메모리 기반, `ddl-auto=create`는 시작 시 기존 스키마를 삭제하고 재생성할 수 있다. 운영에서는 Flyway 등 스키마 마이그레이션 도구 사용 권장.

**Day08 전체 학습 완료:** 1교시 JDBC/JPA/Hibernate/Spring Data JPA, 2교시 Entity/기본키/기본 생성자, 3교시 H2/DB 설정, 4교시 JpaRepository, 5교시 Controller→Service→Repository→DB, 6교시 최종 점검. 6교시 1/3 최초 7/10→재도전 10/10, 2/3 10/10, 3/3 10/10.

**Day09부터 학습 방식:** 이론은 노션 참고 자료로 남기고, STS·Java17·Gradle·Spring Boot 환경 세팅부터 검사 이력 관리 백엔드 프로젝트를 직접 구현. 한 번에 하나의 미션, 구현·실행·오류 해결·검증·코드 리뷰 방식. 사용자가 모르는 이론은 실습 중 질문할 때 설명.
