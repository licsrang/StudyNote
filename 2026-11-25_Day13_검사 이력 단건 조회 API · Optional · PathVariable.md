# Day13 — 검사 이력 단건 조회 API · Optional · PathVariable

- 원문: [Notion 학습 기록](https://app.notion.com/p/41e0776638c181b086e0d7f77e6f2c13)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

## 학습 목표

- `GET /api/inspections/{id}` 단건 조회 API 구현
- `JpaRepository.findById(Long id)`와 `Optional<Inspection>` 이해
- `@PathVariable`로 경로 변수 받기
- 존재하는 ID 및 없는 ID의 응답 검증

## 시작 상태

Day12 완료: `result` 조건 검색 API 구현, NG 2건, OK 7건, UNKNOWN 빈 배열(200), 필수 파라미터 누락(400) 확인.

## 미션 1 — Optional 개념 이해 (진행 중)

**질문:** `JpaRepository`가 제공하는 `Optional<Inspection> findById(Long id)`에서 반환형을 단순히 `Inspection`이 아닌 `Optional<Inspection>`로 사용하는 이유를 설명하기.

**예시:** ID 2는 존재할 수 있지만 ID 9999는 없을 수 있음.

**상태:** 사용자 답변 대기. 채점 및 피드백 후 다음 미션을 한 개씩 제시할 예정.

### 미션 1 — 1차 답안 및 피드백 (2026-11-20)

**질문:** `JpaRepository.findById(Long id)`가 `Inspection` 대신 `Optional<Inspection>`을 반환하는 이유는?

**사용자 1차 답안:** “Inspection에 NULL값을 넣을수가 없어서 그렇지 않을까?”

**채점: 70/100, 재도전.** `null`과 관련된 문제를 짚은 것은 좋지만 Java의 `Inspection` 참조 변수에는 `null` 대입이 가능함. 핵심은 해당 ID의 레코드가 없을 수 있고 `Optional`이 값의 존재/부재를 명시적으로 표현한다는 것.

**재도전 문제:** `Optional<Inspection> result = repository.findById(9999L);`이고 해당 ID가 DB에 없을 때? A. result가 null, B. 비어 있는 Optional 객체, C. 무조건 NullPointerException. 사용자 선택 대기 중. 정답은 미리 공개하지 않음.

### 미션 1 — 재도전 정답 (2026-11-20)

**사용자 답안:** B. 비어 있는 `Optional` 객체가 된다.

**채점: 100/100 — 미션 1 완료.** `repository.findById(9999L)`에서 데이터가 없으면 `null`이 아니라 빈 `Optional<Inspection>`을 반환함. `result == null`은 false, `result.isPresent()`는 false, `result.isEmpty()`는 true.

### 미션 2 — Service 단건 조회 메서드 구현 (진행 중)

**파일:** `InspectionService.java`

**요구사항:** 메서드 이름 `findById`, 매개변수 `Long id`, 반환형 `Optional<Inspection>`, 본문에서 `repository.findById(id)` 결과를 그대로 반환. `import java.util.Optional;` 필요. `JpaRepository`에서 `findById`가 제공되므로 Repository 수정 불필요. 사용자 코드 제출 및 채점 대기 중; 아직 실행 검증 없음.

### 미션 2 — Service 단건 조회 메서드 제출 (2026-11-20)

**사용자 설명:** 기존에 같은 이름의 메서드가 있어서 주석 처리한 뒤 새 메서드를 작성함.

**제출 코드:**

```java
public Optional<Inspection> findById(Long id) {
    return repository.findById(id);
}
```

**채점: 100/100 — 제출한 메서드 자체는 정답.** 반환형, 매개변수, Repository 호출 모두 정확함. 다만 같은 이름과 같은 매개변수 타입의 기존 메서드를 주석 처리했으므로, 기존 호출부 영향 여부는 아직 검증되지 않음. 실제 빌드/실행 검증 전.

### 미션 3 — 기존 findById 메서드 확인 (진행 중)

**요청:** 주석 처리한 기존 `findById()` 메서드 전체 코드를 제출. 기존 역할과 반환형, 다른 호출부에 미칠 영향을 확인한 후 다음 단계 진행. 사용자의 코드 대기 중.

### 미션 3 — 기존 findById 메서드 확인 (2026-11-20)

**사용자 제출한 기존 메서드:**

```java
public Inspection findById(Long id) {
    return repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "검사 이력을 찾을 수 없습니다. ID: " + id));
}
```

**채점: 100/100 — 기존 코드 확인 완료.** 기존 메서드는 `JpaRepository.findById`의 `Optional`을 `orElseThrow`로 해제하여 데이터 존재 시 `Inspection`을 반환하고, 데이터가 없으면 `ResponseStatusException(HttpStatus.NOT_FOUND, ...)`을 발생시켜 HTTP 404 처리하도록 이미 구현되어 있음. 이번에 추가한 `Optional<Inspection> findById(Long id)`와는 이름/인자 타입이 동일하여 공존 불가. 반환형만 다른 것은 오버로딩이 아님. 기존 메서드 유지가 현재 코드의 404 처리 및 호환성 측면에서 적절하다고 판단.

### 미션 4 — 기존 Service 메서드 복원 및 컴파일 확인 (진행 중)

**요청:** 기존 `Inspection findById(Long id)` 주석 해제, 새 `Optional<Inspection> findById(Long id)`는 삭제 또는 주석 처리. STS에서 컴파일 오류가 없는지 확인하여 보고. 아직 사용자의 수정 및 실행 검증 없음. 다음 단계는 Controller 연결 상태 확인.

### 미션 4 — 기존 Service 메서드 복원 및 컴파일 확인 (2026-11-20)

**사용자 보고:** “컴파일 문제 없” — 기존 `Inspection findById(Long id)` 복원 후 STS에서 컴파일 문제가 없다고 확인함.

**채점: 100/100 — 미션 4 완료.** 사용자 확인에 근거한 컴파일 성공이며, 실제 HTTP 호출은 아직 검증하지 않음.

### 미션 5 — Controller 단건 조회 메서드 확인 (진행 중)

**확인 파일:** `InspectionController.java`

**목표 API:** `GET /api/inspections/{id}`. `@PathVariable`로 URL 경로의 ID를 받아 Service `findById(id)`에 전달하는 기능이 기존에 있는지 확인. `@RequestParam`과 `@PathVariable`의 차이를 설명함.

**사용자에게 요청:** Controller에 기존 `findById()` 메서드가 있다면 전체 코드 제출, 없다면 없다고 보고. 확인 전에는 불필요한 중복 구현을 피함.

### 미션 5 — Controller 기존 단건 조회 코드 확인 (2026-11-20)

**사용자 제출 코드:**

```java
@GetMapping("/{id}")
public Inspection findById(@PathVariable("id") Long id) {
    return service.findById(id);
}
```

**채점: 100/100 — 미션 5 완료.** 경로 변수 `id`를 `@PathVariable("id")`로 받아 Service의 기존 `findById(id)`로 전달하고 `Inspection`을 반환함. 기존 구현이 이미 적절하여 수정 불필요. HTTP 실행 검증은 아직 수행되지 않음.

### 미션 6 — ID 2 단건 조회 API 실행 테스트 (진행 중)

**실행 명령:**

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/inspections/2" `
    -Method GET
```

**예상:** 이전 Day12 데이터 기준 ID 2는 PRODUCT-B, NG. 실제 PowerShell 출력 확인 후 채점 예정. 이후 없는 ID에 대한 404 검증 진행.

### 미션 6 — ID 2 단건 조회 실제 실행 성공 (2026-11-20)

**사용자 PowerShell 출력:**

```txt
id inspectedAt                productName result
-- -----------                ----------- ------
 2 2026-11-17T10:13:23.468198 PRODUCT-B   NG
```

**채점: 100/100 — 미션 6 완료.** `GET /api/inspections/2`로 ID 2의 PRODUCT-B / NG 검사 이력 1건이 정확히 반환됨. Controller의 `@PathVariable`부터 Service/Repository 조회까지 실제 동작 확인.

### 미션 7 — 존재하지 않는 ID의 404 처리 검증 (진행 중)

**실행 명령:**

```powershell
try {
    $response = Invoke-WebRequest `
        -Uri "http://localhost:8080/api/inspections/9999" `
        -Method GET `
        -UseBasicParsing
    $response.StatusCode
}
catch {
    [int]$_.Exception.Response.StatusCode
}
```

**예상 결과:** 404 Not Found. 기존 Service의 `repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ...))` 처리 검증 목적. 사용자 실행 결과 대기 중; 아직 완료 처리하지 않음.

### 미션 7 — 존재하지 않는 ID의 404 응답 실제 검증 성공 (2026-11-20)

**사용자 보고:** `GET /api/inspections/9999` 실행 시 HTTP `404` 정상 출력.

**채점: 100/100 — 미션 7 완료.** Service의 `repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, ...))` 경로가 없는 ID에서 404로 응답함을 확인.

## Day13 최종 완료 기록

**Day13 미션 1\~7 완료.** `Optional<Inspection>`의 빈 값 의미 이해, Service 메서드 작성 및 기존 코드와 중복 확인, 기존 404 처리 Service 복원 후 컴파일 성공(사용자 보고), Controller의 `@PathVariable` 단건 조회 코드 확인, 실제 단건 조회 성공 및 없는 ID 404 응답 확인.

| 검증 요청 | 실제 결과 |
| --- | --- |
| `GET /api/inspections/2` | ID 2, PRODUCT-B, NG 검사 이력 1건 반환 |
| `GET /api/inspections/9999` | HTTP 404 Not Found |

**학습 포인트:** 이미 존재하는 구현을 중복 작성하지 않고 기존 `Optional.orElseThrow` 기반 예외 처리를 이해하고 활용. 다음 학습은 Day14로 진행 예정. Day14는 아직 시작하지 않음.
