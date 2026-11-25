# Day12 — 검사 이력 검색 API · Spring Data JPA

- 원문: [Notion 학습 기록](https://app.notion.com/p/41d0776638c181a6870cc5e8f4f2e3f0)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

## 학습 목표

기존 `inspection-management-api` 프로젝트에 검사 결과(OK/NG) 조건 검색 API 추가. Day12\~14 커리큘럼의 검색·정렬·페이징 단계 중 검색부터 시작한다.

## 진행 원칙

- 한 번에 한 미션씩 제시하고 사용자가 직접 코드를 작성한다.
- 제출 코드 채점, 오류·재도전, 실행 검증을 순서대로 기록한다.
- 구현 및 실행 검증 전에는 완료 처리하지 않는다.

## 미션 1 — Repository 검색 메서드 작성 (진행 중)

**파일:** `InspectionRepository.java`

**목표:** `result` 필드를 기준으로 검색하는 Spring Data JPA 파생 쿼리 메서드를 선언.

**조건:** 반환형 `List<Inspection>`, 인자 `String result`, 메서드 이름은 `findBy...` 규칙. Controller와 Service는 수정하지 않음.

**힌트로 제공한 예시:**

```java
List<Inspection> findByProductName(String productName);
```

**사용자 제출:** 검색 메서드 선언 한 줄을 기다리는 중. 아직 채점 및 실행 검증하지 않음.

### 미션 1 — 1차 제출 및 채점 (2026-11-19)

**사용자 제출:**

```java
List<Inspection> findByProductName(String productName);
```

**채점: 70/100 (재도전).** Java 선언 문법, `List<Inspection>` 반환형, `findBy...` 규칙, `String` 매개변수는 적절하나 검색 기준이 요구사항인 `result`가 아니라 `productName`임. 예시 코드를 그대로 제출한 것으로 보임.

**피드백 및 힌트:** 메서드 이름의 `ProductName`을 실제 검색할 엔티티 필드 `result`에 맞게 바꾸고 매개변수 이름도 수정하도록 안내. **정답 코드는 제공하지 않았음.** 사용자의 수정 제출을 기다리는 중이며 미션 1 미완료.

### 미션 1 — 재도전 정답 (2026-11-19)

**사용자 제출:**

```java
List<Inspection> findByResult(String result);
```

**채점: 100/100, 코드 정답.** 반환형, 파생 쿼리 메서드 명명 규칙, 엔티티의 `result` 필드, 매개변수 모두 적절함. Spring Data JPA가 `result` 조건 검색 쿼리를 생성할 수 있음. 실제 API 실행 검증은 Service 및 Controller 연결 후 수행 예정.

### 미션 2 — Service 검색 메서드 구현 (진행 중)

**파일:** `InspectionService.java`

**요구사항:** `public List<Inspection> findByResult(String result)` 메서드를 작성하고 내부에서 `repository.findByResult(result)` 호출 결과를 반환. 기존 `save` 메서드는 유지. 사용자가 작성한 코드를 제출하면 채점하고 수정/다음 미션으로 진행. 아직 구현 확인 및 실행 검증 없음.

### 미션 2 — Service 검색 메서드 제출 및 채점 (2026-11-19)

**사용자 제출 코드:**

```java
public List<Inspection> findByResult(String result) {
    return repository.findByResult(result);
}
```

**채점: 100/100, 코드 작성 통과.** 반환형, 매개변수, Repository 호출 및 결과 반환 모두 요구사항 충족. 실제 빌드/실행 검증 전이므로 코드 작성만 완료로 표시.

### 미션 3 — Controller 검색 API 구현 (진행 중)

**파일:** `InspectionController.java`

**목표 요청:** `GET /api/inspections/search?result=NG`

**요구사항:** 기존 전체 조회/POST 유지, 새 메서드에 `@GetMapping("/search")`, 반환형 `List<Inspection>`, 매개변수 `@RequestParam String result`, 내부에서 `return service.findByResult(result);`. `@RequestParam`은 URL 쿼리 파라미터를 메서드 인자에 바인딩하는 애너테이션이라고 설명함. 사용자가 직접 메서드를 작성해 제출할 예정. 아직 코드 제출 및 실행 검증 없음.

### 미션 3 — Controller 검색 API 1차 제출 및 채점 (2026-11-19)

**사용자 제출:**

```java
@GetMapping("/search")
public List<Inspection> findById(@RequestParam("result") String result) {
    return service.findByResult(result);
}
```

**채점: 95/100.** GET 경로, 쿼리 파라미터 바인딩, 반환형, Service 위임 모두 정확해 기능상 올바름. 다만 Controller 메서드 이름 `findById`는 실제로 ID가 아니라 `result`로 검색하므로 오해를 유발함. 실행 동작에는 영향 없으나 의미 있는 메서드명으로 변경 권장.

**재도전:** Service의 `findByResult`와 동일한 이름으로 Controller 메서드명을 변경하고 전체 메서드를 다시 제출하도록 요청. 아직 100점 및 실제 API 검증 완료 처리하지 않음.

### 미션 3 — Controller 검색 API 재도전 정답 (2026-11-19)

**사용자 제출 코드:**

```java
@GetMapping("/search")
public List<Inspection> findByResult(@RequestParam("result") String result) {
    return service.findByResult(result);
}
```

**채점: 100/100 — 코드 작성 통과.** 메서드명을 실제 기능과 일치하는 `findByResult`로 수정했고, GET 경로, 쿼리 파라미터, 반환형, Service 위임 모두 적절함. 실행 검증 전이므로 기능 완료 판정은 보류.

### 미션 4 — 검색 API 실행 테스트 (진행 중)

**실행 요청:** STS에서 변경사항 저장 후 Spring Boot 서버 실행 확인. PowerShell에서 다음 명령 실행:

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/inspections/search?result=NG" `
    -Method GET
```

**완료 조건:** NG 검사 이력만 반환되는지 확인. 사용자의 실제 PowerShell 출력이나 오류 로그를 기다리는 중. 아직 검증 완료 아님.

### 미션 4 — NG 조건 검색 API 실제 실행 성공 (2026-11-19)

**사용자 실행:**

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/inspections/search?result=NG" `
    -Method GET
```

**실제 PowerShell 출력:**

```txt
id inspectedAt                productName result
-- -----------                ----------- ------
 2 2026-11-17T10:13:23.468198 PRODUCT-B   NG
 5 2026-11-17T15:35:00        PRODUCT-D   NG
```

**판정: 100/100, 미션 4 완료.** NG 결과 두 건이 반환되었고 OK 결과는 포함되지 않음. Repository→Service→Controller 검색 경로가 정상 동작함을 확인.

### 미션 5 — OK 조건 검색 실행 (진행 중)

**요청 명령:**

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/inspections/search?result=OK" `
    -Method GET
```

**목표:** 같은 API가 `OK` 조건에서도 OK 검사 이력만 반환하는지 검증. 사용자 결과를 기다리는 중이며 아직 완료 처리하지 않음.

### 미션 5 — OK 조건 검색 API 실행 성공 (2026-11-19)

**사용자 실행:**

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/inspections/search?result=OK" `
    -Method GET
```

**실제 PowerShell 출력:**

```txt
id inspectedAt                productName result
-- -----------                ----------- ------
 1 2026-11-17T10:13:23.468198 PRODUCT-A   OK
 3 2026-11-17T10:13:23.468198 PRODUCT-C   OK
 4 2026-11-17T10:13:23.468198 PRODUCT-D   OK
 6 2026-11-17T16:01:07.4957   PRODUCT-E   OK
38 2026-11-19T14:00:33.358808 PRODUCT-E   OK
39 2026-11-19T14:01:41.076813 PRODUCT-F   OK
40 2026-11-19T14:16:53.57631  PRODUCT-F   OK
```

**채점: 100/100, 미션 5 완료.** OK 검색에서 7건, 앞선 NG 검색에서 2건 반환. 각각 해당 결과값만 포함됨.

### 미션 6 — 결과 없는 검색 테스트 (진행 중)

**PowerShell 실행 명령:**

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/inspections/search?result=UNKNOWN" `
    -Method GET
```

**목표:** 일치하는 검색 결과가 없을 때 API가 빈 목록을 반환하는지, 오류를 반환하는지 확인. 출력 없음도 그대로 보고하도록 안내. 아직 사용자 실행 결과 없음.

### 미션 6 — UNKNOWN 검색 시 PowerShell 출력 없음 (추가 검증 중)

**사용자 제출:** `Invoke-RestMethod -Uri "http://localhost:8080/api/inspections/search?result=UNKNOWN" -Method GET` 실행 시 아무것도 출력되지 않음.

**분석:** Spring Data JPA의 `List<Inspection>` 검색 결과가 비어 있다면 API는 일반적으로 빈 JSON 배열 `[]`을 반환함. PowerShell `Invoke-RestMethod`에서 빈 배열은 출력이 없을 수 있으므로, 현재 결과만으로 HTTP 상태 코드와 본문을 확정할 수 없음. **미션 6 완료 처리 보류.**

**다음 한 단계 — HTTP 응답 직접 확인:**

```powershell
$response = Invoke-WebRequest `
    -Uri "http://localhost:8080/api/inspections/search?result=UNKNOWN" `
    -Method GET `
    -UseBasicParsing

$response.StatusCode
$response.Content
```

**예상 정상 응답:** `200`, `[]`. 실제 사용자 결과를 기다리는 중.

### 미션 6 — 검색 결과 없음 처리 최종 검증 성공 (2026-11-19)

**사용자 확인:** `Invoke-WebRequest`로 HTTP 응답 확인 결과 `200`, `[]`가 정상 출력됨.

**채점: 100/100 — 미션 6 완료.** `result=UNKNOWN`에서 HTTP 200과 빈 JSON 배열이 반환됨을 실제로 확인. Day12 현재까지 검증된 검색 결과: NG 2건, OK 7건, UNKNOWN 0건.

### 미션 7 — 필수 쿼리 파라미터 누락 시 상태 코드 예상 (진행 중)

**현 Controller:** `@RequestParam("result") String result` (`required=true` 기본값).

**질문:** `GET /api/inspections/search`처럼 `result`를 생략하면 200(전체 조회), 400(필수 파라미터 누락), 404(경로 없음), 500(내부 오류) 중 어떤 상태 코드가 예상되는가? 사용자 예상 답안을 먼저 받고 이후 실제 API 테스트 예정. 아직 답안 제출 없음.

### 미션 7 — 필수 파라미터 누락 예상 답안 채점 (2026-11-19)

**사용자 예상 답안:** `400`

**채점: 100/100 — 개념 정답.** `@RequestParam("result")`의 기본 설정 `required=true`이므로 `GET /api/inspections/search`에서 `result`를 생략하면 Spring MVC가 400 Bad Request를 반환할 것으로 예상됨. 실제 실행 검증은 아직 미완료.

**실행 검증 요청:**

```powershell
try {
    $response = Invoke-WebRequest `
        -Uri "http://localhost:8080/api/inspections/search" `
        -Method GET `
        -UseBasicParsing
    $response.StatusCode
}
catch {
    [int]$_.Exception.Response.StatusCode
}
```

**확인할 결과:** HTTP 400. 사용자의 실행 결과 대기 중.

### 미션 7 — 필수 파라미터 누락 실제 검증 성공 (2026-11-19)

**사용자 실행 결과:** `GET /api/inspections/search` (result 파라미터 생략) 요청 시 HTTP `400` 출력 확인.

**최종 채점: 100/100 — 미션 7 완료.** Spring MVC의 필수 `@RequestParam("result")` 누락 처리 예상과 실제 응답이 일치함.

## Day12 최종 완료 기록

**Repository → Service → Controller 검색 API 구현 및 실제 검증 완료.**

| 테스트 | 결과 |
| --- | --- |
| `GET /api/inspections/search?result=NG` | NG 2건 |
| `GET /api/inspections/search?result=OK` | OK 7건 |
| `GET /api/inspections/search?result=UNKNOWN` | HTTP 200, `[]` |
| `GET /api/inspections/search` | HTTP 400 |

**Day12 미션 1\~7 모두 완료.** 다음 학습은 Day13에서 검사 이력 ID 단건 조회 API (`GET /api/inspections/{id}`), `@PathVariable`, `Optional`, `findById()`를 단계별로 진행할 예정. Day13은 아직 시작하지 않음.
