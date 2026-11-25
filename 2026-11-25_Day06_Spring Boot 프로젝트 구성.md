# Day06 — Spring Boot 프로젝트 구성 (11월 7일 · 선행 학습)

- 원문: [Notion 학습 기록](https://app.notion.com/p/40e0776638c1811c86aef826c2b8583a)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

## 학습 목표

- Spring Boot가 무엇인지, Spring Framework와 어떤 관계인지 설명한다.
- Spring Initializr로 Java 기반 프로젝트를 생성하고 실행할 수 있다.
- @SpringBootApplication과 내장 서버의 역할을 이해한다.
- Controller의 @RestController, @GetMapping으로 첫 조회 API를 구현한다.
- 브라우저 또는 API 클라이언트에서 GET /api/health 응답을 확인한다.

## 1. 핵심 개념

**Spring Framework**: Java 애플리케이션 개발을 지원하는 프레임워크. DI 등 다양한 기능을 제공한다.

**Spring Boot**: Spring 기반 애플리케이션을 빠르게 시작할 수 있도록 자동 설정, 스타터 의존성, 내장 서버 실행 등을 지원한다.

**@SpringBootApplication**: 자동 설정 및 컴포넌트 탐색을 활성화하는 애플리케이션 진입점용 어노테이션이다.

**@RestController**: HTTP 요청을 처리하고 메서드 반환값을 응답 본문에 작성하는 컨트롤러에 사용한다.

**@GetMapping**: HTTP GET 요청을 특정 경로의 메서드에 연결한다.

## 2. 프로젝트 준비

1. [https://start.spring.io/](https://start.spring.io/) 에서 Gradle - Groovy, Java, Spring Boot 안정 버전, Java 17 이상을 선택한다.
2. Group: com.example, Artifact: inspection-api, Dependencies: Spring Web.
3. IDE에서 프로젝트를 열고 JDK 및 Gradle 설정을 확인한다.
4. 메인 클래스의 main 메서드를 실행하거나 터미널에서 `./gradlew bootRun` (Windows: `gradlew.bat bootRun`)을 실행한다.
5. 기본 포트 8080에서 서버가 실행되는지 확인한다.

## 3. 첫 API 실습

```java
package com.example.inspectionapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/api/health")
    public String health() {
        return "OK";
    }
}
```

- 위 클래스는 메인 클래스와 같은 패키지 또는 하위 패키지에 둔다.
- 브라우저에서 `http://localhost:8080/api/health`를 열어 `OK` 응답을 확인한다.

## 4. 학습 문제 및 채점 기록

문제를 하나씩 풀고, 원본 답안·10점 만점 채점·피드백·재도전 이력을 이 섹션 아래에 누적한다. 오답 개념은 이해가 확인될 때까지 복습한다.

### 문제 1 — Spring과 Spring Boot 기초

1. Spring Boot가 Spring Framework에 비해 프로젝트 시작을 쉽게 해 주는 이유를 두 가지 설명하시오.
2. `@RestController`의 역할을 설명하시오.
3. `@GetMapping("/api/health")`는 어떤 요청을 처리하는가?
4. `http://localhost:8080/api/health`에 접속하면 예시 코드에서 어떤 응답을 받는가?

## 5. 완료 체크리스트

- [ ] Spring Boot와 Spring Framework의 관계 설명
- [ ] 프로젝트 생성 및 서버 실행
- [ ] GET /api/health 구현 및 응답 확인
- [ ] 개념 문제 및 최종 점검 통과
- [ ] 원본 답안·피드백 기록 완료

## 문제 1 — 최초 답안 및 피드백

**사용자 답안 (원문)**

1. 모르겠어 개념에서 안알려주지 않았어? 개념 내용이 너무 부족한데..
2. HTTP 요청을 처리하고 응답을 반환하는 클래스로 등록하는 역할
3. /api/health 경로로 들어오느는 GET 요청을 처리함
4. OK

**채점: 7/10점 — 1번 개념 보충 필요**

- 1번 (0/3): 미답변. 앞선 학습 설명에서 Spring Boot의 편의성을 구체적인 예시로 충분히 가르치지 못했으므로 상세 개념 보충 후 재도전 진행.
- 2번 (3/3): @RestController의 역할을 정확히 설명함.
- 3번 (2/2): @GetMapping("/api/health")가 해당 경로의 GET 요청을 처리한다는 설명이 정확함.
- 4번 (2/2): health()의 반환 문자열은 OK. 정답.

**보충 개념:** Spring Boot는 Spring Framework를 기반으로 (1) 자동 설정(Auto Configuration)으로 필요한 설정을 줄이고, (2) Starter 의존성으로 라이브러리 조합을 쉽게 하며, (3) 내장 웹 서버를 통해 별도 서버 설치 없이 애플리케이션을 실행할 수 있도록 돕는다. Spring Boot는 Spring Framework를 대체하지 않는다.

**진행:** 문제 1-A에서 Spring Boot의 장점을 쉽게 재확인. 통과 전 문제 2로 이동하지 않음.

## 문제 1-A — Spring Boot 장점 복습 · 최종 통과

**사용자 답안 (원문)**

1. 자동 설정
2. 웹 개발 관련 라이브러리를 편리하게 추가
3. 별도 웹 서버 설치 없이 애플리케이션 실행
4. 별도의 Tomcat 설치 없이 서버 시작 가능, 라이브러리를 편하게 추가 가능

**채점: 10/10점 — 문제 1 최종 통과**

- 1번 (2/2): Auto Configuration은 포함된 라이브러리와 환경을 기반으로 적절한 기본 설정을 구성함. 정답.
- 2번 (2/2): Spring Boot Starter로 웹 개발 관련 의존성을 편리하게 추가함. 정답.
- 3번 (2/2): 내장 서버로 별도 Tomcat 설치 없이 실행 가능. 정답.
- 4번 (4/4): 내장 서버와 라이브러리 관리라는 두 가지 장점을 정확하게 설명함. 자동 설정도 추가 장점으로 기억하면 좋음.

**문제 1 완료:** 최초 7/10점 → 보충 학습 → 복습 10/10점. 다음 단계: 문제 2 — Spring Boot 프로젝트 구조 및 실행 흐름.

## 문제 2 — Spring Boot 프로젝트 구조 · 최종 통과

**사용자 답안 (원문)**

1. [SpringApplication.run](http://SpringApplication.run)()
2. [application.properties](http://application.properties)
3. build.gradle
4. SpringBoot의 자동설정과 컴포넌트 탐색을 활성화해

**채점: 10/10점 — 문제 2 통과**

- 1번 (2/2): [SpringApplication.run](http://SpringApplication.run)()은 Spring Boot 애플리케이션을 시작하는 메서드. 정답.
- 2번 (2/2): [application.properties](http://application.properties)에서 server.port 등 애플리케이션 설정을 변경할 수 있음. 정답.
- 3번 (2/2): Gradle 프로젝트의 build.gradle에서 의존성을 관리함. 정답.
- 4번 (4/4): @SpringBootApplication이 자동 설정과 컴포넌트 탐색을 활성화한다는 핵심을 정확하게 설명함. 보충: @SpringBootConfiguration, @EnableAutoConfiguration, @ComponentScan을 결합한 어노테이션.

**문제 2 완료:** 다음 단계 Spring Initializr 프로젝트 생성 및 첫 GET /api/health API 실행 실습. 실습 실행 결과를 확인한 후 완료 처리.

## 실습 1 — 진행 상태 기록 (STS 환경)

**사용자 제출 원문**

Day06 실습 1 결과: 아직 실행하지 못함

실습 메모: Spring Tools for Eclipse 프로그램에서는 어떻게 해야해?

**현재 상태:** 미완료 — Spring Boot 프로젝트 생성 및 GET /api/health 실행 대기. 실행 성공 여부 미확인.

**STS 실습 안내**

1. File → New → Spring Starter Project (없으면 File → New → Other... → Spring → Spring Starter Project).
2. Name/Artifact: inspection-api, Group: com.example, Package: com.example.inspectionapi, Gradle - Groovy, Java 17, Jar, 안정적인 Spring Boot 버전, Spring Web 의존성.
3. src/main/java의 com.example.inspectionapi 패키지에 [HealthController.java](http://HealthController.java) 생성. @RestController 클래스와 @GetMapping("/api/health") 메서드로 "OK" 반환.
4. [InspectionApiApplication.java](http://InspectionApiApplication.java) 우클릭 → Run As → Spring Boot App (또는 Java Application).
5. [http://localhost:8080/api/health](http://localhost:8080/api/health) 접속하여 OK 응답 확인.

**다음 확인:** 프로젝트 생성 여부, Console 실행 로그 및 브라우저 응답을 확인한 뒤 실습 완료 처리. 문제 3으로는 아직 진행하지 않음.

## Day06 기초 재학습 — 1강 이해 확인 문제 1 (2026-11-05)

**문제:** Spring Framework와 Spring Boot의 차이를 본인의 말로 설명해 봐.

**사용자 답안 (원문)**

> Spring은 애플리케이션을 개발할때 사용하는 도구고 SpringBoot는 Spring을 사용하기 편하게 만들어주는 도구야 예를들면 Starter 의존성, 내장 웹 서버, 자동 설정을 제공해

**채점: 10/10점 — 통과**

- Spring의 역할 이해: 3/3
- Spring Boot의 목적 이해: 3/3
- Spring Boot 핵심 기능 3가지: 4/4

**피드백:** Spring은 Java 애플리케이션 개발 프레임워크로 객체 관리, 의존성 주입 등 핵심 기능을 제공함. Spring Boot는 Spring Framework를 기반으로 자동 설정, Starter 의존성, 내장 웹 서버 등을 통해 개발과 실행을 간소화함. 세 가지 핵심 기능을 정확히 제시했음.

**다음 학습:** 2강 IoC·DI·Bean. 기존 서버 실행 실습은 별도로 확인할 때까지 미완료 상태 유지.

## Day06 2강 — IoC·DI·Bean 실습 결과 (2026-11-05)

**사용자 결과 보고 (원문)**

> 8080 열어서 검사 결과:OK 나오는거 확인했어

**상태: 실습 성공 / 완료 (사용자 브라우저 확인 기준)**

- 실행 환경: Spring Tools for Eclipse (STS), Spring Boot 프로젝트 inspection-api
- 이전 오류: Port 8080 was already in use. 기존 서버 중복 실행 여부 및 포트 변경 방법 안내 후 재확인.
- 확인된 응답: [localhost:8080](http://localhost:8080)에서 `검사 결과: OK` 출력.
- 실습 코드: `@Service`가 적용된 InspectionService의 `getInspectionResult()`가 문자열을 반환하고, `@RestController`가 적용된 InspectionController가 생성자 주입으로 Service를 전달받아 `GET /api/inspection`에서 반환하도록 작성한 예제.
- 학습 포인트: Bean 등록, 생성자 DI, Controller → Service 호출, GET API 응답.

**다음 단계:** 실습 기반 IoC·DI·Bean 이해 확인 문제를 한 문제씩 출제하고 10점 만점 채점. 실습 실행 성공과 개념 평가 점수는 구분하여 기록.

## Day06 2강 — 실습 기반 이해 확인 문제 2 (2026-11-05)

**문제:** `InspectionController`에서 `new InspectionService()`를 작성하지 않아도 Service를 사용할 수 있는 이유를 Bean, DI, Spring 컨테이너 개념으로 설명하기.

**사용자 답안 (원문)**

> Spring에서 Bean을 생성하여 InspectionController에 전달해주기 때문이야(의존성 주입)

> Spring 컨테이너는 어떤건지 잘 모르겠어

**채점: 8/10점 — 보충 학습 및 재확인 필요**

- Bean 생성 및 관리 이해: 3/3
- DI(의존성 주입) 이해: 4/4
- Spring 컨테이너 이해: 1/3

**피드백:** Bean을 생성하고 Controller에 전달하는 생성자 주입의 핵심은 이해했음. Spring 컨테이너의 정의와 역할은 미숙하다고 스스로 밝혀 보충 설명 제공. Spring 컨테이너는 ApplicationContext 등으로 접근하는 Bean 관리 환경으로, Bean 생성·등록·생명주기 관리·의존성 연결을 수행함. `@Service`와 `@RestController`가 컴포넌트 스캔 대상이 되고, 컨테이너가 InspectionService Bean을 InspectionController 생성자에 주입하는 흐름을 예제로 설명함.

**진행:** 보충 설명 후 Spring 컨테이너 중심의 짧은 재확인 문제를 풀고 다음 단계 진행 예정.

## Day06 2강 — Spring 컨테이너 보충 확인 재시험 (2026-11-05)

**문제:** Spring 컨테이너가 @Service InspectionService 및 @RestController InspectionController의 객체를 어떻게 관리하고 주입하는지 설명하기.

**사용자 답안 (원문)**

> @Service와 @RestController 에서 생성된 Bean이 Spring 컨테이너에 저장되고 InspectionService service로 전달받아 의존성을 주입해줘

**채점: 10/10점 — 통과**

- Bean과 Spring 컨테이너 관계 이해: 4/4
- 의존성 주입 과정 이해: 4/4
- Spring 애너테이션의 역할 이해: 2/2

**피드백:** Spring 컨테이너가 Bean을 관리하고 생성자 매개변수에 InspectionService를 주입하는 관계를 정확히 설명함. 다만 `@Service`와 `@RestController` 애너테이션이 객체를 직접 생성하는 것이 아니라, Spring의 컴포넌트 스캔 및 컨테이너가 해당 클래스를 찾아 Bean으로 생성·등록한다는 점을 정교화함.

**다음 단계:** Spring 컨테이너에서 실제 Bean을 조회하는 STS 실습 진행. 실습 결과는 아직 미확인.

## Day06 2강 — 실습 2 Bean 조회 결과 (2026-11-05)

**사용자 제출 원문**

> Day06 2강 실습 2 Bean 조회 결과: 성공
> 
> 메모: ApplicationContext context =
> 
> [SpringApplication.run](http://SpringApplication.run)(
> 
> InspectionApiApplication.class, args
> 
> );
> 
> 에서 ApplicationContext를 반환하는게 아니라 InspectionApiApplication를 반환하는거 아냐?

**실습 상태: 성공 / 완료 (사용자 확인)**

- Spring Boot 실행 후 `ApplicationContext`를 통해 `InspectionService` Bean 조회 성공.
- 질문: `InspectionApiApplication.class`가 반환되는 것이 아닌지 확인 요청.
- 설명: `InspectionApiApplication.class`는 `SpringApplication.run(...)`의 첫 번째 인자이며 반환값이 아님. `run()`의 반환 타입은 `ConfigurableApplicationContext`이고 `ApplicationContext`를 확장하므로 `ApplicationContext context = ...`에 할당 가능.
- 확인 예제: `context.getClass().getName()` 출력으로 실제 컨테이너 구현 클래스 확인 가능.

**다음 단계:** `@Component`, `@Service`, `@Repository`의 역할과 차이를 학습하고 실습 진행. 실습 2 완료로 기록.

## Day06 3강 — @Component Bean 등록 실습 결과 (2026-11-05)

**사용자 제출 원문**

> Day06 3강 @Component Bean 등록 실습 결과: 성공

> 메모: 없음

**실습 상태: 성공 / 완료 (사용자 확인)**

- `InspectionFormatter`에 `@Component`를 적용하여 컴포넌트 스캔을 통한 Bean 등록 실습.
- `ApplicationContext.getBean(InspectionFormatter.class)`로 Bean을 조회하고 `formatter.format("OK")` 호출.
- 사용자 보고에 따라 콘솔 출력 `[검사 결과] OK` 성공으로 기록.
- 학습 포인트: `@Component`는 스캔 대상 표시, `ApplicationContext`는 컨테이너 접근 인터페이스, `getBean()`은 관리 중인 Bean 조회.

**다음 단계:** `@Component`, `@Service`, `@Repository` 역할 구분 이해 확인 문제를 한 문제씩 진행하고 답안 원문·채점·피드백 기록 예정.

## Day06 3강 — 이해 확인 문제 1 채점 (2026-11-05)

**문제:** InspectionService(합격 여부 판단), InspectionRepository(DB 검사 이력 조회), InspectionFormatter(문자열 꾸미기)에 적절한 애너테이션을 선택하고 이유 설명.

**사용자 답안 (원문)**

> ① InspectionService: @Repository

> ② InspectionRepository: @Service

> ③ InspectionFormatter: @Component

> 선택 이유: 각각에 맞는 애너테이션 고른거야

**채점: 3/10점 — 재학습 후 재도전 필요**

- 애너테이션 선택: 2/6 (③만 정답)
- 이유 설명: 1/4 (구체적인 역할 설명 없음)
- 정답: ① `@Service`, ② `@Repository`, ③ `@Component`.

**피드백:** ①은 점수 80 이상 여부를 판단하는 비즈니스 로직이므로 `@Service`가 적절함. ②는 DB 조회/저장 등의 데이터 접근을 담당하므로 `@Repository`가 적절함. ③은 문자열 포맷팅을 수행하는 일반 보조 객체이므로 `@Component`가 적절함. 세 애너테이션 모두 컴포넌트 스캔을 통해 Bean 등록이 가능하지만 역할의 의미를 표현하기 위해 구분해서 사용함.

**진행:** 현재 문제 미통과. 보충 설명 후 변형 재시험을 실시하고 통과 시 다음 단계 진행.

## Day06 3강 — 재도전 문제 1-A 채점 (2026-11-05)

**문제:** ① DB에서 NG 검사 기록 검색 ② 검사 결과 허용 오차 범위 판단 ③ 검사 결과를 날짜+OK 문자열로 변환하는 클래스에 적절한 애너테이션과 이유 설명.

**사용자 답안 (원문)**

> 1. @Service, 판단, 처리 기능이기 때문
> 2. @Repository, 데이터 처리 관련 기능이기 때문
> 3. @Component, 일반적인 기능 처리이기 때문

**채점: 4/10점 — 미통과**

- ① `@Service` 제출 → 정답 `@Repository`: 0/3
- ② `@Repository` 제출 → 정답 `@Service`: 0/3
- ③ `@Component` 제출 → 정답 `@Component`: 4/4

**오답 설명:** `@Repository`는 DB 등 영속성 저장소에서 데이터를 조회·저장하는 접근 계층에 사용. `@Service`는 허용 오차 판정 등 업무 규칙을 처리하는 서비스 계층에 사용. `@Component`는 일반 보조 기능에 사용. '데이터 처리'라는 표현만으로 Repository를 선택하면 안 되고, 데이터 저장·조회와 업무 판단을 구분해야 함.

**다음:** 재도전 문제 1-B로 역할 구분 확인. 아직 다음 실습으로 진행하지 않음.

## Day06 3강 — 재도전 문제 1-B 채점 (2026-11-05)

**문제:** InspectionA의 허용 범위 밖 NG 판단 메서드와 InspectionB의 DB 검사 기록 조회 메서드에 적절한 애너테이션 선택 및 이유 설명.

**사용자 답안 (원문)**

> ① InspectionA: @Service

> ② InspectionB: @Repository

> 이유: Service는 합격 판단 기능이기 때문에

> Repository는 데이터 관련 기능이기 때문에

**채점: 10/10점 — 통과**

- ① 합격 여부 판단에 `@Service`: 3/3
- ② DB 검사 기록 조회에 `@Repository`: 3/3
- 역할 구분 이유: 4/4

**피드백:** 두 애너테이션을 정확히 구분함. `@Service`는 합격 여부 등 비즈니스 규칙 처리, `@Repository`는 데이터베이스 접근과 조회·저장을 담당함. '데이터 관련 기능'보다 'DB 접근·조회·저장'이라고 표현하면 더 정확함.

**진행:** 3강 역할 구분 문제 통과. 다음 실습은 Controller → Service → Repository 계층 연결 구현. 아직 실습 성공 여부는 미확인.

## Day06 3강 — 실습 2 계층 구조 구현 결과 (2026-11-05)

**사용자 제출 원문**

> Day06 3강 실습 2 계층 구조 구현 결과: 성공
> 
> 메모: package com.example.inspectionapi;
> 
> import org.springframework.boot.SpringApplication;
> 
> import org.springframework.boot.autoconfigure.SpringBootApplication;
> 
> import org.springframework.context.ApplicationContext;
> 
> @SpringBootApplication
> 
> public class InspectionApiApplication \{
> 
> public static void main(String\[\] args) \{
> 
> ApplicationContext context = [SpringApplication.run](http://SpringApplication.run)(InspectionApiApplication.class, args);
> 
> InspectionController controller = context.getBean(InspectionController.class);
> 
> System.out.println(controller.getResult());
> 
> \}
> 
> \}
> 
> 수정해서 출력 성공 했어

**실습 상태: 성공 / 완료 (사용자 보고)**

- Repository → Service → Controller 계층 연결 후, `ApplicationContext.getBean(InspectionController.class)`로 컨트롤러 Bean을 직접 조회해 `getResult()` 호출 및 콘솔 출력 성공.
- 예상 호출 흐름: `controller.getResult()` → `service.getInspectionResult()` → `repository.findResult()` → `검사 결과: OK`.
- 피드백: 생성자 주입을 통한 Bean 연결이 동작함을 확인한 좋은 실습. 다만 콘솔 직접 호출은 HTTP 엔드포인트 요청 검증과 다르므로 `/api/inspection/result` 브라우저 접근은 별도 확인 필요.

**다음 단계:** 3계층 분리의 이유와 각 계층의 책임을 묻는 이해 확인 문제 1개 진행, 답안·채점 후 기록.

## Day06 3강 — 이해 확인 문제 2 채점 (2026-11-05)

**문제:** `context.getBean(InspectionController.class)`로 Controller만 조회했는데 Service와 Repository도 사용할 수 있는 이유를 Spring 컨테이너, 생성자 주입, 계층 분리 측면에서 설명.

**사용자 답안 (원문)**

> 1. Controller, Service, Repository Bean데이터를 저장하고 있어
> 2. 저장되어있는 객체를 가져와 전달해줘
> 3. 각각 쓰이는 기능들이 다르기 때문이야

**채점: 7/10점 — 보충 학습 후 재확인**

- ① Spring 컨테이너 2/3: Bean 관리 방향은 이해했으나 Bean을 '데이터'가 아닌 'Spring이 생성하고 관리하는 객체'로 표현해야 정확함.
- ② 생성자 주입 3/4: 객체 전달 개념 이해. Spring이 필요한 Bean을 생성자 매개변수로 전달하여 Controller가 직접 new 하지 않는다는 점 보완.
- ③ 계층 분리 2/3: 기능이 다르다는 설명은 맞음. Controller=HTTP 요청·응답, Service=업무 규칙, Repository=DB 접근으로 책임을 분리하면 유지보수·테스트에 유리함.

**진행:** 7점으로 재확인 문제 1개 진행 후 다음 단계 여부 결정.

## Day06 3강 — 이해 확인 문제 2-A 재도전 채점 (2026-11-05)

**문제:** `InspectionController(InspectionService service)`에서 ① Service 생성·관리 주체 ② Service 전달 및 필드 연결 ③ 직접 new가 불필요한 이유 설명.

**사용자 답안 (원문)**

> 1. InspectionService는 Spring 컨데이너가 생성하고 관리해
> 2. Spring 컨테이너에 생성되어있는 객체를 전달받아 this.service에 연결했기 때문이야
> 3. Spring 컨테이너에 생성되어있는 객체를 전달받기 때문이야

**채점: 10/10점 — 통과**

- ① Bean 생성과 관리 주체: 3/3
- ② 생성자를 통한 객체 전달과 필드 저장: 4/4
- ③ 직접 `new` 불필요한 이유: 3/3

**피드백:** Spring 컨테이너가 InspectionService Bean을 생성·관리하고, 생성자 매개변수로 전달하며 `this.service`에 객체 참조를 저장한다는 점을 정확히 이해함. 전달된 객체를 복사하거나 새로 생성하는 것은 아님. Spring 컨테이너는 생성·의존성 연결·생명주기도 관리함.

**진행:** Day06 3강 핵심 개념 통과. 다음 학습은 HTTP 요청 흐름 및 `@RestController`, `@GetMapping`, `@RequestParam` 실습으로 진행.

## Day06 4강 — @RequestParam 실습 500 오류 해결 (2026-11-05)

**사용자 확인 원문**

> 이걸로 하니까 잘 출력돼

**문제 상황:** `/api/inspection/check` 요청 시 Whitelabel Error Page, HTTP 500 Internal Server Error 발생.

**기존 코드**

```java
@GetMapping("/api/inspection/check")
public String check(@RequestParam int score) {
    return score >= 80 ? "OK" : "NG";
}
```

**수정 코드**

```java
@GetMapping("/api/inspection/check")
public String check(@RequestParam("score") int score) {
    return score >= 80 ? "OK" : "NG";
}
```

**결과:** 사용자가 수정 후 정상 출력 성공을 보고함. 정확한 예외 로그는 확인하지 않았으므로 원인은 확정할 수 없지만, 컴파일된 Java 매개변수 이름을 Spring이 인식하지 못한 문제였을 가능성이 높음. `@RequestParam("score")`로 HTTP 쿼리 파라미터 이름을 명시하여 해결.

**학습 포인트:** `@GetMapping`은 GET 요청 경로를 연결하고, `@RequestParam("score")`는 쿼리 파라미터 이름을 지정해 `int score`에 바인딩함.

**상태:** 오류 해결 및 정상 출력 확인. 90점/70점 양쪽 테스트는 별도 확인되지 않았으므로 전체 테스트 완료로 단정하지 않음. 다음: 이해 확인 문제 진행.

## Day06 4강 — 이해 확인 문제 1 채점 (2026-11-05)

**문제:** `GET /api/inspection/check?score=75` 요청과 `@GetMapping`, `@RequestParam("score")`, `score >= 80 ? "OK" : "NG"`의 역할 및 결과 설명.

**사용자 답안 (원문)**

> 1. 요청 받을 주소값을 지정해
> 2. 주소값에서 score데이터를 받아와
> 3. 최종적으로 "NG"가 반환돼, 80점 보다 클 경우에 OK, 작을 경우에 NG인데 score에는 75가 들어있기 때문이야

**채점: 9/10점 — 통과**

- ① `@GetMapping` 역할: 3/3. GET 요청 경로를 메서드에 매핑하는 개념 이해.
- ② `@RequestParam("score")` 역할: 3/3. 쿼리 파라미터 `score`를 가져와 매개변수에 바인딩하는 개념 이해.
- ③ 반환값과 이유: 3/4. `score=75` → `NG`는 정확함. 다만 `score >= 80`은 80점 초과가 아니라 80점 이상이므로 80점도 `OK`임.

**피드백:** HTTP 요청 처리 흐름 이해가 좋음. `>=`의 경계값을 주의할 것. 조건: 80점 이상 OK, 80점 미만 NG.

**진행:** Day06 4강 이해 확인 문제 1 통과. 다음 학습: `@PathVariable`과 `@RequestParam` 차이, STS 실습.

## Day06 5강 — @PathVariable 실습 결과 (2026-11-05)

**사용자 제출 원문**

> Day06 5강 @PathVariable 실습 결과: 성공

> 메모: 없음

**실습 상태: 성공 / 완료 (사용자 확인)**

- `@GetMapping("/api/inspection/{id}")`로 경로 변수 자리를 지정하고 `@PathVariable("id") int id`로 정수 ID를 전달받는 메서드 구현.
- `http://localhost:8080/api/inspection/123` 요청 시 `검사 번호: 123` 출력 성공으로 보고됨.
- 학습 포인트: `@PathVariable`은 URL 경로의 값을 가져오고 `@RequestParam`은 쿼리 파라미터의 값을 가져옴. `@PathVariable("id")`로 매개변수 이름을 명시함.

**다음 단계:** `@PathVariable`과 `@RequestParam`의 역할 차이 이해 확인 문제 1개 진행. 답안 원문·채점·피드백 기록 예정.

## Day06 5강 — 이해 확인 문제 1 채점 (2026-11-06)

**문제:** ① `GET /api/inspection/150`의 특정 검사 번호 조회 ② `GET /api/inspection?result=NG`의 NG 검색에 사용할 애너테이션 및 차이 설명.

**사용자 답안 (원문)**

> 1. @PathVariable
> 2. @RequestParam
> 3. PathVariable은 경로 자체의 변수를 들고 오는 것이고, RequestParam은 해당 경로에 주어진 변수를 들고 오는 것이다.

**채점: 10/10점 — 통과**

- ① 특정 검사 번호 조회: `@PathVariable` 정답, 3/3.
- ② NG 검색 조건: `@RequestParam` 정답, 3/3.
- ③ 차이 설명: 경로 자체의 변수와 요청 경로에 주어진 변수 구분 이해, 4/4.

**피드백:** 두 애너테이션의 사용 목적을 정확히 구분함. 기술적으로 더 명확히 표현하면 `@PathVariable`은 URL 경로 세그먼트 값을, `@RequestParam`은 URL 쿼리 문자열(`?key=value`) 등의 요청 파라미터 값을 받아옴. 예: `/api/inspection/150?result=NG`에서 id=150은 PathVariable, result=NG는 RequestParam.

**진행:** Day06 5강 통과. 다음 학습: 6강 HTTP POST와 `@RequestBody`, JSON 요청 처리. 실습 및 이해 확인 예정.

## Day06 6강 — @PostMapping·@RequestBody 실습 성공 및 요청 흐름 (2026-11-06)

**사용자 제출 원문**

> Day06 6강 @PostMapping, @RequestBody 실습 결과: 성공

> 메모: 검사는 잘 나오는데 PowerShell에 적은 내용이 어떻게 전달이 되는지 순서대로 설명해줘

**실습 상태: 성공 / 완료 (사용자 확인)**

- PowerShell `Invoke-RestMethod`를 이용해 `POST http://localhost:8080/api/inspection` 요청과 JSON 본문 전송 성공.
- 요청 예제:

```powershell
Invoke-RestMethod `
  -Uri "http://localhost:8080/api/inspection" `
  -Method Post `
  -ContentType "application/json; charset=utf-8" `
  -Body '{"productId":"P001","score":95,"result":"OK"}'
```

- 사용자 질문: PowerShell에 작성한 명령과 데이터가 Spring Boot에 어떻게 전달되는지 순서대로 설명 요청.

**설명 및 피드백:**

1. PowerShell의 `Invoke-RestMethod`가 URI, POST 메서드, `Content-Type: application/json; charset=utf-8`, JSON Body로 HTTP 요청 생성 및 전송.
2. Spring Boot 내장 Tomcat이 8080 포트에서 요청 수신.
3. Spring MVC `DispatcherServlet`이 HTTP 메서드와 URL을 확인해 `@PostMapping("/api/inspection")` 메서드로 라우팅.
4. Spring MVC의 `@RequestBody` 처리와 Jackson 등의 메시지 변환기가 JSON을 `InspectionRequest("P001", 95, "OK")` 객체로 역직렬화.
5. `createInspection()`이 `request.productId()`, `request.score()`, `request.result()`로 값을 읽어 문자열 생성.
6. `@RestController`가 문자열을 HTTP 응답 본문으로 전달하고 PowerShell이 출력.

**주의:** 현재 실습은 JSON을 전달받아 문자열을 반환하는 예제이며 DB 저장은 수행하지 않음.

**다음 단계:** POST 요청 흐름 이해 확인 문제 1개. 답안·채점·피드백 기록 예정.

## Day06 6강 — 이해 확인 문제 1 채점 (2026-11-06)

**문제:** PowerShell POST 명령에서 `-Method Post`, `-Body`, `@PostMapping`, `@RequestBody InspectionRequest request`의 역할과 반환 문자열 설명.

**사용자 답안 (원문)**

> 1. -Method Post는 HTTP POST 방식으로 요청하는거고, -Body는 전달할 데이터를 적는 곳이야
> 2. @PostMapping
> 3. 잘 모르겠어
> 4. 제품: P002, 점수: 70, 결과: NG

**채점: 8/10점 — @RequestBody 보충 후 재확인**

- ① `-Method Post`와 `-Body`: 3/3. POST 요청 방식과 본문 데이터 전송 개념 정확.
- ② `@PostMapping`: 2/2. HTTP POST 요청 경로를 Controller 메서드에 연결하는 애너테이션 정답.
- ③ `@RequestBody`: 0/2. 미이해를 솔직하게 표시. HTTP 요청 본문 JSON을 읽고 메시지 변환기(Jackson 등)로 `InspectionRequest` Java 객체로 역직렬화하도록 하는 역할.
- ④ 응답 문자열: 3/3. `제품: P002, 점수: 70, 결과: NG` 정확.

**보충 설명:** PowerShell `-Body '{"productId":"P002","score":70,"result":"NG"}'` → HTTP 요청 본문(JSON) → Spring MVC가 `@RequestBody`를 확인 → JSON 메시지 변환기로 `InspectionRequest("P002", 70, "NG")` 객체 생성 → Controller의 `request` 매개변수에 전달 → 접근 메서드로 값 사용. `@RequestParam`은 요청 파라미터, `@PathVariable`은 URL 경로, `@RequestBody`는 HTTP 요청 본문 처리.

**진행:** 8점. `@RequestBody` 개념만 재확인하는 짧은 문제 후 통과 시 다음 학습 진행.

## Day06 6강 — 재확인 문제 1-A 채점 (2026-11-06)

**문제:** JSON 본문 `{ "productId": "P003", "score": 85, "result": "OK" }`을 전송할 때 `@RequestBody InspectionRequest request`가 ① 어디서 데이터를 가져오는지 ② 어떤 형태로 변환하는지 ③ `request.productId()` 반환값 설명.

**사용자 답안 (원문)**

> 1. HTTP 요청 본문에서
> 2. Java 객체로 변환해
> 3. P003

**채점: 10/10점 — 통과**

- ① 데이터 출처: HTTP 요청 본문, 3/3.
- ② 변환 결과: Java 객체, 4/4.
- ③ 반환값: `P003`, 3/3.

**피드백:** 세 항목 모두 정확. Spring MVC가 `@RequestBody`를 확인하고 Jackson 등의 HTTP 메시지 변환기를 이용해 JSON을 `InspectionRequest` Java 객체로 변환(역직렬화)한 후 Controller 메서드에 전달함. `@RequestBody` 자체가 변환 작업을 직접 수행하는 것은 아님.

**진행:** Day06 6강 통과. 다음 학습: `@ResponseBody`와 HTTP 응답 본문, `@RestController`와의 관계.

## Day06 7강 — @ResponseBody JSON 응답 실습 성공 및 개념 질문 (2026-11-06)

**사용자 제출 원문**

> Day06 7강 @ResponseBody JSON 응답 실습 결과: 성공

> 메모: ResponseBody는 뭐야?

> Request는 JSON데이터를 Java객체로 만드는거니까 리스폰바디는 반대인가?

**실습 상태: 성공 / 완료 (사용자 확인)**

- `GET /api/inspection/sample`에서 `InspectionRequest("P001", 95, "OK")` 반환 및 JSON 응답 확인 성공.

**질문 답변 및 학습 포인트:**

- `@RequestBody`: HTTP 요청 본문을 읽어 Java 객체로 역직렬화하도록 Spring MVC에 알려줌. 예: JSON → `InspectionRequest`.
- `@ResponseBody`: Controller 반환값을 HTTP 응답 본문으로 작성하도록 Spring MVC에 알려줌. 예: `InspectionRequest` 객체 → JSON.
- 변환은 애너테이션 자체가 아니라 Jackson 등 HTTP 메시지 변환기가 수행.
- `@ResponseBody`는 JSON 전용이 아님. 반환 타입과 메시지 변환기에 따라 문자열 등 다른 형태도 응답 가능.
- `@RestController`는 `@Controller`와 `@ResponseBody`의 의미를 결합하므로 메서드마다 `@ResponseBody`를 따로 작성하지 않아도 됨.
- 사용자가 이해한 'RequestBody의 반대'라는 개념은 방향성 면에서 올바름.

**다음 단계:** Day06 7강 이해 확인 문제 1개. 답안 원문·채점·피드백 기록 예정.

## Day06 7강 — 이해 확인 문제 1 채점 및 추가 질문 (2026-11-06)

**문제:** `@RestController`의 `getSample()`이 `new InspectionRequest("P005", 88, "OK")`를 반환할 때 ① 브라우저 표시 형태 ② `@ResponseBody` 역할 ③ `@ResponseBody`를 직접 쓰지 않아도 되는 이유.

**사용자 답안 (원문)**

> 1. ResponseBody 애너테이션을 거쳐 JSON 형태로 표시돼
> 2. Java객체를 JSON 데이터로 바꿔줘
> 3. @RestController 내에 ResponseBody 애너테이션이 포함되어있기 때문이야

**사용자 추가 질문 (원문)**

> 그러면 RestController 애너테이션 안에 @RequestBody 애너테이션도 포함되어있는거야?

**채점: 10/10점 — 통과**

- ① Java 객체 응답 형태: JSON, 3/3.
- ② `@ResponseBody` 역할: 반환값을 응답 본문에 쓰도록 지정, 객체는 JSON으로 직렬화 가능, 3/3. 엄밀히 변환 자체는 Spring의 HTTP 메시지 변환기(Jackson 등)가 수행.
- ③ `@RestController`가 `@ResponseBody`를 포함: 4/4.

**추가 질문 답변:** `@RestController`는 `@Controller`와 `@ResponseBody`의 메타 애너테이션을 포함하지만 `@RequestBody`는 포함하지 않음. `@ResponseBody`는 Controller 반환값을 응답 본문에 쓰도록 하는 클래스/메서드 수준 애너테이션이고, `@RequestBody`는 HTTP 요청 본문을 읽어 특정 메서드 매개변수에 연결하는 매개변수 수준 애너테이션임. 따라서 요청 본문을 받을 때는 `@RequestBody InspectionRequest request`를 직접 작성해야 함. 한 메서드에서 `@PathVariable`과 `@RequestBody`를 함께 사용할 수도 있음.

**진행:** Day06 7강 통과. 다음 학습: `ResponseEntity`를 이용한 HTTP 상태 코드와 응답 제어.

## Day06 8강 — ResponseEntity 실습 성공 및 추가 질문 (2026-11-06)

**사용자 제출 원문**

> Day06 8강 ResponseEntity 실습 결과: 성공

> 메모: 그러면 badRequest 실행해서 400넘겨주고 body로 어떤 걸 출력할지 넘겨주는거야?

**실습 상태: 성공 / 완료 (사용자 확인)**

- `GET /api/inspection/evaluate?score=90` → HTTP 200 / `검사 결과: OK`.
- `GET /api/inspection/evaluate?score=65` → HTTP 200 / `검사 결과: NG`.
- `GET /api/inspection/evaluate?score=150` → HTTP 400 / `점수는 0~100 사이여야 합니다.`.
- 세 가지 점수 모두 예상대로 동작했다고 사용자가 보고함.

**추가 질문 답변:** `ResponseEntity.badRequest()`는 HTTP 400 Bad Request 상태를 지정하는 응답 빌더를 생성하고, 이어지는 `.body("점수는 0~100 사이여야 합니다.")`는 HTTP 응답 본문을 지정해 `ResponseEntity` 객체를 완성함. Spring MVC가 이를 클라이언트에게 전송함. `badRequest()` 자체는 예외를 던지지 않으며, `.body()`는 서버 콘솔 출력이 아닌 클라이언트에게 전송할 본문을 설정함. `ResponseEntity.ok("검사 결과: NG")`는 HTTP 200이면서 검사 판정은 NG일 수 있음.

**다음 단계:** 8강 이해 확인 문제 1개 진행. 답안 원문·점수·피드백 기록 예정.

## Day06 8강 — 이해 확인 문제 1 채점 (2026-11-06)

**문제:** `ResponseEntity<String> evaluate(@RequestParam("score") int score)`에서 ① score=60 ② score=120의 HTTP 상태 코드 및 응답 본문, ③ `badRequest()`와 `body()`의 역할 설명.

**사용자 답안 (원문)**

> 1. 상태 코드: 200, 응답 본문: NG
> 2. 상태 코드: 400, 응답 본문: 잘못된 점수입니다.
> 3. badRequest는 HTTP 상태 코드를 400으로 전달하는 역할, body는 상태 코드 전달 후 에러코드를 어떻게 표시할지 정해주는 역할이야

**채점: 9/10점 — 통과**

- ① 3/4: HTTP 200과 NG 판정을 올바르게 구분. 다만 실제 응답 본문 전체는 `검사 결과: NG`이므로 접두어 누락.
- ② 3/3: HTTP 400 및 `잘못된 점수입니다.` 정확.
- ③ 3/3: 상태 코드와 응답 본문의 역할 구분 정확. 보충: `.body()`는 오류 메시지 전용이 아니라 성공/실패 모두에서 응답 본문을 설정함. `badRequest()`는 400 응답 빌더를 만들며 즉시 네트워크로 전송하는 것은 아님. 최종 ResponseEntity 반환 후 Spring MVC가 HTTP 응답을 전송함.

**진행:** Day06 8강 통과. 다음 학습: Spring Boot Controller–Service–Repository 계층의 역할과 API 처리 흐름 통합 실습.

## Day06 9강 — Controller–Service 통합 실습 결과 (2026-11-06)

**사용자 제출 원문**

> Day06 9강 Controller-Service 통합 실습 결과: 성공

> 메모: 없음

**실습 상태: 성공 / 완료 (사용자 확인)**

- 기존 `InspectionService`에 `evaluateScore(int score)` 메서드 추가: `return score >= 80 ? "OK" : "NG";`.
- 기존 `InspectionController`의 `evaluate()` 메서드에서 직접 판정하던 로직을 `service.evaluateScore(score)` 호출로 분리.
- Controller는 HTTP 요청 수신·입력 범위 확인·HTTP 응답 생성, Service는 점수에 따른 검사 판정 로직을 담당.
- 생성자 주입(DI)으로 Spring 컨테이너가 관리하는 `InspectionService` Bean을 Controller가 사용.
- `score=75` → `검사 결과: NG`, `score=90` → `검사 결과: OK`로 테스트하는 실습을 사용자가 성공했다고 보고함.

**다음 단계:** Controller와 Service의 역할 분리 및 의존성 주입 이해 확인 문제 1개. 답안 원문·채점·피드백 기록 예정.

## Day06 9강 — 이해 확인 문제 1 채점 (2026-11-06)

**문제:** Controller와 Service의 역할 분리에서 ① 80점 이상 판정 위치 ② Controller에서 `service.evaluateScore(score)` 호출 가능한 이유 ③ 합격 기준을 90점으로 변경할 위치와 이유.

**사용자 답안 (원문)**

> 1. 80점 이상인지 판단하는 코드는 Service에 있어
> 2. InspectionService service에 Spring 컨테이너 에서 가져온 Service Bean이 저장되어있기 때문이야
> 3. 90점으로 변경된다면 Service 내의 evaluateScore 메서드 내부 80을 90으로 수정하는게 적절할 것 같아
> 
> 합격 여부 판단 기준은 service내에서 판단하기 때문이야

**채점: 10/10점 — 통과**

- ① 3/3: 검사 점수 판정은 Service의 `evaluateScore()` 메서드에서 수행.
- ② 3/3: Spring 컨테이너가 생성·관리하는 `InspectionService` Bean을 생성자 의존성 주입으로 Controller의 `service` 필드에 전달받아 메서드를 호출함. 엄밀히 필드에는 Bean 객체의 참조가 저장됨.
- ③ 4/4: 합격 기준 변경 시 `InspectionService.evaluateScore()`의 `score >= 80`을 `score >= 90`으로 수정하는 것이 적절함. 판정 비즈니스 로직이 Service에 있기 때문에 Controller 수정이 불필요함.

**피드백:** 계층별 책임 분리와 생성자 DI 이해 정확. 실무에서는 합격 기준을 하드코딩 대신 설정이나 DB에서 관리할 수도 있음.

**진행:** Day06 9강 통과. 다음 학습: Repository와 메모리 기반 검사 이력 저장·조회 실습으로 Controller → Service → Repository 전체 흐름 연결.

## Day06 10강 — Repository 검사 이력 저장·조회 실습 결과 (2026-11-06)

**사용자 제출 원문**

> Day06 10강 Repository 검사 이력 저장·조회 실습 결과: 성공

> 메모: 없음

**실습 상태: 성공 / 완료 (사용자 확인)**

- `InspectionRepository`에서 `List<InspectionRequest> inspections = new ArrayList<>()`를 이용한 메모리 기반 검사 이력 저장·조회 구현.
- `save(InspectionRequest inspection)`은 `inspections.add(inspection)`으로 저장.
- `findAll()`은 `List.copyOf(inspections)`로 현재 목록의 변경 불가능한 복사본 반환.
- `InspectionService`에서 `saveInspection()`과 `getAllInspections()`를 통해 Repository 호출.
- `InspectionController`에서 POST `/api/inspection` 요청을 `@RequestBody`로 받아 Service에 저장 요청 후 HTTP 201과 `검사 이력 저장 완료` 반환.
- GET `/api/inspection/history`에서 Service를 통해 검사 이력 목록을 받아 JSON으로 응답.
- PowerShell POST 두 건(P001/95/OK, P002/65/NG) 및 GET 조회 실습을 사용자가 성공했다고 보고함.

**학습 포인트:** Controller → Service → Repository로 저장 요청이 전달되고, 조회 결과는 Repository → Service → Controller로 돌아옴. 저장소는 DB가 아닌 Java 메모리 `ArrayList`이므로 서버 재시작 시 이력이 사라짐.

**다음 단계:** Day06 10강 이해 확인 문제 1개. 답안 원문·채점·피드백 기록 예정.

## Day06 10강 — 이해 확인 문제 1 채점 (2026-11-06)

**문제:** ① Controller → Service → Repository 데이터 전달 ② ArrayList 저장 코드 위치 ③ 서버 재시작 후 검사 이력의 상태와 이유.

**사용자 답안 (원문)**

> 1. saveInspection 메서드로 request를 전달하고, save()메서드로 다시 전달한다
> 2. Repository의 save()메서드 내 inspections.add()
> 3. 검사 이력은 사라질 것 같아, 로컬에 저장하는게 아니기 때문이야

**채점: 10/10점 — 통과**

- ① 4/4: Controller의 `service.saveInspection(request)` → Service의 `repository.save(request)`로 동일한 요청 객체의 참조가 전달됨.
- ② 3/3: Repository의 `save()` 안에서 `inspections.add(inspection)`으로 목록에 추가함.
- ③ 3/3: 서버 종료 및 재시작 시 데이터가 사라진다는 판단 정확. 표현 보충: 로컬 여부보다는 JVM 메모리의 `ArrayList`에만 저장되고 파일·DB에 영속화되지 않기 때문임.

**진행:** Day06 10강 통과. 다음 학습: Day06 전체 복습 및 최종 점검. 이후 데이터베이스 영속성 학습으로 확장 가능.

## Day06 최종 점검 — 문제 1/5 최초 답안 및 피드백 (2026-11-06)

**문제:** POST `/api/inspection` 요청(JSON: P010/92/OK)에 대해 ① `@PostMapping`, `@RequestBody` 역할 ② Controller→Service→Repository 저장 흐름 ③ `ResponseEntity.status(201).body("검사 이력 저장 완료")`의 응답 설명.

**사용자 답안 (원문)**

> 2. Controller에서 service내의 메서드를 사용해 데이터를 전달하고 Repository내 메서드를 사용해 데이터를 전달한 뒤 저장함
> 3. 검사 이력 저장 완료 텍스트를 반환해
> 
> 1번은 모르겠어

**채점: 5/10점 — 보충 학습 및 재확인 필요**

- ① 0/4: 미응답. `@PostMapping("/api/inspection")`은 POST 요청과 URL을 Controller 메서드에 매핑함. `@RequestBody`는 HTTP 요청 본문의 JSON을 메시지 변환기로 `InspectionRequest` Java 객체로 변환해 매개변수로 받도록 함.
- ② 4/4: Controller가 Service의 저장 메서드를 호출하고 Service가 Repository의 저장 메서드를 호출해 메모리 목록에 데이터를 저장하는 흐름 이해 정확.
- ③ 1/2: 응답 본문 `검사 이력 저장 완료`는 맞지만 HTTP 상태 코드 `201 Created` 누락. `ResponseEntity.status(201)`은 상태 코드 설정, `.body(...)`는 응답 본문 설정.

**보충 설명:** `@PostMapping`은 '어느 요청을 처리할지' 결정하고 `@RequestBody`는 '요청 본문의 데이터를 Java 객체로 어떻게 받을지' 지정함. HTTP 응답은 상태 코드와 본문으로 구분됨.

**진행:** 최종 점검 1/5 미통과. 1번과 3번만 짧게 재확인 후 통과 시 2/5 진행.

## Day06 최종 점검 — 문제 1-A 재확인 채점 (2026-11-06)

**문제:** ① `@PostMapping("/api/inspection")` 역할 ② `@RequestBody InspectionRequest request` 역할 ③ `ResponseEntity.status(201).body("검사 이력 저장 완료")`의 상태 코드와 본문.

**사용자 답안 (원문)**

> 1. 요청을 연결하는 역할
> 2. 요청 본문의 데이터를 가지고 오는 역할
> 3. HTTP상태코드는 201이고 본문은 검사 이력 저장 완료 야

**채점: 10/10점 — 통과**

- ① 3/3: `@PostMapping`은 HTTP POST와 지정 경로의 요청을 Controller 메서드에 매핑함.
- ② 3/3: `@RequestBody`는 HTTP 요청 본문을 Java 메서드 매개변수로 받도록 지정하며, 이번 예제에서는 JSON을 `InspectionRequest` 객체로 역직렬화함.
- ③ 4/4: HTTP 상태 코드 201 Created, 응답 본문 `검사 이력 저장 완료` 정확.

**피드백:** 최초 최종 점검 1/5에서 부족했던 `@PostMapping`과 `@RequestBody` 구분, HTTP 상태 코드와 응답 본문 구분을 재확인하여 정확히 설명함.

**진행:** 최종 점검 1/5 통과. 다음: 최종 점검 문제 2/5 (GET 요청에서 `@PathVariable`과 `@RequestParam` 구분).

## Day06 최종 점검 — 문제 2/5 채점 (2026-11-06)

**문제:** GET `/api/inspection/250?detail=true`에 대해 `@PathVariable("id")`, `@RequestParam("detail")` 값과 출처, 최종 반환 문자열 설명.

**사용자 답안 (원문)**

> 1. 250, URL 경로에서 들고와
> 2. true, URL 경로에 들어있는 detail 데이터에서 가져와
> 3. 검사 번호: 250, 상세 조회: true

**채점: 10/10점 — 통과**

- ① 3/3: `@PathVariable("id")`가 `/api/inspection/{id}`의 경로 변수에서 `250`을 가져온다는 설명 정확.
- ② 4/4: `@RequestParam("detail")`이 `true`를 가져온다는 설명 정확. 용어 보완: `?detail=true`는 URL의 경로 부분이 아닌 `?` 뒤의 쿼리 문자열/쿼리 파라미터임.
- ③ 3/3: 반환 문자열 `검사 번호: 250, 상세 조회: true` 정확.

**핵심 피드백:** `@PathVariable`은 URL 경로 변수, `@RequestParam`은 쿼리 파라미터에서 값을 가져옴. 값과 동작을 모두 이해하여 통과.

**진행:** 최종 점검 2/5 통과. 다음: 문제 3/5.

## Day06 최종 점검 — 문제 3/5 채점 (2026-11-06)

**문제:** ① `@Service`가 붙은 `InspectionService`의 Spring 관리 방식 ② `new InspectionService()` 없이 Controller에서 사용 가능한 이유 ③ 생성자 주입(DI) 위치.

**사용자 답안 (원문)**

> 1. Service애너테이션이 Bean형태로 Spring 컨테이너에 저장돼
> 2. Bean 형식의 service를 받아왔기 때문이야
> 3. public InspectionController(InspectionService service) \{
> 
> this.service = service;
> 
> \}

**채점: 10/10점 — 통과**

- ① 3/3: `@Service`가 컴포넌트 스캔 대상이 되어 Spring 컨테이너에 Bean으로 등록·관리된다는 핵심 이해 정확. 엄밀히는 애너테이션 자체가 아니라 `InspectionService` 클래스의 인스턴스가 Bean으로 등록됨.
- ② 3/3: Spring 컨테이너가 관리하는 `InspectionService` Bean을 Controller 생성자에 전달하므로 Controller가 직접 `new`할 필요가 없음.
- ③ 4/4: `public InspectionController(InspectionService service) { this.service = service; }`가 생성자 기반 의존성 주입 지점임을 정확히 지목.

**핵심 피드백:** IoC는 객체 생성·관리의 제어권을 Spring이 갖는 것, DI는 필요한 객체를 외부(Spring 컨테이너)에서 주입받는 것. 생성자 매개변수로 Bean 참조를 받고 `this.service` 필드에 보관함.

**진행:** 최종 점검 3/5 통과. 다음: 문제 4/5.

## Day06 최종 점검 — 문제 4/5 채점 (2026-11-06)

**문제:** ① `score=150` 요청 시 HTTP 상태 코드와 응답 본문 ② `score=75` 요청 시 Service의 판단과 반환 결과 ③ 합격 기준을 80에서 90으로 바꿀 때 수정할 계층과 이유.

**사용자 답안 (원문)**

> 1. HTTP: 400, 응답 본문: 잘못된 점수입니다.
> 2. score가 80보다 작으므로 NG가 반환돼
> 3. Service에서 변경하는게 적절해, OK/NG 판단이 Service에서 이루어지기 때문이야

**채점: 10/10점 — 통과**

- ① 3/3: `score=150`은 유효 범위 0\~100을 벗어나 `ResponseEntity.badRequest()`에 의해 HTTP 400 Bad Request, 본문 `잘못된 점수입니다.`를 반환함.
- ② 3/3: `score=75`는 유효하며 `service.evaluateScore(75)`에서 `75 >= 80`이 거짓이므로 `NG`가 반환됨. Controller 최종 응답은 HTTP 200 OK, 본문 `검사 결과: NG`임.
- ③ 4/4: 합격 여부 판정은 비즈니스 로직이므로 Controller가 아니라 Service의 `evaluateScore()`에서 `score >= 80`을 `score >= 90`으로 변경하는 것이 적절함.

**핵심 피드백:** Controller는 요청·응답 및 입력 유효성 검사를 처리하고 Service는 OK/NG 판정 규칙을 담당함. `ResponseEntity`는 상태 코드와 응답 본문을 설정함.

**진행:** 최종 점검 4/5 통과. 다음: 문제 5/5.

## Day06 최종 점검 — 문제 5/5 최초 답안 및 상세 피드백 (2026-11-06)

**문제:** ① `@Repository`가 붙은 클래스의 Spring 관리 방식 ② `save()`와 `findAll()` 역할 및 `List.copyOf(inspections)` 사용 이유 ③ 서버 재시작 후 검사 이력을 유지할 저장 방식.

**사용자 답안 (원문)**

> 1. Spring 컨테이너에 bean으로 저장되는거 아냐?
> 2. save()는 전달 받은 데이터를 저장하는 역할을 해, findAll()은 리스트에 들어있는 모든 데이터를 반환해줘, 전체 데이터를 반환하기 위해서 사용하는 것 같아
> 3. 잘 모르겠어

**채점: 5/10점 — 보충 학습 및 재확인 필요**

- ① 3/3: `@Repository` 클래스가 컴포넌트 스캔을 통해 Spring Bean으로 등록·관리됨을 이해함. 엄밀히는 애너테이션이 아니라 생성된 객체가 Bean으로 등록됨.
- ② 2/4: `save()`가 전달된 검사 데이터를 리스트에 추가하고 `findAll()`이 전체 이력을 반환한다는 설명 정확. `List.copyOf(inspections)`의 핵심 목적은 전체 반환 자체가 아니라 변경 불가능한 복사본을 반환해 Repository 내부 리스트가 외부 코드의 `clear()`/`add()` 등에 의해 직접 변경되지 않도록 보호하는 것임. `List.copyOf`는 깊은 복사는 아님.
- ③ 0/3: 미응답. 현재 `ArrayList`는 JVM 메모리에 있어 프로세스 종료 시 소멸함. 서버 재시작 후에도 데이터를 유지하려면 MySQL 같은 DB 또는 파일에 영속적으로 저장해야 함. 이 특성을 영속성(Persistence)이라고 함.

**보충 설명:** `return inspections;`는 내부 리스트 참조를 그대로 노출하지만 `return List.copyOf(inspections);`는 변경 불가능한 복사본을 반환함. MySQL 등 영속 저장소는 Spring Boot 애플리케이션 재시작 후에도 데이터가 남음(저장소가 유지되는 한).

**진행:** 최종 점검 5/5 미통과. `List.copyOf()`와 영속성 관련 재확인 문제를 풀고 통과 시 Day06 최종 완료 처리.

## Day06 최종 점검 — 문제 5-A 재확인 및 Day06 학습 완료 (2026-11-06)

**사용자 답안 (원문)**

> 1. 외부에서 데이터에 접근을 하지 못하도록 복사본을 만들어 전달하는거야
> 2. 지금은 JVM에 저장되고 있어 재시작 후에 데이터가 사라지지만, 데이터베이스 또는 영구적으로 저장 가능한 저장공간에 저장하면 재시작 후에도 데이터가 유지될 수 있어

**채점: 10/10점 — 통과**

- ① 5/5: `List.copyOf(inspections)`로 복사본을 반환해 Repository 내부 리스트가 외부 코드에서 직접 변경되는 것을 방지한다는 핵심 이해 정확. 보충: 데이터 읽기는 가능하지만 반환된 리스트의 `add()`/`clear()` 등 구조 변경은 불가능하며 깊은 복사는 아님.
- ② 5/5: `ArrayList`의 데이터가 JVM 메모리에 있어 프로세스 종료 시 사라짐을 정확히 설명. 데이터베이스 또는 영속 저장소에 기록하면 재시작 후에도 유지할 수 있음을 이해함.

### Day06 전체 학습 완료 요약

**진행 상태: Day06 완료 — 10/10강 실습 및 최종 점검 5/5문제 통과**

- Spring과 Spring Boot의 차이, Starter·자동 설정·내장 서버·`@SpringBootApplication`
- IoC, DI, Bean, Spring 컨테이너 및 생성자 주입
- `@Component`, `@Service`, `@Repository`, `@RestController`
- REST API GET/POST, `@GetMapping`, `@PostMapping`, `@RequestParam`, `@PathVariable`, `@RequestBody`, `@ResponseBody`
- `ResponseEntity`를 통한 HTTP 상태 코드 및 본문 제어
- Controller → Service → Repository 계층 분리와 검사 점수 판정 로직
- 검사 이력 `ArrayList` 저장·조회, `List.copyOf()`로 변경 불가능한 복사본 반환, JVM 메모리와 DB 영속성의 차이

**최종 점검 성적:**

- 1/5: 최초 5/10 → 재확인 10/10 (통과)
- 2/5: 10/10 (통과)
- 3/5: 10/10 (통과)
- 4/5: 10/10 (통과)
- 5/5: 최초 5/10 → 재확인 10/10 (통과)

**최종 학습 성과:** `inspection-api` 프로젝트에서 GET/POST API, 요청 JSON 매핑, HTTP 응답 상태 제어, 점수 판정 Service, Repository의 메모리 기반 검사 이력 저장·조회 실습 성공. 다음 학습에서는 DB 연동 및 영속성으로 확장 가능.
