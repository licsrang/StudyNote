# Day17 — Swagger / OpenAPI

- 원문: [Notion 학습 기록](https://app.notion.com/p/4230776638c181c5b1ebcebef8b1195c)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

## 학습 목표

inspection-management-api API 문서화 및 Swagger UI 테스트. 기존 Spring Security 유지.

## 진행 상황 (7/7) — 완료

- [x] 미션 1. Swagger와 OpenAPI 개념 이해
- [x] 미션 2. Gradle 의존성 추가
- [x] 미션 3. Spring Security 접근 정책 설정
- [x] 미션 4. Swagger UI 실행 및 확인
- [x] 미션 5. API 설명 애너테이션 작성
- [x] 미션 6. HTTP Basic 인증 연동
- [x] 미션 7. Swagger UI API 테스트

## 미션 1 — 개념 이해 (완료)

OpenAPI: REST API 표준 명세 규격. Swagger: OpenAPI 활용 도구 모음. Swagger UI: 브라우저에서 문서 확인 및 요청 테스트. springdoc-openapi: Spring API 정보를 분석하여 명세 생성.

API 명세서는 URL, HTTP 메서드, 요청 데이터, 응답 데이터 및 상태 코드, 인증 요구사항을 전달한다.

### 확인 문제

1-A. REST API 문서화 표준 명세 규격은?

1-B. 브라우저에서 API 목록을 확인하고 요청을 테스트하는 도구는?

1-C. API 명세서가 프론트엔드 개발자에게 주는 도움은?

사용자 답변 대기. 이후 의존성 버전 호환성 확인 예정.

### 미션 1 — 제출 및 채점

1-A. OpenAPI

1-B. Swagger UI

1-C. 음.. 프론트에서 어떤 데이터를 넘겨줘야할지 더 잘 알 수 있지 않을까?

**100/100 (3/3), 완료.** 요청 및 응답 명세를 통해 프론트엔드와 백엔드 협업 가능.

## 미션 2 — Gradle 의존성 추가 (완료)

공식 문서 [https://springdoc.org/](https://springdoc.org/) 기준 Spring Boot 4.1.x와 springdoc 3.2.1 호환. 실제 빌드는 아직 미검증.

```javascript
implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.1'
```

기존 dependencies에 추가하고 STS Gradle Refresh. 2-A dependencies 전체 제출, 2-B testImplementation으로 추가하면 문제가 발생하는 이유 설명. SecurityConfig 변경은 다음 미션.

### 미션 2 — 제출 및 채점

```javascript
dependencies {
    implementation platform(
        'org.springframework.boot:spring-boot-dependencies:4.1.2'
    )
    implementation 'org.springframework.boot:spring-boot-starter-webmvc'
    implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
    implementation 'org.springframework.boot:spring-boot-starter-security'
    implementation 'org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.1'
    runtimeOnly 'org.springframework.boot:spring-boot-h2console'
    runtimeOnly 'com.h2database:h2'
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}
```

2-B 사용자 답안: test를 붙이면 테스트 환경에서만 작동하기 때문이야.

**100/100 — 완료.** testImplementation은 테스트 컴파일 및 실행 의존성으로 메인 애플리케이션 실행에는 포함되지 않음. Gradle Refresh 및 실제 빌드 성공 여부 미확인.

## 미션 3 — Swagger 보안 접근 정책 (완료)

기존 통계/불량률 공개 정책 및 HTTP Basic 유지. /swagger-ui.html, /swagger-ui/\*\*, /v3/api-docs/\*\*를 permitAll에 추가. 나머지 authenticated 유지. 학습용 문서 공개이며 운영 환경에서는 접근 제한 가능.

3-A. 수정한 securityFilterChain 전체 메서드 제출.

3-B. Swagger UI가 공개되면 UI에서 호출하는 /api/inspections도 인증 없이 접근 가능한가? 이유는?

사용자 답변 대기.

### 미션 3-A — 코드 제출 및 채점

```java
@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        final String STATS = "/api/inspections/stats";
        final String NG_RATE = "/api/inspections/ng-rate";
        final String SWAGGER_HTML = "/swagger-ui.html";
        final String SWAGGER_UI = "/swagger-ui/**";
        final String V3API = "/v3/api-docs/**";
        http.authorizeHttpRequests(auth -> auth.requestMatchers(STATS, NG_RATE, SWAGGER_HTML, SWAGGER_UI, V3API)
                .permitAll()
                .anyRequest()
                .authenticated());
        http.httpBasic(Customizer.withDefaults());
        return http.build();
    }
}
```

**3-A: 100/100.** 기존 정책 유지 및 Swagger 경로 공개 요구사항 충족. final 지역 변수 사용 적절. 클래스 단위 관리가 필요하면 private static final 사용 가능하며 필수 수정 아님. 실제 실행 미검증.

3-B 미제출: Swagger UI 공개 시 보호된 /api/inspections도 인증 없이 호출 가능한지 이유 설명 요청. 미션 3 진행 중.

### 미션 3-B — 제출 및 채점

사용자 답안: 인증 없이 접근할 수 없어, /api/inspections 경로는 추가되어있지 않기 때문이야 세부 정보만 추가되어있기 때문이야.

**100/100 — 미션 3 완료.** Swagger 문서 접근과 실제 API 요청의 인증 정책은 별개.

### 추가 오류 및 해결 방법

사용자 보고: private static 추가 시 `Illegal modifier for parameter STATS; only final is permitted` 발생. 메서드 내부 지역 변수에 private/static을 붙인 것으로 추정. 지역 변수는 final만 사용하거나, 클래스 상수로 관리하려면 메서드 바깥 클래스 영역에 선언.

```java
private static final String STATS = "/api/inspections/stats";
private static final String NG_RATE = "/api/inspections/ng-rate";
private static final String SWAGGER_HTML = "/swagger-ui.html";
private static final String SWAGGER_UI = "/swagger-ui/**";
private static final String V3API = "/v3/api-docs/**";
```

기존 final 지역 변수 방식도 정상. 오류 수정 및 빌드 결과는 아직 미확인.

## 미션 4 — Swagger UI 실행 및 확인 (완료)

오류 수정 후 STS 서버 재시작. [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html) 및 [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs) 접속.

4-A. Swagger UI 화면 캡처 제출.

4-B. /v3/api-docs에 표시되는 데이터 설명.

실제 API 호출은 이후 미션에서 진행. 현재 3/7 완료.

### 미션 4 — 실행 결과 및 채점

사용자 제출: Swagger UI 화면 캡처 및 /v3/api-docs JSON 전체. OpenAPI 3.1.0, title=OpenAPI definition, version=v0, server=[http://localhost:8080](http://localhost:8080). 6개 API 정상 문서화 확인: GET/POST /api/inspections, GET /api/inspections/\{id\}, /stats, /search, /ng-rate. schemas: Inspection, Pageable, PageInspection, PageableObject, SortObject. GET 응답 200 및 POST 201 명세 확인. 실제 API 호출은 아직 미검증. JSON에서 Pageable이 arg0 query object로 표시되는 문서 개선점 발견. 인증 명세는 아직 없음.

**100/100 — 미션 4 완료 (문서 생성 및 화면 확인).** JSON은 실제 검사 데이터가 아닌 API 명세. paths, parameters, requestBody, responses, components.schemas, \$ref 설명. 4-B는 JSON 제출로 확인했으며 별도 사용자 설명은 미제출.

## 미션 5 — API 설명 애너테이션 (완료)

```java
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
```

클래스에 @Tag(name="검사 이력 관리", description="검사 이력 조회, 등록 및 통계 관련 API") 추가. 6개 API 메서드에 각각 @Operation(summary=..., description=...) 추가. 기존 기능 및 로직 유지.

5-A. [InspectionController.java](http://InspectionController.java) 전체 코드 제출.

5-B. summary와 description을 변경하면 실제 API 동작도 변경되는가? 이유 설명.

현재 4/7 완료.

### 미션 5 — 제출 및 채점

```java
@Tag(name = "검사 이력 관리", description = "등록 및 통계 관련 API")
@RestController
@RequestMapping("/api/inspections")
public class InspectionController {
    private final InspectionService service;
    public InspectionController(InspectionService service) {
        this.service = service;
    }
    @Operation(summary = "전체 검사 이력 조회", description = "등록된 모든 검사 이력을 조회합니다.")
    @GetMapping
    public Page<Inspection> findAll(Pageable pageable) {
        return service.findAll(pageable);
    }
    @Operation(summary = "검사 이력 등록", description = "검사 이력을 등록합니다.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Inspection save(@RequestBody Inspection inspection) {
        return service.save(inspection);
    }
    @Operation(summary = "단일 검사 이력 조회", description = "인덱스로 검사 이력을 조회합니다.")
    @GetMapping("/{id}")
    public Inspection findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }
    @Operation(summary = "검사 결과 검색", description = "검사 결과로 검사 이력을 조회합니다.")
    @GetMapping("/search")
    public List<Inspection> findByResult(@RequestParam("result") String result) {
        return service.findByResult(result);
    }
    @Operation(summary = "검사 결과 통계 조회", description = "등록된 모든 검사 결과의 통계를 조회합니다.")
    @GetMapping("/stats")
    public Map<String, Long> getStatistics() {
        return service.getStatistics();
    }
    @Operation(summary = "불량률 조회", description = "등록된 모든 검사 결과의 불량률을 조회합니다.")
    @GetMapping("/ng-rate")
    public double getNgRate() {
        return service.getNgRate();
    }
}
```

5-B 사용자 답안: 실제 API의 동작은 변경되지 않아, 설명과 메인 텍스트만 바뀌기 때문이야.

**100/100 — 미션 5 완료.** 코드 검토 및 개념 정답. 실제 화면 반영 및 빌드는 아직 미검증. 단일 조회 설명의 인덱스는 검사 ID로 변경 권장.

## 미션 6 — Swagger HTTP Basic 인증 연동 (완료)

6-A. com.example.inspection.config 패키지에 [SwaggerConfig.java](http://SwaggerConfig.java) 생성. @Configuration 및 @SecurityScheme(name="basicAuth", type=SecuritySchemeType.HTTP, scheme="basic") 추가. imports: [io.swagger.v3.oas.annotations.security](http://io.swagger.v3.oas.annotations.security).SecurityScheme, io.swagger.v3.oas.annotations.enums.SecuritySchemeType. 기존 SecurityConfig 유지.

6-B. @SecurityScheme 추가 후 기존 http.httpBasic()을 제거해도 되는가? 이유 설명.

인증 방식 등록 후 보호된 API에 SecurityRequirement 적용 예정. 공개 통계 API에는 적용하지 않음. 현재 5/7 완료.

### 미션 6-A — 제출 및 채점

```java
package com.example.inspection.config;

import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@Configuration
@SecurityScheme(name = "basicAuth", type = SecuritySchemeType.HTTP, scheme = "basic")
public class SwaggerConfig {
}
```

**6-A: 100/100.** 패키지, imports, 설정 클래스, HTTP Basic 인증 명세 등록 모두 적절. 클래스 내부가 비어 있어도 애너테이션 기반 명세 생성 가능. Authorize 버튼 실제 표시 여부는 미검증. 개별 API의 SecurityRequirement 적용은 이후 진행.

6-B 미제출: @SecurityScheme 추가 후 기존 SecurityConfig의 http.httpBasic(Customizer.withDefaults())를 제거해도 되는지와 이유 설명 요청. 미션 6 진행 중.

### 미션 6-B — 첫 제출 및 채점

사용자 답안: 제거해도 되지 않을까 따로 베이직 사용할거라고 명시해줬으니까.

**6-B: 0/100, 재도전 필요.** 인증 방식 명세와 실제 인증 기능을 혼동함. @SecurityScheme은 OpenAPI 인증 방식 정의이며 Spring Security 인증 필터를 활성화하지 않는다. http.httpBasic()은 실제 HTTP Basic 인증 처리를 활성화한다. 현재 사용자 정의 SecurityFilterChain에서는 두 설정의 역할이 별개이므로 기존 httpBasic 유지 필요.

### 재도전 문제

6-B-1. 두 설정 중 실제 아이디와 비밀번호 검증을 위한 인증 기능을 활성화하는 것은?

6-B-2. 현재 프로젝트에서 http.httpBasic()을 제거하고 @SecurityScheme만 남겨두면 HTTP Basic 인증이 정상 처리되는가? 이유는?

사용자 재답변 대기. 미션 6-A는 100점 유지, 미션 6 미완료.

### 미션 6-B — 재도전 제출 및 채점

1. http.httpBasic()
2. 정상적으로 처리되지 않아, http.httpBasic()은 실제로 인증 기능을 활성화 하는거고 Swagger는 어떤 인증방식을 사용할건지 알려주기만 하기 때문이야.

**100/100 (2/2) — 미션 6 완료.** 실제 인증 기능과 인증 명세 역할을 정확히 구분함. Authorize 화면은 아직 미검증.

## 미션 7 — Swagger UI 인증 및 API 테스트 (완료)

```java
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
```

```java
@SecurityRequirement(name = "basicAuth")
```

인증 방식 이름은 SwaggerConfig의 SecurityScheme과 일치해야 함. InspectionController의 findAll, save, findById, findByResult에만 적용. 공개 getStatistics, getNgRate에는 적용하지 않음. 기존 SecurityConfig 및 CSRF 유지.

7-A. 수정한 InspectionController 전체 코드 제출.

7-B. 메서드별 선언 대신 클래스에 선언할 경우 API 문서에 어떤 차이가 발생하는지 설명.

코드 검토 후 Swagger UI에서 실제 인증 및 GET API 호출 검증 예정. 현재 6/7 완료.

### 미션 7 — 첫 제출 및 채점

```java
package com.example.inspection.controller;
import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.example.inspection.Inspection;
import com.example.inspection.service.InspectionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
@Tag(name = "검사 이력 관리", description = "등록 및 통계 관련 API")
@RestController
@RequestMapping("/api/inspections")
@SecurityRequirement(name = "basicAuth")
public class InspectionController {
    private final InspectionService service;
    public InspectionController(InspectionService service) {
        this.service = service;
    }
    @Operation(summary = "전체 검사 이력 조회", description = "등록된 모든 검사 이력을 조회합니다.")
    @GetMapping
    public Page<Inspection> findAll(Pageable pageable) {
        return service.findAll(pageable);
    }
    @Operation(summary = "검사 이력 등록", description = "검사 이력을 등록합니다.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Inspection save(@RequestBody Inspection inspection) {
        return service.save(inspection);
    }
    @Operation(summary = "단일 검사 이력 조회", description = "검사 ID로 특정 검사 이력을 조회합니다.")
    @GetMapping("/{id}")
    public Inspection findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }
    @Operation(summary = "검사 결과 검색", description = "검사 결과로 검사 이력을 조회합니다.")
    @GetMapping("/search")
    public List<Inspection> findByResult(@RequestParam("result") String result) {
        return service.findByResult(result);
    }
    @Operation(summary = "검사 결과 통계 조회", description = "등록된 모든 검사 결과의 통계를 조회합니다.")
    @GetMapping("/stats")
    public Map<String, Long> getStatistics() {
        return service.getStatistics();
    }
    @Operation(summary = "불량률 조회", description = "등록된 모든 검사 결과의 불량률을 조회합니다.")
    @GetMapping("/ng-rate")
    public double getNgRate() {
        return service.getNgRate();
    }
}
```

7-B 사용자 답안: 메서드별로 선언하지 않고 클래스에 선언하면 전체적으로 적용이 되는거 아닐까?

**90/100 — 재도전 필요.** import 10/10, basicAuth 이름 20/20, 보호 API 적용 30/30, 공개 API 인증 명세 제외 0/10, 기존 로직 유지 10/10, 개념 문제 20/20. 클래스 수준 선언으로 공개 stats/ng-rate까지 인증 필요로 문서화됨. 실제 Spring Security 정책은 변경되지 않음. 재도전: 클래스 선언 제거 후 findAll, save, findById, findByResult에만 SecurityRequirement 추가. 공개 메서드 제외. 7-B 재답변 불필요. 실제 Swagger 테스트 아직 미실행.

### 미션 7-A — 재도전 제출

```java
@Tag(name = "검사 이력 관리", description = "등록 및 통계 관련 API")
@RestController
@RequestMapping("/api/inspections")
public class InspectionController {
    private final InspectionService service;
    public InspectionController(InspectionService service) {
        this.service = service;
    }
    @SecurityRequirement(name = "basicAuth")
    @Operation(summary = "전체 검사 이력 조회", description = "등록된 모든 검사 이력을 조회합니다.")
    @GetMapping
    public Page<Inspection> findAll(Pageable pageable) {
        return service.findAll(pageable);
    }
    @SecurityRequirement(name = "basicAuth")
    @Operation(summary = "검사 이력 등록", description = "검사 이력을 등록합니다.")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Inspection save(@RequestBody Inspection inspection) {
        return service.save(inspection);
    }
    @SecurityRequirement(name = "basicAuth")
    @Operation(summary = "단일 검사 이력 조회", description = "검사 ID로 특정 검사 이력을 조회합니다.")
    @GetMapping("/{id}")
    public Inspection findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }
    @SecurityRequirement(name = "basicAuth")
    @Operation(summary = "검사 결과 검색", description = "검사 결과로 검사 이력을 조회합니다.")
    @GetMapping("/search")
    public List<Inspection> findByResult(@RequestParam("result") String result) {
        return service.findByResult(result);
    }
    @Operation(summary = "검사 결과 통계 조회", description = "등록된 모든 검사 결과의 통계를 조회합니다.")
    @GetMapping("/stats")
    public Map<String, Long> getStatistics() {
        return service.getStatistics();
    }
    @Operation(summary = "불량률 조회", description = "등록된 모든 검사 결과의 불량률을 조회합니다.")
    @GetMapping("/ng-rate")
    public double getNgRate() {
        return service.getNgRate();
    }
}
```

**재도전 100/100 (코드 및 개념).** 보호 API 4개에만 인증 명세 적용, 공개 API 2개 제외, 기존 로직 유지. 실제 실행 검증 대기.

### 미션 7-C — 실제 Swagger UI 테스트

서버 재시작 후 [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html) 접속.

- [ ] Authorize 버튼 표시
- [ ] 보호 API 4개 자물쇠 표시
- [ ] 공개 API 2개 자물쇠 없음
- [ ] 인증 없이 stats GET 200
- [ ] 인증 없이 search GET 401
- [ ] Authorize 인증 정보 입력
- [ ] 인증 후 search?result=OK GET 200

기존 인증 캐시가 있으면 시크릿 창 사용. POST는 CSRF 영향으로 이번 실행 테스트 제외. 비밀번호 기록하지 않음. Pageable arg0 문서 개선은 별도 후속 확인 사항. 현재 6/7 완료, 마지막 실행 테스트 대기.

### 미션 7-C — 실행 중 인증 오류

사용자 보고: Execute 할때마다 로그인 창이 뜨고 로그인 해도 계속 떠.

원인 미확정. HTTP Basic 인증 실패 가능성 확인 중. 서버 재시작 후 현재 생성 비밀번호 확인, Swagger UI Authorize에서 인증 후 search?result=OK GET 재시도, 반복 팝업 취소 후 401/403 상태 확인 요청. SecurityConfig 변경하지 않음. 실제 실행 검증 및 미션 완료 보류.

### 미션 7-C — 인증 오류 추가 확인

사용자 보고: 로그인 하고 하는데도 안돼.

Authorize 인증 후에도 문제 지속. 원인 미확정. [application.properties](http://application.properties)에 [logging.level.org.springframework.security](http://logging.level.org.springframework.security)=TRACE 추가 후 재시작, 현재 계정으로 인증, GET search?result=OK 실행 직후 STS Console 로그 제출 요청. 비밀번호 및 Authorization 인증 값 가림. 기존 Java 코드 변경 보류. 실행 검증 미완료.

### 미션 7-C — 401 확인

사용자 스크린샷: Swagger Authorize 및 보호 API 자물쇠 잠김 표시, GET /api/inspections/1 실행 중 브라우저 HTTP Basic 로그인 팝업 반복. 사용자 보고: 취소 시 401. Swagger UI 인증 정보 입력 상태와 실제 서버 인증 성공은 별개. Curl 출력에 Authorization: Basic 헤더가 존재하는지 확인 요청(인증 값 공유 금지). 헤더 존재 여부에 따라 전달 문제와 서버 인증 문제를 구분할 예정. 원인 미확정, 테스트 미완료.

### 미션 7-C — TRACE 로그 분석

사용자 제출 로그 핵심: [org.springframework.security](http://org.springframework.security).authentication.BadCredentialsException: 자격 증명에 실패하였습니다. BasicAuthenticationFilter.doFilterInternal → DaoAuthenticationProvider.retrieveUser → InMemoryUserDetailsManager.loadUserByUsername. Caused by: [org.springframework.security](http://org.springframework.security).core.userdetails.UsernameNotFoundException: user not found. Spring Security 7.1.2.

분석: HTTP Basic 인증 필터에 요청이 도달했으나 사용자 조회 단계에서 실패. 실제 등록 계정 또는 입력 사용자 이름 불일치 가능성. 예외 메시지만으로 입력한 정확한 사용자 이름이나 등록 계정은 확정할 수 없음. [application.properties](http://application.properties)의 [spring.security.user.name](http://spring.security.user.name) 및 사용자 이름 공백 확인 요청. properties 제출 시 비밀번호 가림. SwaggerConfig 및 InspectionController 변경 보류. 실행 검증 미완료.

### 미션 7-C — 인증 오류 원인 확인

사용자 보고: 아 이름이 user구나 다른 아이디 입력했어 근데 왜 로그인이 된거지.

원인: 기본 계정 user 대신 다른 사용자 이름 입력. 앞선 UsernameNotFoundException과 일치. Swagger UI의 HTTP Basic Authorize는 인증 정보를 클라이언트에 저장하며 입력 시 서버 인증을 검증하지 않는다. 자물쇠 잠김은 인증 정보 설정 상태이지 서버 인증 성공이 아님. Execute 시 Authorization 헤더 전달 및 Spring Security 실제 검증. Authorize → Logout → user 및 현재 서버 비밀번호로 재인증 후 GET 200 확인 요청. 코드 변경 불필요. 실제 성공 여부는 아직 확인 대기.

### 미션 7-C — 로딩 지속

사용자 보고: 계속 로딩만 되네. 현재 인증 성공 및 로딩 원인 미확정. 시크릿 창에서 [http://localhost:8080/api/inspections/1](http://localhost:8080/api/inspections/1) 직접 접속 및 현재 계정 인증으로 Swagger UI 문제와 서버 문제 분리 요청. 코드 수정 보류.

### 미션 7-C — 단일 조회 성공 및 전체 조회 500

사용자 보고: 아 잘 나와 근데 전체 검사는 500뜨네. 직접 단일 조회 성공으로 HTTP Basic 인증 성공 확인(사용자 보고 기준). 전체 조회 500 원인은 미확정. 기존 OpenAPI 명세에서 Pageable이 arg0 객체로 표시된 점을 근거로 Swagger 파라미터 처리 문제 가능성 확인 중. 직접 GET [http://localhost:8080/api/inspections?page=0&size=5&sort=id,desc](http://localhost:8080/api/inspections?page=0&size=5&sort=id,desc) 테스트 요청. 정상 시 @ParameterObject 적용 검토, 실패 시 서버 예외 로그 확인. 전체 테스트 완료 보류.

### 미션 7-C — 직접 전체 조회 성공

GET /api/inspections?page=0&size=5&sort=id,desc 사용자 제출 결과:

```json
{"content":[{"id":40,"inspectedAt":"2026-11-19T14:16:53.57631","productName":"PRODUCT-F","result":"OK"},{"id":39,"inspectedAt":"2026-11-19T14:01:41.076813","productName":"PRODUCT-F","result":"OK"},{"id":38,"inspectedAt":"2026-11-19T14:00:33.358808","productName":"PRODUCT-E","result":"OK"},{"id":6,"inspectedAt":"2026-11-17T16:01:07.4957","productName":"PRODUCT-E","result":"OK"},{"id":5,"inspectedAt":"2026-11-17T15:35:00","productName":"PRODUCT-D","result":"NG"}],"empty":false,"first":true,"last":false,"number":0,"numberOfElements":5,"pageable":{"offset":0,"pageNumber":0,"pageSize":5,"paged":true,"sort":{"empty":false,"sorted":true,"unsorted":false},"unpaged":false},"size":5,"sort":{"empty":false,"sorted":true,"unsorted":false},"totalElements":9,"totalPages":2}
```

직접 인증 및 페이징 조회 정상. Swagger의 arg0 문서화 문제 가능성이 높으나 500 원인 확정 전. 개선 요청: import org.springdoc.core.annotations.ParameterObject; findAll(@ParameterObject Pageable pageable) 적용 후 서버 재시작 및 Swagger에서 page=0, size=5, sort=id,desc 실행. 여전히 500이면 서버 예외 로그 확인. 실제 Swagger 재테스트 대기.

### 미션 7-C — Swagger 전체 조회 재테스트 성공

사용자 보고: 전체 검사도 잘 나와. 제출 스크린샷 확인: page, size, sort 개별 파라미터 표시, GET /api/inspections?page=0&size=20, Authorization Basic 헤더 존재(값 기록 제외), 서버 응답 200, JSON content 반환. @ParameterObject 적용 후 정상 동작 확인. 기존 500의 정확한 예외 원인은 미확인이나 문서화 개선 후 해결됨. 401은 잘못된 사용자 이름 입력으로 확인. 남은 검증: 미인증 stats 200, 미인증 search 401, 인증 search 200. POST는 CSRF 영향으로 제외. TRACE 로그 설정은 디버깅 종료 후 제거 권장. 스크린샷 인증 값 노출 주의 안내. 미션 7 실행 검증 진행 중.

### 미션 7-C — 최종 실행 검증 완료

사용자 최종 보고: 다 잘 나와 TRACE도 제거했어.

이전 스크린샷 및 사용자 보고 기준 전체 조회 200, 단일 조회 정상, 인증 없이 stats 200, 인증 없이 search 401, 인증 후 search 200 등 남은 테스트 성공. TRACE 제거 완료(사용자 보고). POST 실행은 CSRF 유지로 이번 범위 제외. 기존 500의 정확한 내부 예외는 미확인이나 @ParameterObject 적용 후 정상 응답 확인.

**미션 7 최종 100/100 — 완료.**

# Day17 최종 평가 — 완료

- [x] 미션 1 Swagger/OpenAPI 개념 — 100
- [x] 미션 2 Gradle 의존성 — 100
- [x] 미션 3 Spring Security 접근 정책 — 100
- [x] 미션 4 Swagger UI 실행 — 100
- [x] 미션 5 API 설명 애너테이션 — 100
- [x] 미션 6 HTTP Basic 인증 연동 — 재도전 최종 100
- [x] 미션 7 인증 명세 및 실제 GET 테스트 — 재도전 최종 100

**7/7 완료, 최종 평균 100점.**

핵심: Tag, Operation, SecurityScheme, SecurityRequirement, ParameterObject. Swagger 문서 및 인증 정보 설정과 실제 Spring Security 인증 처리 구분. 디버깅: 401 및 UsernameNotFoundException → 올바른 user 계정 사용; 전체 조회 500 → 직접 호출 성공으로 문제 범위 축소, ParameterObject 적용 후 Swagger 200. TRACE 제거 완료. 인증 정보 스크린샷 노출 주의. 다음 Day18: 쿼리 및 인덱스 학습 예정.
