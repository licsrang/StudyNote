# StudyNote 학습 기록 운영 규칙

이 규칙은 `licsrang/StudyNote`의 Notion 학습 기록 동기화에 적용한다.

## 원본과 저장 구조

- 상세 학습·답안·채점의 원본은 [Notion 31일 취업준비](https://app.notion.com/p/40c0776638c181cbb6f5c220d5f6a555)이며, GitHub에는 Markdown 기록을 남긴다.
- 학습 파일은 `백엔드 구현/YYYY-MM-DD_DayNN_주제.md`로 추가한다. 알고리즘 풀이와 학습 노트는 `알고리즘/`에 추가한다. 백준 문제의 파일명은 `Baekjoon<문제번호>_<영문문제명>.<확장자>`, SWEA 문제의 파일명은 `SWEA<문제번호>_<문제명>.<확장자>` 형식을 사용한다. Java 파일에 `public` 클래스가 있으면 클래스 이름을 확장자를 뺀 파일명과 일치시킨다. 파일명 날짜는 일차별 기록 날짜이며, Day18을 `2026-11-26`으로 두고 Day 번호에 따라 평일 단위로 계산한다. 실제 학습 날짜는 본문에 원문 기준으로 기록한다.
- 같은 Day가 이미 있으면 파일명과 경로를 유지하고 해당 파일만 최소 수정한다. 동일 Day의 새 파일을 중복 생성하지 않는다.
- Day07은 SSAFY 연계 심화 복습, Day08은 기존 Day07의 DB/JPA 과정이다. 현재 31일 과정 번호를 기준으로 매칭한다.
- `백엔드 구현/2026-11-19_검사 이력 API 구현.md`는 검사 이력 API의 종합 요약 문서다. 일차별 상세 문서와 역할이 다르므로 그대로 보존한다.
- 기존 문서, 코드, 오답, 재도전, 당시 진행 상태를 임의로 삭제·이동·덮어쓰지 않는다. 최종 완료 상태는 문서 상단에 별도로 표시한다.

## Day 완료 시 수행할 절차

1. 해당 Day의 실제 학습과 최종 완료 여부를 확인하고 Notion 원문 기록을 먼저 완료한다. 기록이 불완전하면 추측으로 채우지 않고 확인할 항목을 남긴다.
2. 저장소, 연결 계정의 읽기·쓰기 권한, 현재 기본 브랜치와 최신 커밋, 파일 구조, 기존 운영 지침을 확인한다.
3. 해당 Day 문서의 존재 여부와 원문 링크를 대조한다. 신규 일차는 추가하고, 기존 일차는 누락된 기록만 보완한다. 원문을 읽을 수 없으면 이전 대화의 완료 주장만으로 동기화하지 않는다.
4. 학습 날짜·목표·핵심 개념·직접 작성한 코드·구현 기능·오류 원인과 해결·실제 실행/테스트 결과·평가·다음 계획을 기록한다. 원문에 없는 코드나 결과를 만들어 넣지 않는다.
5. 코드 블록과 표, 사용자 답안 및 피드백을 보존한다. Notion 전용 인용·콜아웃·페이지 참조는 GitHub에서 읽을 수 있는 Markdown 인용과 링크로 변환한다. 잘못 닫힌 코드 울타리는 내부 코드 변경 없이 고친다.
6. 미션 코드 검토, 개념 답변, 사용자 실행 보고, 실제 응답 확인을 구분한다. 문서 동기화만 수행했다면 이번 작업에서 API를 재실행한 것처럼 쓰지 않는다. 미검증 원인과 범위 제외 사항도 보존한다.
7. 비밀번호, 토큰, API 키, 세션·쿠키, 개인 인증 사용자명, Authorization/Basic/Bearer 실제 값, 인증값이 보이는 이미지·로그를 제외한다. 필요한 자리는 `${DB_USERNAME}`, `${DB_PASSWORD}`, `[REDACTED]` 등의 표기로 치환하고 변경 사실을 표시한다. 로컬 환경설정이나 인증 파일은 커밋하지 않는다. 자격 증명 값을 포함하지 않는 입력 예제와 빈 비밀번호 설정은 보존할 수 있다.
8. 변경 대상 파일만 점검한다. 일차 누락·중복, 원문 링크, 코드 블록, 표, 완료 판정, 민감 정보, 기존 파일의 보존 여부를 확인한다. 바뀐 내용이 없으면 커밋하지 않는다.
9. 기존 문서 추가 커밋의 `docs:` 형식과 한국어 설명을 따른다. 신규 기록: `docs: DayNN 학습 기록 추가`, 보완: `docs: DayNN 학습 기록 보완`. 이번처럼 여러 일차를 채우는 경우 범위를 제목에 명시한다.
10. 권한과 브랜치 정책이 허용하면 기본 브랜치에 일반 커밋으로 반영한다. 보호 정책이 PR을 요구하면 `codex/` 브랜치와 PR을 사용한다. 강제 푸시나 기존 커밋 재작성은 하지 않는다. 최신 커밋이 바뀌면 변경 내용을 다시 대조한 뒤 반영한다.
11. 반영 후 원격 브랜치의 커밋 SHA와 파일을 다시 확인한다. 변경 일차·추가/보완 파일·민감 정보 제외·검증 범위·커밋 링크를 보고한다. 업로드가 실패하면 완료로 보고하지 않는다.

이 절차는 Day 학습 완료를 처리하는 작업에서 함께 수행한다. 이 파일 자체가 백그라운드 실행이나 완료 감지 자동화를 설치하지는 않는다. 향후 작업자는 해당 Day의 원문과 저장소 권한에 접근할 수 있어야 한다.

## 2026-11-25 동기화 기준

- 확인 계정: `licsrang`; 저장소: `licsrang/StudyNote`; 비공개; 기본 브랜치: `main`; 읽기·쓰기 권한 확인.
- 작업 기준 커밋: `7807684262d3e115f4d2427d7152c6b93c84849d`.
- 기존 학습 문서에는 Day09~17 요약이 있었고, Day01~08은 없었다. 일차별 상세 문서는 Day01~17 모두 없었다.
- 누락된 Day01~08을 추가하고, 요약만 있던 Day09~17은 Notion의 답안·코드·채점·재도전·실행 결과를 보존한 별도 상세 문서로 보완했다.
- 기존 학습 요약과 `BJ1036.java`는 변경하지 않는다. Notion 원문도 변경하지 않는다.
- 17개 페이지의 마지막 완료 판정을 확인했다. 원문의 초기 미완료 체크박스·대기 문구는 당시 기록으로 남긴다.
- Day01은 과정 요약 페이지 자체를 동기화했으며, 연결된 90일 과정 상세 답안 페이지는 원문 링크로 유지한다.
- Day09의 DB 사용자명 2곳을 `${DB_USERNAME}`으로 치환했다. 빈 비밀번호 설정은 유지했다. Day16의 자격 증명 입력 예제에는 실제 비밀번호나 Basic 값이 들어 있지 않다.
- Notion 인용·콜아웃·참조를 Markdown으로 변환하고 빈 목록 태그를 제거했다. Day10의 불일치하는 코드 울타리와 닫는 울타리에 붙은 설명을 분리했다. 학습 코드 자체는 인증 정보 치환 외에 변경하지 않았다.
- 이번 작업은 학습 문서 동기화이며 프로젝트 빌드·API 실행을 재검증하지 않았다. Day16의 최초 403 원인 미확정, 잘못된 비밀번호 401의 별도 실행 미검증, Day17의 기존 500 내부 예외 미확인 및 Swagger POST 실행 제외 기록을 보존했다.

| 일차 | GitHub 상세 기록 | 원문 | 최종 상태 |
| --- | --- | --- | --- |
| Day01 | [Java 컬렉션·Iterator 복습](<백엔드 구현/2026-11-03_Day01_Java 컬렉션·Iterator 복습.md>) | [Notion](https://app.notion.com/p/40c0776638c1817eb4e0e76a6ad81494) | 완료 |
| Day02 | [Java Stream API](<백엔드 구현/2026-11-04_Day02_Java Stream API.md>) | [Notion](https://app.notion.com/p/40c0776638c1816fb1a2c871b2ee5733) | 완료 |
| Day03 | [Java 예외 처리와 Optional](<백엔드 구현/2026-11-05_Day03_Java 예외 처리와 Optional.md>) | [Notion](https://app.notion.com/p/40d0776638c181fdbc7fd1e310e44a15) | 완료 |
| Day04 | [SQL JOIN · GROUP BY · 인덱스](<백엔드 구현/2026-11-06_Day04_SQL JOIN · GROUP BY · 인덱스.md>) | [Notion](https://app.notion.com/p/40d0776638c181f7932ff84cd83b8dd1) | 완료 |
| Day05 | [HTTP · REST API · Git](<백엔드 구현/2026-11-09_Day05_HTTP · REST API · Git.md>) | [Notion](https://app.notion.com/p/40e0776638c181a3adaee379014a5a29) | 완료 |
| Day06 | [Spring Boot 프로젝트 구성](<백엔드 구현/2026-11-10_Day06_Spring Boot 프로젝트 구성.md>) | [Notion](https://app.notion.com/p/40e0776638c1811c86aef826c2b8583a) | 완료 |
| Day07 | [Day01~06 × SSAFY 강의 연계 심화 복습](<백엔드 구현/2026-11-11_Day07_Day01~06 × SSAFY 강의 연계 심화 복습.md>) | [Notion](https://app.notion.com/p/4130776638c1815992cdfbca83d1932e) | 완료 |
| Day08 | [Spring Boot DB 연동 · JPA 기초](<백엔드 구현/2026-11-12_Day08_Spring Boot DB 연동 · JPA 기초.md>) | [Notion](https://app.notion.com/p/4100776638c18153a6e2fd3abdc07f05) | 완료 |
| Day09 | [Spring Boot · JPA · H2 프로젝트 구축](<백엔드 구현/2026-11-13_Day09_Spring Boot · JPA · H2 프로젝트 구축.md>) | [Notion](https://app.notion.com/p/41b0776638c181f5a7a0c871ab7a4d68) | 완료 |
| Day10 | [REST API 조회 · Service · Controller · 코딩 복습](<백엔드 구현/2026-11-16_Day10_REST API 조회 · Service · Controller · 코딩 복습.md>) | [Notion](https://app.notion.com/p/41b0776638c181109d43e707b990e6c2) | 완료 |
| Day11 | [POST API · 검사 이력 등록](<백엔드 구현/2026-11-17_Day11_POST API · 검사 이력 등록.md>) | [Notion](https://app.notion.com/p/41b0776638c181238654ee450f813699) | 완료 |
| Day12 | [검사 이력 검색 API · Spring Data JPA](<백엔드 구현/2026-11-18_Day12_검사 이력 검색 API · Spring Data JPA.md>) | [Notion](https://app.notion.com/p/41d0776638c181a6870cc5e8f4f2e3f0) | 완료 |
| Day13 | [검사 이력 단건 조회 API · Optional · PathVariable](<백엔드 구현/2026-11-19_Day13_검사 이력 단건 조회 API · Optional · PathVariable.md>) | [Notion](https://app.notion.com/p/41e0776638c181b086e0d7f77e6f2c13) | 완료 |
| Day14 | [검사 이력 페이징 · 정렬 API](<백엔드 구현/2026-11-20_Day14_검사 이력 페이징 · 정렬 API.md>) | [Notion](https://app.notion.com/p/41e0776638c1819993a5d537fbf46073) | 완료 |
| Day15 | [검사 결과 OK·NG 통계 API](<백엔드 구현/2026-11-23_Day15_검사 결과 OK·NG 통계 API.md>) | [Notion](https://app.notion.com/p/4210776638c1818bab52e95d28549690) | 완료 |
| Day16 | [Spring Security 기초](<백엔드 구현/2026-11-24_Day16_Spring Security 기초.md>) | [Notion](https://app.notion.com/p/4220776638c181f99255db96104e032e) | 완료 |
| Day17 | [Swagger · OpenAPI](<백엔드 구현/2026-11-25_Day17_Swagger · OpenAPI.md>) | [Notion](https://app.notion.com/p/4230776638c181c5b1ebcebef8b1195c) | 완료 |
| Day18 | [쿼리 및 인덱스 최적화](<백엔드 구현/2026-11-26_Day18_쿼리 및 인덱스 최적화.md>) | [Notion](https://app.notion.com/p/4240776638c181a5937ffdceb1ce912e) | 완료 |
