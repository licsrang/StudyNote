# Day05 — HTTP · REST API · Git (11월 6일 · 선행 학습)

- 원문: [Notion 학습 기록](https://app.notion.com/p/40e0776638c181a3adaee379014a5a29)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

> 30일 취업준비 · Day04 SQL 학습 완료 후 진행. HTTP 요청/응답, REST API, Git을 백엔드 실무 관점에서 이해하고 문제를 하나씩 풀며 원본 답안과 피드백을 누적한다.

## 학습 목표

- HTTP 요청(Request)과 응답(Response)의 구성 이해
- GET / POST / PUT / PATCH / DELETE의 목적과 멱등성 구분
- 200 / 201 / 204 / 400 / 401 / 403 / 404 / 409 / 500 상태 코드 이해
- REST API의 리소스 중심 URL과 메서드 설계
- Git의 작업 디렉터리, 스테이징, 커밋, 브랜치, 원격 저장소 흐름 이해
- Java/Spring Boot 검사 이력 관리 API 사례에 적용

## 1. HTTP 기초

HTTP는 클라이언트와 서버가 요청과 응답을 주고받기 위한 프로토콜이다. 일반적인 웹 API에서는 클라이언트가 요청을 보내고 서버가 처리 결과를 응답한다. HTTP는 기본적으로 무상태(stateless)이며 각 요청은 독립적으로 해석된다. 로그인 상태 등은 쿠키·세션·토큰 등의 추가 메커니즘으로 다룬다.

### 요청(Request)

```javascript
GET /api/inspections?result=NG HTTP/1.1
Host: example.com
Accept: application/json
```

- 메서드: GET — 조회 의도
- 경로: /api/inspections — 검사 이력 리소스
- 쿼리: result=NG — 필터 조건
- 헤더: Accept — 원하는 응답 형식
- 본문(Body): 요청에 따라 있을 수도, 없을 수도 있음

### 응답(Response)

```javascript
HTTP/1.1 200 OK
Content-Type: application/json

[{"id":101,"machineId":1,"result":"NG"}]
```

- 상태 코드: 요청 처리 결과
- 헤더: 응답 데이터 형식 등의 메타데이터
- 본문: 반환할 데이터

## 2. HTTP 메서드

| 메서드 | 대표 목적 | 검사 이력 API 예시 |
| --- | --- | --- |
| GET | 조회 | GET /api/inspections |
| POST | 생성 | POST /api/inspections |
| PUT | 대상 리소스 전체 교체 | PUT /api/inspections/101 |
| PATCH | 일부 필드 수정 | PATCH /api/inspections/101 |
| DELETE | 삭제 | DELETE /api/inspections/101 |

GET은 안전한(safe) 메서드이며 GET, PUT, DELETE는 의미상 멱등(idempotent)이다. 멱등은 동일한 요청을 여러 번 적용했을 때 의도한 서버 상태 효과가 한 번 적용한 것과 같다는 뜻이다. POST와 PATCH는 일반적으로 멱등이 보장되지 않지만 API 설계에 따라 멱등하게 구현할 수 있다. PUT은 전체 교체 의미이므로 필드 일부만 변경할 때 PATCH가 더 적합하다.

## 3. HTTP 상태 코드

| 코드 | 의미 | 대표 상황 |
| --- | --- | --- |
| 200 OK | 요청 성공 | 조회·수정 후 응답 데이터 반환 |
| 201 Created | 리소스 생성 성공 | POST 생성 |
| 204 No Content | 성공, 응답 본문 없음 | DELETE 성공 |
| 400 Bad Request | 잘못된 요청 | 필수 입력 누락 등 |
| 401 Unauthorized | 인증 필요 또는 인증 실패 | 유효한 인증 정보 없음 |
| 403 Forbidden | 권한 없음 | 인증은 되었지만 접근 금지 |
| 404 Not Found | 리소스 없음 | 존재하지 않는 검사 ID |
| 409 Conflict | 현재 상태와 충돌 | 중복 생성 등 |
| 500 Internal Server Error | 서버 내부 오류 | 처리 중 예상치 못한 오류 |

## 4. REST API 설계

REST는 리소스(명사)를 URI로 식별하고 HTTP 메서드로 동작을 표현하는 설계 스타일이다. 실제 API의 REST 준수 정도는 URI 형태뿐 아니라 무상태성, 일관된 인터페이스 등 여러 제약에 좌우된다.

```javascript
GET    /api/inspections
GET    /api/inspections/101
POST   /api/inspections
PATCH  /api/inspections/101
DELETE /api/inspections/101
GET    /api/inspections?machineId=1&result=NG
```

권장: `GET /api/inspections/101`처럼 리소스 중심으로 표현한다. `GET /api/getInspection?id=101`처럼 동사를 URL에 중복하는 방식은 가급적 피한다.

## 5. Git 기본 흐름

- 작업 디렉터리: 파일을 실제로 수정하는 곳
- 스테이징 영역(Index): 다음 커밋에 포함할 변경을 고르는 곳
- 로컬 저장소: 커밋으로 버전을 기록하는 곳
- 원격 저장소: GitHub 등 협업·공유 위치

```bash
git status
git add .
git commit -m "Add inspection API"
git branch feature/inspection-api
git switch feature/inspection-api
git push -u origin feature/inspection-api
```

`git add`는 커밋이 아니라 스테이징이다. `git commit`은 로컬 이력을 기록한다. `git push`는 로컬 커밋을 원격으로 전송한다. `git pull`은 원격 변경을 가져와 현재 브랜치에 통합한다.

## 실습 및 문제 풀이

학습 문제는 한 번에 한 문제씩 제시한다. 사용자의 원본 답변을 그대로 기록하고 10점 만점 채점 및 해설을 남긴다. 틀리거나 이해가 부족하면 같은 개념의 변형 문제로 재도전하고, 이해가 확인되기 전에는 다음 문제로 넘어가지 않는다.

### 문제 1 — HTTP 요청 분석

다음 요청을 읽고 4개 항목을 설명한다.

```javascript
GET /api/inspections?machineId=2&result=NG HTTP/1.1
Host: localhost:8080
Accept: application/json
```

1. 어떤 HTTP 메서드인가? 이 메서드의 목적은?
2. 요청하는 리소스 경로(path)는?
3. machineId=2와 result=NG는 무엇을 의미하는가?
4. Accept: application/json 헤더는 어떤 의미인가?

**답안 상태:** 미제출 — 사용자 답변 대기. 제출 시 원본 답변, 점수, 해설을 이 아래에 기록한다.

## 완료 기준

- [ ] HTTP 요청/응답의 주요 요소 설명
- [ ] 메서드별 목적과 멱등성 구분
- [ ] 주요 상태 코드 적용
- [ ] REST API 경로와 메서드 설계
- [ ] Git add/commit/push/branch 흐름 설명
- [ ] 실전 문제 및 오답 복습 완료
- [ ] Day05 최종 점검 통과

## 문제 1 — HTTP 요청 분석: 답안 및 피드백

**사용자 답안 (원문)**

1. machineID가 2인 데이터 중 NG결과만 보기 위해 사용하는 메서드
2. /api/inspections
3. 찾으려는 데이터의 조건
4. 응답 데이터 형식을 나타냄

**채점: 8/10점 — 부분 정답, 복습 필요**

- 1번 (1/3): 조회 의도는 이해했으나 HTTP 메서드의 이름인 GET을 명시하지 않음. GET은 일반적인 조회 메서드이며 machineId=2와 result=NG는 별도의 쿼리 파라미터 조건임.
- 2번 (2/2): /api/inspections는 요청 리소스 경로. 정답.
- 3번 (3/3): machineId=2와 result=NG는 조회할 데이터의 조건. 정답. 각각 장비 ID 2 및 결과 NG를 의미함.
- 4번 (2/2): Accept: application/json은 클라이언트가 JSON 형식의 응답을 원한다는 의미. 정답. 실제 응답 형식은 Content-Type으로 표시됨.

**복습 상태:** 아직 미통과. GET 메서드와 경로 및 쿼리 파라미터의 역할을 구분하는 문제 1-A 재도전 후 이해 확인 시 문제 2 진행.

## 문제 1-A — HTTP 요청 분석 오답 복습 및 재도전

**사용자 답안 (원문)**

1. GET 메서드, 데이터를 조회하기 위해 사용해
2. 조회할 리소스의 경로야
3. status가 ACTIVE인 데이터로 조호회 범위를 제한하는 조건이야

**채점: 10/10점 — 복습 통과**

- 1번 (4/4): GET 메서드와 데이터 조회 목적을 정확하게 구분함.
- 2번 (3/3): /api/machines가 조회 대상 리소스의 경로라는 설명 정확함.
- 3번 (3/3): status=ACTIVE가 ACTIVE 상태인 데이터만 조회하도록 제한하는 쿼리 파라미터 조건이라는 설명 정확함.
- 최초 문제 1의 8/10점에서 문제 1-A 재도전 10/10점으로 개선. 메서드, 경로, 쿼리 파라미터 역할 이해 확인.

**다음 학습:** 문제 2 — GET, POST, PUT, PATCH, DELETE의 역할과 차이.

## 문제 2 — HTTP 메서드 선택과 PUT/PATCH 차이

**사용자 답안 (원문)**

1. GET
2. POST
3. PATCH
4. PUT
5. DELETE
6. PUT은 해당 정보의 모든 데이터를 새로운 데이터로 교체할 때 사용하고 PATCH는 해당 정보의 일부 데이터만 수정 할 때 사용해

**채점: 10/10점 — 완전 정답, 복습 없이 통과**

- 1번 (1/1): GET은 검사 이력 목록 조회. 정답.
- 2번 (1/1): POST는 새 검사 이력 등록. 정답.
- 3번 (1/1): PATCH는 result 필드 일부 변경. 정답.
- 4번 (1/1): PUT은 대상 검사 이력 전체 교체. 정답.
- 5번 (1/1): DELETE는 검사 이력 삭제. 정답.
- 6번 (5/5): PUT 전체 교체와 PATCH 일부 변경의 차이를 정확하게 설명함.

**추가 학습:** 멱등성은 같은 요청을 여러 번 적용해도 의도된 최종 서버 상태 효과가 한 번 적용한 것과 같다는 뜻. GET, PUT, DELETE는 의미상 멱등이며 POST, PATCH는 일반적으로 멱등성이 보장되지 않음.

**다음 학습:** 문제 3 — HTTP 상태 코드와 상황별 응답 선택.

## 문제 3 — HTTP 상태 코드 채점 및 오답 복습

**사용자 답안 (원문)**

1. 200
2. 201
3. 204
4. 400
5. 401
6. 403
7. 500
8. 401은 사용자가 로그인을 하지 않은 상태에서 인증이 필요한 API를 호출한 상황이고 403은 사용자가 로그인은 했지만 필요한 API에 접근 가능한 권한이 없는 상황이야

**채점: 9/10점 — 4번 오답, 복습 필요**

- 1번 (1/1): 조회 성공 200 OK. 정답.
- 2번 (1/1): 새 리소스 생성 성공 201 Created. 정답.
- 3번 (1/1): 응답 본문 없는 삭제 성공 204 No Content. 정답.
- 4번 (0/1): 사용자 400, 정답 404 Not Found. 요청 형식은 올바르지만 해당 검사 ID가 존재하지 않으므로 404가 적절함. 400은 잘못된 요청 형식이나 입력값 등 요청 자체의 문제에 사용.
- 5번 (1/1): 인증되지 않은 요청 401. 정답.
- 6번 (1/1): 권한 없는 접근 403. 정답.
- 7번 (1/1): 예상치 못한 서버 내부 오류 500. 정답.
- 8번 (3/3): 401 인증 정보 부재와 403 권한 부족의 차이를 정확하게 설명함.

**복습 상태:** 미통과. 400 Bad Request와 404 Not Found 구분을 문제 3-A에서 재도전한 뒤 통과 시 문제 4로 진행.

## 문제 3-A — 400/404 구분 재도전 결과

**사용자 답안 (원문)**

1. 404
2. 400
3. 404의 경우에는 요청 자체가 잘못 된 것이고, 400은 요청한 데이터가 없기 때문이야

**채점: 0/10점 — 재복습 필요**

- 1번 (0/3): 숫자 ID가 필요한 API에 hello를 전달하여 형식 검증에 실패한 상황. 문제의 가정상 정답은 400 Bad Request. 사용자 답변은 404.
- 2번 (0/3): 올바른 숫자 ID 999에 해당하는 장비가 존재하지 않는 상황. 정답은 404 Not Found. 사용자 답변은 400.
- 3번 (0/4): 400과 404의 의미를 반대로 설명함. 400은 요청 자체의 형식·입력 문제, 404는 요청한 리소스를 찾을 수 없는 상황.

**보충 설명:** 400 Bad Request = 잘못된 요청, 404 Not Found = 리소스 없음. 실제 API의 상태 코드는 라우팅·검증 구현에 따라 달라질 수 있으나 본 학습 문제에서는 숫자 ID 검증 실패를 400으로 가정.

**학습 상태:** 아직 미통과. 문제 3-B에서 다시 확인하고 통과 전까지 문제 4로 넘어가지 않음.

## 문제 3-B — 400/404 구분 최종 복습 통과

**사용자 답안 (원문)**

1. 400
2. 404
3. 400은 잘못된 요청, 404는 존재하지 않는 데이터

**채점: 10/10점 — 복습 통과**

- 1번 (3/3): 필수 입력값 machineId 누락으로 요청이 잘못된 경우 400 Bad Request. 정답.
- 2번 (3/3): 요청한 123번 검사 이력이 데이터베이스에 존재하지 않는 경우 404 Not Found. 정답.
- 3번 (4/4): 400은 잘못된 요청, 404는 존재하지 않는 데이터라고 정확하게 구분함.

**문제 3 최종 학습 기록:** 최초 9/10점 → 3-A 0/10점(두 개념 반대로 기억) → 3-B 10/10점(정확히 구분). 최종 복습 통과. 다음 문제 4 — REST API 경로와 메서드 설계 진행.

## 문제 4 — REST API 설계: 최초 답안 및 복습

**사용자 답안 (원문)**

1. GET /api/machines
2. GET /api/machines?ID=15
3. PUT /api/inspections
4. PATCH /api/machines/101?ID=15
5. DELETE /api/machines/101?ID=15
6. 모르겠어.. 난이도가 너무 어려워 ㅠ

**채점: 2/10점 — 개념 복습 필요**

- 1번 (2/2): 전체 장비 목록 조회 GET /api/machines. 정답.
- 2번 (0/1): GET /api/machines?ID=15도 서버가 지원하면 특정 장비 조회가 가능하지만, 이 문제에서 연습하는 리소스 식별 경로는 GET /api/machines/15. 완전히 불가능한 URL은 아니며 권장 설계 패턴과 다름.
- 3번 (0/2): 신규 장비 등록은 POST /api/machines. PUT은 보통 지정한 리소스의 전체 교체, inspections는 검사 이력 리소스이므로 대상도 잘못됨.
- 4번 (0/2): 이름 일부 변경은 PATCH /api/machines/15. PATCH 메서드는 맞았지만 경로의 101과 쿼리의 15가 충돌함.
- 5번 (0/1): 삭제는 DELETE /api/machines/15. DELETE 메서드는 맞았지만 ID 지정이 혼재됨.
- 6번 (0/2): 미답변. REST 스타일에서는 URI로 리소스(명사)를 나타내고 HTTP 메서드로 수행할 동작을 나타내므로 deleteMachine 같은 동사 중복이 불필요함.

**학습 지원:** 사용자가 난이도를 어렵게 느끼므로 개념을 단순화함. /api/machines는 장비 컬렉션, /api/machines/15는 15번 장비 하나. GET/POST/PATCH/DELETE는 동작, 경로는 대상. ?status=ACTIVE 등은 필터 조건. 문제 4-A를 더 쉬운 단계별 형태로 출제하고 통과 전까지 문제 5로 진행하지 않음.

## 문제 4-A — REST API 기초 개념 복습 통과

**사용자 답안 (원문)**

1. 15번 장비 하나
2. POST
3. DELETE /api/machines/15
4. 메서드는 어떤 동작을 수행할지 정하는 역할이고, URL는 어떤 데이터를 사용할지 정하는 역할이야

**채점: 10/10점 — 기초 개념 복습 통과**

- 1번 (2/2): /api/machines/15는 15번 장비 하나를 나타냄. 정답.
- 2번 (2/2): 신규 리소스 생성에 POST 사용. 정답.
- 3번 (3/3): DELETE /api/machines/15로 특정 장비 삭제. 정답.
- 4번 (3/3): HTTP 메서드는 동작을, URL은 대상 리소스를 지정한다는 원칙을 정확하게 설명함.

**학습 진행:** 문제 4 최초 2/10점 → 문제 4-A 10/10점으로 기초 개념 개선. 직접 REST API를 작성하는 문제 4-B로 이어서 확인하고, 이를 통과하면 문제 4 전체 완료 및 문제 5로 진행.

## 문제 4-B — REST API 직접 작성 최종 통과

**사용자 답안 (원문)**

1. GET /api/inspections
2. POST /api/inspections
3. PATCH /api/inspections/25
4. DELETE /api/inspections/25

**채점: 10/10점 — 전 문항 정답**

- 1번 (2/2): GET /api/inspections로 전체 검사 이력 목록 조회. 정답.
- 2번 (2/2): POST /api/inspections로 신규 검사 이력 생성. 정답.
- 3번 (3/3): PATCH /api/inspections/25로 25번 검사 이력의 result 필드 일부 수정. 정답.
- 4번 (3/3): DELETE /api/inspections/25로 25번 검사 이력 삭제. 정답.

**문제 4 완료 판정:** 최초 2/10점 → 4-A 기초 개념 10/10점 → 4-B 직접 작성 10/10점. REST API의 메서드(동작)와 경로(리소스) 구분 및 직접 설계 능력 확인. 문제 4 최종 완료. 다음 문제 5 — Git 기본 명령어 학습으로 진행.

## 문제 5 — Git 기본 명령어: 최초 답안 및 피드백

**사용자 답안 (원문)**

1. git add
2. git commit
3. git push
4. git status
5. git branch
6. add는 변경된 내용을 커밋할 수 있도록 준비하는 단계이고

commit은 로컬저장소에 변경 내용을 기록하는 단계이고

push는 변경된 데이터를 원격 저장소에 전송하는 단계야

**채점: 9/10점 — 5번 오답, 복습 필요**

- 1번 (1/1): git add는 변경 사항을 스테이징하는 명령. 정답.
- 2번 (1/1): git commit은 스테이징한 변경을 로컬 저장소에 기록. 정답.
- 3번 (1/1): git push는 로컬 커밋을 원격 저장소에 전송. 정답.
- 4번 (1/1): git status는 현재 변경 및 스테이징 상태 확인. 정답.
- 5번 (0/1): 사용자 답변 git branch, 정답 git pull. git pull은 원격 변경을 가져와 현재 브랜치에 통합하며 git branch는 브랜치 조회·생성에 사용.
- 6번 (5/5): add(커밋 준비), commit(로컬 기록), push(원격 전송)의 차이를 정확하게 설명함.

**복습 상태:** 아직 미통과. git pull과 git branch의 차이를 문제 5-A에서 재도전하고 통과한 경우에만 다음 학습으로 진행.

## 문제 5-A — Git 명령어 복습 최종 통과

**사용자 답안 (원문)**

1. git pull
2. git branch feature/login
3. git switch feature/login
4. pull은 원격 저장소에서 최신 변경 사항을 들고 오는거고 branch는 새로운 브랜치를 생성 할 때 사용해

**채점: 10/10점 — 전 문항 정답**

- 1번 (2/2): git pull로 원격 변경 사항을 가져와 현재 브랜치에 통합. 정답.
- 2번 (2/2): git branch feature/login으로 새 브랜치 생성. 정답.
- 3번 (2/2): git switch feature/login으로 기존 브랜치로 이동. 정답.
- 4번 (4/4): pull은 원격 저장소 변경 사항 가져오기, branch는 새 브랜치 생성으로 역할을 올바르게 구분함. 보충: pull은 현재 브랜치에 통합하며 branch는 목록 조회도 가능함.

**문제 5 완료 판정:** 최초 9/10점 → 문제 5-A 10/10점. Git 기본 명령어 및 pull/branch/switch 구분 확인. 문제 5 최종 완료. 다음 단계: Day05 HTTP·REST API·Git 종합 최종 점검 진행(최종 점검 전 Day05 전체 완료로 처리하지 않음).

## 문제 5-A — Git 명령어 복습 최종 통과 (누락 기록 보완)

**사용자 답안 (원문)**

1. git pull
2. git branch feature/login
3. git switch feature/login
4. pull은 원격 저장소에서 최신 변경 사항을 들고 오는거고 branch는 새로운 브랜치를 생성 할 때 사용해

**채점: 10/10점**

- 1번 (2/2): git pull은 원격 변경 사항을 가져와 현재 브랜치에 통합. 정답.
- 2번 (2/2): git branch feature/login은 새 브랜치 생성. 정답.
- 3번 (3/3): git switch feature/login은 기존 브랜치로 이동. 정답.
- 4번 (3/3): pull과 branch의 차이를 정확하게 설명. 보충: git branch는 브랜치 조회에도 사용.

**문제 5 최종 완료:** 최초 9/10점 → 복습 5-A 10/10점.

## Day05 최종 종합 점검 — 10/10점 · Day05 완료

**사용자 답안 (원문)**

1. 404
2. POST api/inspections
3. PATCH api/inspections/50
4. add commit push
5. pull

**채점: 10/10점 — 최종 통과**

- 1번 (2/2): 존재하지 않는 검사 이력은 404 Not Found. 정답.
- 2번 (2/2): 새 검사 이력 등록 POST /api/inspections. 사용자 답안에 URL 앞 /가 생략되었지만 개념 정확, 정답 인정.
- 3번 (2/2): 검사 이력 50번의 일부 수정 PATCH /api/inspections/50. URL 앞 / 생략은 표기상 보완 사항, 개념 정확.
- 4번 (2/2): git add → git commit → git push 순서 정확. 실제 명령 예: git add . / git commit -m "Add inspection API" / git push origin main.
- 5번 (2/2): 원격 변경 사항을 가져와 통합하는 명령은 git pull. 정답.

**Day05 최종 완료 판정:** HTTP 요청 및 메서드, HTTP 상태 코드, REST API 설계, Git 기본 명령어, 종합 점검 모두 완료. 종합 점검 10/10점. 다음 학습으로 진행 가능.
