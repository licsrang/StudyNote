# Day10 — REST API 조회 · Service · Controller · 코딩 복습

- 원문: [Notion 학습 기록](https://app.notion.com/p/41b0776638c181109d43e707b990e6c2)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

## 학습 기록

### Day10 — REST API 검사 이력 조회 시작

**목표:** GET `/api/inspections` 요청 시 H2에 저장된 검사 이력 JSON 반환. 계층: Controller → Service → Repository → H2 DB. Day09 종료 시 저장된 검사 이력 4건 확인.

**미션 1 — Service 구현 (요구사항 기반 예시):**

```java
@Service
public class InspectionService {
    private final InspectionRepository repository;

    public InspectionService(InspectionRepository repository) {
        this.repository = repository;
    }

    public List<Inspection> findAll() {
        return repository.findAll();
    }
}
```

작성 후 컴파일 오류 확인. 아직 Controller는 만들지 않음.

**학습 개념:** Service Bean, 생성자 의존성 주입(DI), JpaRepository의 `findAll()`. 이후 Controller 연결 및 JSON 응답 확인 예정.

### Day10 — 복원 프로젝트 실행 로그 확인 (2026-11-17)

**사용자 제공 로그:** Spring Boot 4.1.2 / Java 17.0.12 실행 성공, `Found 1 JPA repository interface`, H2 파일 DB 연결 성공, Tomcat 8080 기동 성공. Hibernate가 `inspections` 테이블을 생성하고 샘플 4건 INSERT, `InspectionDataChecker`에서 4건 조회. 조회 예시 id=1 PRODUCT-A OK, id=2 PRODUCT-B NG, id=3 PRODUCT-C OK. 마지막 로그 일부 잘림.

**중요: 복원 프로젝트와 원래 Day09 스키마 차이:** 원래 `inspection` 테이블 및 `equipmentName`, `result`, `measuredValue`, `inspectedAt` 필드였으나, 복원 프로젝트는 `inspections` 테이블 및 `productName`, `result`, `inspectedAt` 필드. 원래 측정값 필드는 없음. 복원된 현재 코드 기준으로 Day10 진행해야 함. 새 프로젝트의 샘플 4건은 기존 DB의 4건을 복구했다는 뜻은 아님.

**다음 확인:** 복원된 프로젝트에 `InspectionService.java`가 이미 있는지 확인 후, 없으면 Service 생성; 있으면 Controller 구현 단계로 진행. 자동 샘플 삽입의 중복 방지 여부도 추후 확인.

### Day10 — 복원 프로젝트 Service 미션 진행

**사용자 확인:** 복원된 `inspection-management-api` 프로젝트에는 `InspectionService.java` 파일이 없음.

**진행 미션:** `com.example.inspection.service.InspectionService` 생성. `@Service` 클래스, `private final InspectionRepository repository`, 생성자 주입, `public List<Inspection> findAll() { return repository.findAll(); }` 구현 후 컴파일 오류 확인.

**복원 프로젝트 참고:** 실행 로그의 클래스 경로가 `com.example.inspection.DataInitializer`, `com.example.inspection.InspectionDataChecker`였고 현재 DB 테이블은 `inspections`, 필드는 `productName`, `result`, `inspectedAt`. `Inspection` 및 `InspectionRepository`의 실제 package 선언에 맞춰 import 수정 필요. 기존 데이터 자동 생성/조회는 현재 정상 실행 확인됨. 다음은 REST Controller 구현.

### Day10 — 미션 1 완료, 미션 2 REST Controller 시작

**사용자 제출 결과:** Day10 미션 1 결과: InspectionService 작성 완료, 컴파일 오류 없음.

**판정:** Service 계층 구현 완료(사용자 보고 기준). `@Service`, 생성자 DI, `findAll()` → `repository.findAll()`.

**미션 2 — Controller 구현 (요구사항 기반 예시):**

```java
@RestController
@RequestMapping("/api/inspections")
public class InspectionController {
    private final InspectionService service;

    public InspectionController(InspectionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Inspection> findAll() {
        return service.findAll();
    }
}
```

`com.example.inspection.controller.InspectionController` 생성. STS에서 재시작 후 브라우저 `http://localhost:8080/api/inspections`에서 JSON 배열 확인. 복원된 프로젝트의 `Inspection` import는 실제 package에 맞춰야 함. JSON 직렬화 문제 발생 시 getter 확인. 기존 샘플 DB 데이터는 4건이었으나 현재 건수는 실행에 따라 다를 수 있음.

### Day10 — 미션 2 완료, 미션 3 시작

**사용자 제출 결과:** Day10 미션 2 결과: 브라우저에서 검사 이력 JSON 조회 성공.

**판정:** `GET /api/inspections` REST API 정상 작동 확인(사용자 보고 기준). Controller → Service → Repository → H2 DB → JSON 응답 흐름 완료.

**미션 3 — 단건 조회 메서드 작성 (당시 요구사항):**

Service:

```java
public Inspection findById(Long id) {
    return repository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException(
            "검사 이력을 찾을 수 없습니다. ID: " + id));
}
```

Controller (이후 경로 변수 이름 명시로 수정):

```java
@GetMapping("/{id}")
public Inspection findById(@PathVariable Long id) {
    return service.findById(id);
}
```

추가 및 `PathVariable` import. `http://localhost:8080/api/inspections/1` 접속 후 단일 JSON 객체 확인. 없는 ID의 HTTP 404 처리 개선은 다음 미션으로 보류.

### Day10 — 미션 3 HTTP 500 오류 원인 파악 (2026-11-17)

**사용자 제공 서버 로그:** `java.lang.IllegalArgumentException: Name for argument of type [java.lang.Long] not specified, and parameter name information not available via reflection. Ensure that the compiler uses the '-parameters' flag.`

**진단:** `InspectionController.findById(@PathVariable Long id)`에서 컴파일된 Java 매개변수 이름 메타데이터가 없어 Spring MVC가 URL `{id}`에 대응하는 이름을 추론하지 못함. DB 조회 실패와는 다른 오류이며, 아직 `repository.findById()` 실행 전의 요청 인자 바인딩 오류.

**제시한 최소 수정:**

```java
// 수정 전
@PathVariable Long id

// 수정 후
@PathVariable("id") Long id
```

저장 후 STS 서버 재시작, `GET http://localhost:8080/api/inspections/1` 재시험. 대안으로 Gradle 컴파일 `-parameters` 옵션 활성화 가능. **아직 해결 확인 전이므로 미션 3 완료 처리 금지.**

### Day10 — 미션 3 완료, 미션 4 시작 (2026-11-17)

**사용자 재시험 결과:** `@PathVariable("id")`로 수정 후 `GET /api/inspections/1`에서 ID 1번 검사 이력 JSON 조회 성공. 미션 3 완료.

**Day10 완료:** 미션 1 Service 구현, 미션 2 전체 조회 GET /api/inspections, 미션 3 단건 조회 GET /api/inspections/\{id\}.

**미션 4 — 없는 ID는 HTTP 404 (요구사항 기반 예시):**

```java
public Inspection findById(Long id) {
    return repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "검사 이력을 찾을 수 없습니다. ID: " + id));
}
```

기존 `IllegalArgumentException` 대신 `ResponseStatusException` 사용. `org.springframework.http.HttpStatus`, `org.springframework.web.server.ResponseStatusException` import. 서버 재시작 후 `GET /api/inspections/99999` 테스트, 브라우저 개발자도구 Network에서 상태 코드 404 확인. 아직 결과 제출 전.

### Day10 — 미션 4 완료, 최종 점검 시작 (2026-11-17)

**사용자 제출 결과:** Day10 미션 4 결과: 404 Not Found 응답 확인.

**판정:** `InspectionService.findById`에서 존재하지 않는 ID에 `ResponseStatusException(HttpStatus.NOT_FOUND, ...)`를 적용하여 HTTP 404 응답 성공. Day10 구현 미션 1\~4 모두 완료(사용자 보고 기준): Service, 전체 GET, 단건 GET, 404 예외 처리.

**다음 단계:** Day10 최종 점검 퀴즈를 한 문제씩 진행. 문제 1은 `@PathVariable("id")` 역할 설명. 틀리면 복습 후 재도전. 최종 점검 통과 전 Day10 학습 전체 완료 처리 보류.

### Day10 — 최종 점검 문제 1 정답

**문제:** `@PathVariable("id")`의 역할은? **사용자 답 A — 정답.** URL `{id}` 값을 Java 메서드 매개변수 `id`로 전달. `@PathVariable`은 바인딩 담당, `repository.findById()`가 DB 조회 담당.

**문제 2 출제:** `repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "검사 이력이 없습니다."))`에서 데이터가 없을 때 어떤 결과가 발생하는지 확인. 아직 답변 전.

### Day10 — 최종 점검 문제 2 정답

**사용자 답:** B — 정답. `repository.findById(id)`가 빈 Optional을 반환하면 `orElseThrow`가 `ResponseStatusException(HttpStatus.NOT_FOUND, ...)`을 발생시켜 HTTP 404 Not Found 응답이 됨. **현재 최종 점검 2문제 연속 정답.**

**문제 3 출제:** `GET /api/inspections` 요청 시 Controller → Service → Repository → H2 DB 조회 → JSON 응답 흐름을 이해하는지 확인. 답변 대기.

### Day10 — 최종 점검 문제 3 정답

**사용자 답:** C — 정답. `GET /api/inspections`의 실행 흐름은 Controller → Service → Repository → DB, 조회 결과는 반대 방향으로 돌아와 JSON 응답. **최종 점검 3문제 연속 정답.**

**문제 4 출제:** `InspectionService` 생성자를 통해 `InspectionRepository`를 주입받는 이유(의존성 주입, Spring 관리 객체 활용 및 결합도 완화). 사용자 답변 대기.

### Day10 — 최종 점검 문제 4 정답

**사용자 답:** B — 정답. 생성자 주입을 통해 Service가 Repository를 직접 생성하지 않고 Spring이 관리하는 Bean을 주입받음. 의존성 명확화, 테스트 용이성. **최종 점검 4문제 연속 정답.**

**문제 5 (마지막) 출제:** DB에 ID 1,2,3만 존재할 때 `GET /api/inspections/5` 요청 결과. `findById` + `orElseThrow(ResponseStatusException(HttpStatus.NOT_FOUND))` 흐름 설명. 답변 대기.

### Day10 — 최종 완료 (2026-11-17)

**최종 점검 문제 5:** DB에 ID 1,2,3만 존재할 때 GET `/api/inspections/5` 결과. 사용자 답 **C — 정답**. `repository.findById(5L)` → `Optional.empty()` → `orElseThrow()` → `ResponseStatusException(HttpStatus.NOT_FOUND)` → HTTP 404.

**Day10 최종 결과: 실습 4/4 완료, 최종 점검 5/5 정답.**

- Service 계층 생성 및 Repository 생성자 주입
- `GET /api/inspections` 전체 조회 JSON 응답 확인
- `GET /api/inspections/{id}` 단건 조회 JSON 응답 확인
- 없는 ID HTTP 404 응답 확인
- 디버깅: `@PathVariable Long id` 매개변수 이름 메타데이터 누락으로 발생한 HTTP 500을 `@PathVariable("id")`로 해결

**다음 Day11 예정:** 검사 이력 신규 등록 `POST /api/inspections`, 요청 본문 `@RequestBody`, 저장 `repository.save()`, 입력 검증 및 HTTP 201 등 단계별 실습. Day11은 아직 시작하지 않음.

### Day10 추가 코딩 복습 — 문제 1 정답 (2026-11-17)

**제출 코드의 확인된 구성 (원문 전체가 아닌 학습용 재구성):**

```java
@RestController
@RequestMapping("/api/inspections")
public class InspectionController {
    private final InspectionService service;

    public InspectionController(InspectionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Inspection> findAll() {
        return service.findAll();
    }
}
```

**채점:** 100/100, 요구사항 모두 충족. 문제 범위가 Controller 본문이므로 package/import 생략 감점 없음.

**문제 2 출제:** Controller의 `GET /api/inspections/{id}` 단건 조회 메서드를 직접 작성. `@PathVariable("id") Long id` 명시적 바인딩, `service.findById(id)`, 반환형 `Inspection`. 답변 대기.

### Day10 추가 코딩 복습 — 문제 2 정답 (2026-11-17)

**사용자 제출 코드:**

```java
@GetMapping("/{id}")
public Inspection findById(@PathVariable("id") Long id) {
    return service.findById(id);
}
```

**채점:** 100/100. 경로 매핑, 반환 타입, `@PathVariable("id")` 명시적 바인딩, Service 호출 모두 정확. 추가 코딩 복습 **2문제 연속 만점**.

**문제 3 출제:** Service `findById(Long id)` 구현. `repository.findById(id)` 조회 후 존재 시 Inspection 반환, 없으면 `orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ...))`로 HTTP 404. 답변 대기.

### Day10 추가 코딩 복습 — 문제 3 1차 제출 오답, 재도전 (2026-11-17)

**사용자 제출 오류 코드 (기록에 남은 일부만 재현):**

```java
public Inspection findById(Long id)
// 메서드 중첩 선언 및 괄호 누락이 있었음
repository.findById(id).orElseThrow(
    () -> new ResponseStatusException(HttpStatus.NOT_FOU
ND)
```

원문 전체 코드는 기록에 없으므로 위 블록은 오류 위치를 설명하는 부분 재현.

**평가:** 학습용 60/100, 컴파일 불가. 원인 (1) 메서드 안에 메서드 중첩 선언 (2) `HttpStatus.NOT_FOUND` 상수 식별자 줄바꿈 (3) 괄호 누락. `repository.findById(id)`와 `orElseThrow` 사용 방향은 올바름. 컴파일 가능한 예시 구조 설명 후 **문제 3 재도전 요청**, 아직 정답 처리하지 않음. 문제 4로 넘어가지 않음.

### Day10 추가 코딩 복습 — 문제 3 재도전 정답 (2026-11-17)

**사용자 재제출 코드:**

```java
public Inspection findById(Long id) {
    return repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
}
```

**평가:** 100/100 정답. 적절한 import 및 Repository 필드가 존재하면 문법상 컴파일 가능. 실제 빌드 실행 검증은 하지 않음. 문제 1, 2 첫 시도 정답, 문제 3 재도전 정답으로 **3/5문제 통과**.

**문제 4 출제:** `InspectionRepository extends JpaRepository<Inspection,Long>`에 Spring Data JPA 파생 쿼리 메서드 `findByResult(String result)` 선언하고, `InspectionService.findNgInspections()`에서 `repository.findByResult("NG")`를 반환하는 코드 작성. 반환형 `List<Inspection>`. 답변 대기.

### Day10 추가 코딩 복습 — 문제 4 사전 퀴즈 정답 (2026-11-17)

**사전 복습 문제:** `productName` 필드로 조회하는 Spring Data JPA 파생 쿼리 메서드는? **사용자 답 B — 정답:** `List<Inspection> findByProductName(String productName);`.

**핵심 개념:** `findBy` + Java 엔티티 속성명으로 조건 조회 메서드 선언. 메서드 이름에는 SQL 컬럼명이 아니라 엔티티 필드명 사용. 예: `repository.findByProductName("PRODUCT-A")`.

**다음:** 문제 4 코딩 재도전. `InspectionRepository`에 result 필드 기준 조회 메서드 선언, `InspectionService.findNgInspections()`에서 `"NG"` 전달. 아직 문제 4 완료 전.

### Day10 추가 코딩 복습 — 문제 4 재도전 1차 오답 (2026-11-17)

**Repository 제출 (오답):**

```java
List<Inspection> findByProductName(String productName);
```

**Service 제출 (오답):**

```java
public Inspection findNgInspections() {
    return repository.findByProductName("NG");
}
```

**평가:** 학습용 50/100, 컴파일 불가. `productName` 기준 검색을 작성해 문제 요구인 `result == "NG"`와 불일치. Service 반환 타입이 `Inspection`으로 단건인데 Repository는 `List<Inspection>` 반환하므로 타입 불일치. `findBy` + 엔티티 필드명, 다건 조회 `List<Inspection>`, Repository 호출 이름 일치 복습. **문제 4 재도전 대기**, 아직 통과하지 않음.

### Day10 추가 코딩 복습 — 문제 4 2차 재도전 (2026-11-17)

**Repository 제출 (매개변수 누락):**

```java
List<Inspection> findByResult();
```

**Service 제출:**

```java
public List<Inspection> findNgInspections() {
    return repository.findByResult("NG");
}
```

**평가:** 학습용 85/100. 필드명 `result`, 반환 타입 `List<Inspection>`, Service의 `"NG"` 전달은 정확. 단 Repository 메서드에 매개변수가 없는데 Service에서 문자열 인자를 전달하여 컴파일 불가. `findByResult(String result)`처럼 매개변수를 선언해야 함. **Repository 한 줄만 재도전 요청**; 문제 4 아직 미통과.

### Day10 추가 코딩 복습 — 문제 4 최종 정답 (2026-11-17)

**Repository 최종 제출:**

```java
List<Inspection> findByResult(String result);
```

**Service 최종 코드:**

```java
public List<Inspection> findNgInspections() {
    return repository.findByResult("NG");
}
```

**채점:** 100/100. `result` 필드명, 문자열 매개변수, List 반환, Service 호출 일치. 문법상 컴파일 가능(필요한 import/필드 전제), 실제 빌드 미실행. **4/5문제 통과**.

**문제 5 출제 — 오류 있는 코드:**

```java
@GetMapping("/{id}")
public List<Inspection> findById(@RequestParam Long id) {
    return service.findById(id);
}
```

수정 대상: 반환 타입은 `Inspection`, URL 경로 변수는 `@PathVariable("id") Long id`. 당시 사용자 답변 대기.

### Day10 추가 코딩 복습 — 문제 5 1차 제출 (2026-11-17)

**사용자 제출 코드 (수정 전):**

```java
@GetMapping("/{id}")
public Inspection findById(@RequestParam("id") Long id) {
    return service.findById(id);
}
```

**채점:** 학습용 70/100. 반환 타입을 `List<Inspection>`에서 `Inspection`으로 올바르게 수정했고 Service 호출도 정확. 그러나 `@RequestParam("id")`는 쿼리 파라미터(`/api/inspections?id=7`)를 바인딩하고, `/{id}` 경로(`/api/inspections/7`)에는 `@PathVariable("id")` 필요. 문법 자체는 유효하나 경로 요청에서 id 쿼리 누락 시 일반적으로 400. **문제 5 한 부분 재도전 대기**. Day10 전체 복습 완료 처리 아직 아님.

### Day10 추가 코딩 복습 — 최종 완료 (2026-11-17)

**문제 5 재도전 정답 (100/100):**

```java
@GetMapping("/{id}")
public Inspection findById(@PathVariable("id") Long id) {
    return service.findById(id);
}
```

`List<Inspection>` 대신 단건 `Inspection` 반환, `@RequestParam` 대신 `@PathVariable("id")` 사용으로 두 오류 모두 수정. 기존 Service 및 import 전제에서 문법·요구사항 충족. 실제 프로젝트 빌드 검증은 별도 수행하지 않음.

**Day10 추가 코딩 복습 최종 성적: 5/5문제 통과, 최종 점수 모두 100점.**

| 문제 | 주제 | 최종 결과 |
| --- | --- | --- |
| 1 | Controller 전체 조회 | 100점 (첫 시도) |
| 2 | Controller ID별 조회 | 100점 (첫 시도) |
| 3 | Service Optional 및 HTTP 404 처리 | 100점 (재도전) |
| 4 | Spring Data JPA 파생 쿼리 및 NG 조건 조회 | 100점 (재도전) |
| 5 | Controller 반환 타입·URL 바인딩 디버깅 | 100점 (재도전) |

**핵심 복습:** `@RestController`, `@GetMapping`, Controller→Service→Repository, `JpaRepository`, `Optional.orElseThrow`, `ResponseStatusException(HttpStatus.NOT_FOUND)`, `findByResult(String result)`, `List<Inspection>` vs `Inspection`, `@PathVariable` vs `@RequestParam`.

**학습 성과:** 오류 원인을 피드백으로 확인하고 스스로 수정하여 다섯 문제 모두 통과. 다음 진도 후보: Day11 POST API, `@RequestBody`, 저장과 201 Created 응답.
