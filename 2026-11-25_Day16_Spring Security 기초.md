# Day16 — Spring Security 기초

- 원문: [Notion 학습 기록](https://app.notion.com/p/4220776638c181f99255db96104e032e)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

## 학습 목표

- [ ] 인증과 인가 이해
- [ ] Spring Security 의존성 추가
- [ ] 기본 보안 동작 확인
- [ ] SecurityFilterChain 이해
- [ ] API별 접근 권한 설정
- [ ] PowerShell 테스트

## 미션 1 — 인증과 인가 구분 (진행 중)

인증은 사용자 신원 확인, 인가는 접근 권한 확인이다.

1. 아이디와 비밀번호를 확인하는 상황
2. 로그인한 일반 사용자의 검사 등록 요청을 관리자 권한 부족으로 거부하는 상황
3. 로그인 토큰을 검증하여 사용자를 확인하는 상황

각 상황의 인증/인가 구분 및 이유 제출 대기. 이후 한 미션씩 진행.

### 미션 1 — 첫 제출 (2026-11-24)

사용자 답안: 1. 인증 / 2. 인가 / 3. 인가

채점: 66.7/100 (2/3). 1, 2 정답, 3 오답. 이유는 미제출. 토큰 검증으로 신원을 확인하는 것은 인증이며, 권한 확인은 인가이다.

### 재도전 문제

- 3-A: JWT 유효성 검증 및 사용자 아이디 확인
- 3-B: JWT 역할 확인 및 관리자 전용 API 접근 허용
- 3-C: 미인증 사용자의 보호된 REST API 접근 시 대표 HTTP 상태 코드

답변과 이유 제출 대기.

### 미션 1 — 재도전 답안

- 3-A. 인증, 누구인지 확인하는거니까 — 정답
- 3-B. 인가, 권한이 있는지 확인하는거니까 — 정답
- 3-C. 402, 이거는 인증이 안된 사용자가 접근하는건데 기억이 잘 안나네 — 오답

**채점: 66.7/100 (2/3).** 인증/인가 개념은 정확히 이해함. 미인증 REST API 요청의 대표 상태 코드는 401, 권한 부족은 403, 402는 Payment Required, 리소스 없음은 404.

### 마지막 복습 (진행 중)

- 3-D: 미로그인 사용자의 보호된 검사 조회 API 접근 상태 코드
- 3-E: 로그인한 일반 사용자의 관리자 전용 검사 등록 API 접근 상태 코드
- 3-F: 로그인한 관리자의 존재하지 않는 검사 ID 조회 상태 코드

사용자 답변 대기. 정답 후 Spring Security Gradle 의존성 추가 진행.

### 미션 1 — 최종 복습 정답

사용자 제출: D. 401 / E. 403 / F. 404

**채점: 100/100 (3/3), 미션 1 완료.** 인증과 인가 및 대표 HTTP 상태 코드 구분 성공.

## 미션 2 — Spring Security 의존성 추가 (진행 중)

기존 inspection-management-api의 build.gradle dependencies에 다음 의존성을 추가하고 기존 의존성 유지.

```javascript
implementation 'org.springframework.boot:spring-boot-starter-security'
```

STS 프로젝트 우클릭 → Gradle → Refresh Gradle Project. 확인 문제: implementation의 역할은 무엇인가? 사용자 수정 dependencies 코드 및 설명 제출 대기. 아직 보안 설정 클래스 작성 및 실행 검증 전.

### 미션 2 — 첫 제출 (2026-11-24)

**사용자 설명:** 어떤 boot starter를 쓸지 적어주는 역할이지 않을까?.. 잘 모르겠어

**제출 코드:**

```javascript
dependencies {
    implementation platform(
        'org.springframework.boot:spring-boot-dependencies:4.1.2'
    )
    implementation 'org.springframework.boot:spring-boot-starter-webmvc'
    implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
    implementation 'org.springframework.boot:spring-boot-starter-security'
    runtimeOnly 'org.springframework.boot:spring-boot-h2console'
    runtimeOnly 'com.h2database:h2'
    testImplementation 'org.springframework.boot:spring-boot-starter-test'
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}
```

**채점: 90/100.** Security 의존성 추가 정확, 기존 의존성 유지. implementation 개념 보완 필요. implementation은 컴파일 및 실행 클래스패스에 의존성을 포함하는 설정이며, 뒤의 좌표가 사용할 라이브러리를 지정한다. runtimeOnly는 실행 시, compileOnly는 컴파일 시, testImplementation은 테스트 컴파일 및 실행 시, testRuntimeOnly는 테스트 실행 시 사용. Gradle 동기화 및 서버 실행은 아직 확인되지 않음.

### 미션 2 — 개념 복습

2-A. 컴파일 및 실행에 필요한 의존성 설정 키워드?

2-B. 실행 시에만 필요한 의존성 설정 키워드?

2-C. 테스트 컴파일 및 실행에만 필요한 의존성 설정 키워드?

사용자 답변 대기. 이후 기본 Security 동작 테스트.

### 미션 2 — 개념 복습 정답

사용자 제출: A. implementation / B. runtimeOnly / C. testImplementation

**채점: 100/100 (3/3), 미션 2 완료.** 의존성 설정 코드 및 개념 확인 완료. 실제 Gradle 동기화 및 실행 검증은 다음 미션에서 진행.

## 미션 3 — Spring Security 기본 동작 확인 (진행 중)

Gradle Refresh 후 STS 서버 재시작. Console에서 `Using generated security password` 로그 확인 (비밀번호 자체는 공유하지 않아도 됨). 별도 SecurityConfig 작성 없이 기존 통계 API 호출.

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/inspections/stats" `
    -Method GET `
    -Headers @{Accept="application/json"} `
    -ErrorAction Stop
```

확인 문제: 인증 정보를 전달하지 않은 요청의 예상 HTTP 상태 코드와 이유는 무엇인가? 사용자 예상 및 실제 실행 결과 제출 대기. 아직 실제 실행 검증 전.

## 미션 3 — 실제 테스트 결과

사용자 PowerShell 실행: `Invoke-RestMethod -Uri "http://localhost:8080/api/inspections/stats" -Method GET -Headers @{Accept="application/json"} -ErrorAction Stop`

실제 출력: 원격 서버에서 (401) 권한이 없음 오류를 반환했습니다. FullyQualifiedErrorId: WebCmdletWebResponseException,Microsoft.PowerShell.Commands.InvokeRestMethodCommand.

사용자 설명: HTTP 401이 반환되네, 인증이 안되어있는 사용자라 서버에 접근을 못하는 것 같아.

**채점: 100/100 — 미션 3 완료.** 의존성 추가 후 기본 보안 설정으로 미인증 API 요청 차단 확인. 임시 비밀번호 로그는 별도 확인되지 않음.

## 미션 4 — SecurityFilterChain 기초 (진행 중)

`com.example.inspection.config.SecurityConfig` 클래스 생성. 아래 골격은 완성된 보안 정책이 아니므로 아직 서버 테스트하지 않음.

```java
package com.example.inspection.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // 이후 보안 정책 작성
        return http.build();
    }
}
```

확인 문제: 4-A. @Configuration 역할? 4-B. @Bean 역할? 4-C. HttpSecurity http를 직접 생성하지 않았는데 어떻게 전달되는가? 사용자 클래스 생성 및 답변 대기.

### 미션 4 — 첫 제출 및 피드백 (2026-11-24)

사용자 답안:

- 4-A. @Configuration이 무슨역할을 하는지 모르겠어
- 4-B. @Bean은 스프링 컨테이너에 등록하기 위해 사용해
- 4-C. HttpSecurity http는 의존성 주입된 것 같아

**채점: 66.7/100 (2/3).** B, C 정답. A 개념 보완 필요. @Configuration은 Spring 설정 클래스를 나타내며 @Component를 포함한다. @Bean은 메서드 반환 객체를 컨테이너에 등록한다. HttpSecurity는 Spring Security가 제공하며 메서드 매개변수로 주입된다. [http.build](http://http.build)()는 보안 필터 체인을 생성한다. 클래스 생성 여부 및 실행은 아직 확인되지 않음.

### 재도전 문제

- 4-D. @Configuration과 @Bean의 역할 차이 설명
- 4-E. securityFilterChain()에서 Bean으로 등록되는 객체의 타입
- 4-F. @Bean 메서드 매개변수에 Spring이 필요한 객체를 전달하는 개념

답변 대기. 이후 보안 정책 작성 진행.

### 미션 4 — 재도전 정답

사용자 답안:

- Configuration은 Spring 설정 클래스를 지정하고 Bean은 메서드가 반환하는 객체를 Bean으로 등록하는거야
- SecurityFilterChain 타입이야
- 의존성주입(DI)

**채점: 100/100 (3/3), 미션 4 완료.**

## 미션 5 — API 접근 정책 설정 (진행 중)

학습 메서드: authorizeHttpRequests(), requestMatchers(), permitAll(), authenticated(), anyRequest(), denyAll().

예시:

```java
http.authorizeHttpRequests(auth -> auth
    .requestMatchers("/api/health").permitAll()
    .anyRequest().authenticated()
);
```

실습 요구사항: SecurityConfig의 securityFilterChain 메서드에서 `/api/inspections/stats`, `/api/inspections/ng-rate`는 인증 없이 접근 허용, 나머지 모든 요청은 인증 필요. requestMatchers에 여러 URL 전달 가능. 사용자 직접 작성 대기. HTTP Basic 인증 방식은 다음 미션에서 추가. 아직 실행 검증 전.

### 미션 5 — 첫 제출 및 피드백 (2026-11-24)

**사용자 제출:**

```java
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    // 이후 보안 정책 작성
    http.authorizeHttpRequests(
        auth -> auth.requestMatchers("/api/health").permitAll().anyRequest().authenticated());
    return http.build();
}
```

**채점: 80/100 — 재도전 필요.** 메서드 구조, 람다, permitAll, anyRequest().authenticated(), [http.build](http://http.build)()는 적절. 다만 예시 경로 `/api/health`를 그대로 사용하여 요구사항의 `/api/inspections/stats`, `/api/inspections/ng-rate` 공개 정책 미충족. requestMatchers("경로1", "경로2") 형태로 수정하도록 힌트 제공. 사용자 재제출 대기. 아직 실행 검증 전.

### 미션 5 — 재도전 정답 (2026-11-24)

**사용자 재제출:**

```java
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    // 이후 보안 정책 작성
    http.authorizeHttpRequests(auth -> auth.requestMatchers("/api/inspections/stats", "/api/inspections/ng-rate")
            .permitAll().anyRequest().authenticated());
    return http.build();
}
```

**채점: 100/100 — 미션 5 완료.** 두 통계 경로 permitAll, 나머지 authenticated 정책 충족. 구체적인 경로를 anyRequest보다 먼저 지정. 실제 실행 검증 전.

## 미션 6 — HTTP Basic 인증 설정 (진행 중)

HTTP Basic은 Authorization 헤더에 아이디와 비밀번호를 Base64 인코딩하여 전달하는 인증 방식. Base64는 암호화가 아니므로 실제 서비스에서는 HTTPS 필요.

```java
import org.springframework.security.config.Customizer;
```

```java
http.httpBasic(Customizer.withDefaults());
```

요구사항: 기존 authorizeHttpRequests 정책 유지, HTTP Basic 활성화, [http.build](http://http.build)() 반환, CSRF 등 다른 설정 변경하지 않기. 사용자 메서드 전체 제출 대기. 이후 PowerShell 인증 유무 비교 테스트 예정.

### 미션 6 — 제출 및 채점

```java
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    // 이후 보안 정책 작성
    http.authorizeHttpRequests(auth -> auth.requestMatchers("/api/inspections/stats", "/api/inspections/ng-rate")
            .permitAll().anyRequest().authenticated());
    http.httpBasic(Customizer.withDefaults());
    return http.build();
}
```

**채점: 100/100 — 미션 6 완료.** 기존 접근 정책 유지, HTTP Basic 기본 설정 활성화, 필터 체인 반환 모두 적절. 실제 실행 검증 전.

## 미션 7 — API 보안 정책 테스트 (진행 중)

STS 서버 재시작 후 인증 정보 없이 다음 GET 요청 실행.

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/inspections/stats" -Method GET
Invoke-RestMethod -Uri "http://localhost:8080/api/inspections/ng-rate" -Method GET
Invoke-RestMethod -Uri "http://localhost:8080/api/inspections" -Method GET
```

각 요청의 예상 HTTP 상태 코드 및 실제 PowerShell 결과 제출 대기. 이후 인증 정보를 전달한 보호 API 테스트 예정.

### 미션 7 — 첫 실행 결과 및 디버깅

사용자 보고: 다 403이 떴어.

세 GET API 모두 403 반환 보고. 예상 stats=200, ng-rate=200, inspections=401과 불일치. 실제 전체 로그는 미제출. 미션 7 검증 미완료, 원인 분석 중. 설정 클래스 등록 여부, 서버 재시작 및 반영, 다른 필터 체인, 오류 디스패치 차단 등을 확인할 예정. 기본 CSRF는 GET에 적용되지 않으므로 무작정 비활성화하지 않음. 첫 디버깅 단계로 [SecurityConfig.java](http://SecurityConfig.java) 전체 코드 제출 요청.

### 미션 7 — 디버깅 1단계: 전체 설정 코드 검토

사용자 제출:

```java
package com.example.inspection.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // 이후 보안 정책 작성
        http.authorizeHttpRequests(auth -> auth.requestMatchers("/api/inspections/stats", "/api/inspections/ng-rate")
                .permitAll().anyRequest().authenticated());
        http.httpBasic(Customizer.withDefaults());
        return http.build();
    }
}
```

검토 결과: 제출 코드에서 명백한 오류 발견되지 않음. 실제 설정 적용 여부는 미확인.

### 디버깅 2단계 (진행 중)

[application.properties](http://application.properties)에 `logging.level.org.springframework.security=TRACE` 임시 추가, 서버 완전히 종료 후 재시작, PowerShell로 GET /api/inspections/stats 호출. 실제 응답과 호출 직후 STS Console 로그 제출 요청. 비밀번호 및 인증 정보는 가리고 공유. 원인 해결 후 TRACE 설정 제거 예정. 미션 7 미완료.

### 미션 7 — 재실행 성공

사용자 실제 PowerShell 결과:

- GET /api/inspections/stats: NG=2, OK=7 (성공)
- GET /api/inspections/ng-rate: 22.22222222222222 (성공)
- GET /api/inspections: 401 Unauthorized (WebCmdletWebResponseException)

**채점: 100/100 — 미션 7 완료.** 공개 API 2개 성공, 보호 API 미인증 요청 401 확인. 이전 403은 재실행 후 해소되었으나 당시 로그가 없어 정확한 원인은 미확정. TRACE 임시 설정 제거 안내.

## 미션 8 — HTTP Basic 인증 요청 (진행 중)

기본 사용자 user 및 서버 실행 시 생성된 비밀번호 사용(별도 계정 설정이 없는 경우). 비밀번호 공유 금지. PowerShell에서 Get-Credential로 입력받고 Authorization Basic 헤더 생성.

```powershell
$credential = Get-Credential -UserName "user" -Message "Spring Security Login"
$pair = "$($credential.UserName):$($credential.GetNetworkCredential().Password)"
$encoded = [Convert]::ToBase64String([System.Text.Encoding]::UTF8.GetBytes($pair))
Invoke-RestMethod -Uri "http://localhost:8080/api/inspections" -Method GET -Headers @{Authorization="Basic $encoded"} -ErrorAction Stop
```

확인 문제: 8-A 올바른 인증 정보의 HTTP 상태 코드, 8-B 잘못된 비밀번호의 상태 코드, 8-C Base64는 암호화인지 인코딩인지. 사용자 답변 및 정상 인증 실행 결과 대기.

### 미션 8 — 개념 문제 제출 및 채점

사용자 답안: 8-A. 200 / 8-B. 401 / 8-C. 인코딩일 것 같아

**채점: 100/100 (3/3).** 정상 인증 및 접근 허용 시 200, 잘못된 비밀번호는 401, Base64는 암호화가 아닌 인코딩. 실제 서비스에서는 HTTPS 필요. 개념 문제 통과. 보호된 GET /api/inspections에 올바른 HTTP Basic 인증 정보를 전달한 실제 PowerShell 실행 결과는 아직 미제출. 미션 8 실행 검증 대기 중. 비밀번호 및 Base64 인증 문자열 공유하지 않도록 안내.

### 미션 8 — 실제 인증 테스트 성공

사용자 제출 PowerShell 결과:

```txt
content          : {@{id=1; inspectedAt=2026-11-17T10:13:23.468198; productName=PRODUCT-A; result=OK}, @{id=2; inspectedAt=2026-11-17T10:13:23.468198; productName=PRODUCT-B; result=NG}, @{id=3; inspectedAt=2026-11-17T10:13:23.468198; productName=PRODUCT-C; result=OK}, @{id=4; inspectedAt=2026-11-17T10:13:23.468198; productName=PRODUCT-D; result=OK}...}
empty            : False
first            : True
last             : True
number           : 0
numberOfElements : 9
pageable         : @{offset=0; pageNumber=0; pageSize=20; paged=True; sort=; unpaged=False}
size             : 20
sort             : @{empty=True; sorted=False; unsorted=True}
totalElements    : 9
totalPages       : 1
```

**채점: 100/100 — 미션 8 완료.** 보호된 검사 이력 API에 정상 인증 후 접근 성공, 9개 검사 이력 반환 확인. 잘못된 비밀번호의 401은 개념 답변으로 확인했으며 별도 실행 검증은 하지 않음.

## Day16 최종 평가 — 완료

8/8 미션 완료, 최종 재도전 기준 모두 100점. 인증/인가, Security 의존성, 기본 동작, SecurityFilterChain, API 접근 정책, HTTP Basic, 보안 정책 디버깅 및 실제 인증 테스트 완료. 공개 통계 API 성공, 미인증 보호 API 401, 정상 인증 보호 API 성공 확인. 최초 403의 정확한 원인은 미확정. 임시 TRACE 로그 설정 제거 권장. 다음 학습: Day17 API 문서화(Swagger/OpenAPI).
