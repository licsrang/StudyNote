# Day04 — SQL JOIN · GROUP BY · 인덱스 (11월 5일 · 선행 학습)

- 원문: [Notion 학습 기록](https://app.notion.com/p/40d0776638c181f7932ff84cd83b8dd1)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

> 30일 취업준비 · Day03 완료 후 선행 학습. SQL을 직접 작성하고 답안·채점·오답 노트를 이 페이지에 순서대로 기록한다.

## 학습 목표

- SELECT, WHERE, ORDER BY 복습
- INNER JOIN과 LEFT JOIN의 차이 이해
- GROUP BY와 COUNT, SUM, AVG 활용
- HAVING과 WHERE의 차이 구분
- 인덱스의 목적과 장단점 이해
- 검사 이력 데이터로 SQL 쿼리 직접 작성

## 1. SQL JOIN

서로 다른 테이블을 공통 키로 연결해 조회하는 문법이다.

### 실습 데이터

**machines — 검사 장비**

| id | name |
| --- | --- |
| 1 | Camera-A |
| 2 | Camera-B |
| 3 | Camera-C |

**inspections — 검사 이력**

| id | machine\_id | result |
| --- | --- | --- |
| 101 | 1 | OK |
| 102 | 1 | NG |
| 103 | 2 | OK |
| 104 | 2 | OK |

### INNER JOIN

양쪽 테이블에서 연결 조건에 일치하는 행만 반환한다.

```sql
SELECT m.name, i.result
FROM machines m
INNER JOIN inspections i ON m.id = i.machine_id;
```

결과는 Camera-A 두 건, Camera-B 두 건으로 총 4행이다. 검사 이력이 없는 Camera-C는 제외된다.

### LEFT JOIN

왼쪽 테이블의 모든 행을 유지하고 오른쪽 테이블에 연결되는 행이 없으면 오른쪽 열을 NULL로 채운다.

```sql
SELECT m.name, i.result
FROM machines m
LEFT JOIN inspections i ON m.id = i.machine_id;
```

Camera-C도 결과에 나타나며 result는 NULL이다.

## 2. GROUP BY

같은 값끼리 묶어 집계한다.

```sql
SELECT machine_id, COUNT(*) AS inspection_count
FROM inspections
GROUP BY machine_id;
```

- COUNT(\*): 행 개수
- SUM(열): 합계
- AVG(열): 평균
- WHERE: 그룹으로 묶기 전 행 필터링
- HAVING: GROUP BY로 묶은 후 집계 결과 필터링

```sql
SELECT machine_id, COUNT(*) AS inspection_count
FROM inspections
GROUP BY machine_id
HAVING COUNT(*) >= 2;
```

## 3. 인덱스(INDEX)

인덱스는 특정 열의 값을 빠르게 찾도록 돕는 자료구조다. 자주 검색하거나 JOIN 조건에 쓰이는 열에 유용할 수 있다. 다만 저장 공간을 차지하고 INSERT/UPDATE/DELETE 때 유지 비용이 발생한다. 실제 효과는 데이터 분포와 실행 계획에 따라 달라진다.

```sql
CREATE INDEX idx_inspections_machine_id
ON inspections(machine_id);
```

## 문제 풀이 및 피드백

문제마다 직접 작성한 원본 답변, 점수, 해설, 수정 쿼리를 누적한다.

### 문제 1 — INNER JOIN 결과 예측

위의 machines, inspections 테이블에 다음 SQL을 실행하면 결과 행은 몇 개일까? 그리고 Camera-C가 결과에 나타나는지 이유와 함께 설명해 보자.

```sql
SELECT m.name, i.result
FROM machines m
INNER JOIN inspections i ON m.id = i.machine_id;
```

**사용자 답변 (원문)**

1. 3행
2. 포함돼
3. 잘 모르겠어

**평가: 0/10점 — INNER JOIN 개념 복습 필요**

- 1번: 정답은 4행. Camera-A에 검사 이력 2건, Camera-B에 2건이 연결되므로 총 4행.
- 2번: Camera-C는 검사 이력이 없어서 INNER JOIN 결과에서 제외됨.
- 3번: INNER JOIN은 양쪽 테이블의 JOIN 조건에 일치하는 행만 반환함.

**실제 결과**

| name | result |
| --- | --- |
| Camera-A | OK |
| Camera-A | NG |
| Camera-B | OK |
| Camera-B | OK |

**핵심 복습:** JOIN 결과의 행 수는 장비 수와 같을 필요가 없다. 한 장비에 여러 검사 이력이 연결되면 장비 이름도 여러 행에 나타난다.

**다음 학습:** 문제 2 — LEFT JOIN 결과 예측.

## 완료 기준

- [ ] INNER JOIN / LEFT JOIN 차이 설명
- [ ] GROUP BY / HAVING 쿼리 작성
- [ ] 인덱스 장단점 설명
- [ ] 실전 SQL 문제와 오답 기록

## 문제 1-A — INNER JOIN 오답 복습 및 재도전

**사용자 답변 (원문)**

1. 4행
2. 3번, 0번, 1번
3. 포함 안돼, inspections 테이블에 machine\_id에 맞는 데이터를 machines 테이블에서 가져오는데 2번 id를 가지고 있는 데이터가 없기 때문이야

**채점: 10/10점 — 복습 통과**

- 전체 4행: 정답.
- Camera-A 3행, Camera-B 0행, Camera-C 1행: 모두 정답.
- Camera-B 제외 이유: inspections에 machine\_id = 2인 행이 없어 [machines.id](http://machines.id) = inspections.machine\_id 조건을 충족하지 않으므로 INNER JOIN 결과에서 제외됨. 설명 정확함.
- 최초 문제 1은 0/10점이었지만 데이터 조건을 바꾼 재도전에서 행 개수와 제외 이유까지 정확하게 설명했으므로 INNER JOIN 개념 이해 확인.

**다음 학습:** 문제 2 — LEFT JOIN 결과 예측. 앞으로 오답이 발생하면 개념 복습 → 유사 문제 재도전 → 이해도 확인 후 다음 문제로 진행.

## 문제 2 — LEFT JOIN 결과 예측

**사용자 답변 (원문)**

1. 5행
2. 2, 2, 1

3, NULL

**3번 답변:** INNER JOIN은 JOIN쪽 테이블에 일치하는 데이터가 있어야만 FROM테이블 데이터를 표시해주는데 LEFT JOIN은 모든 FROM 테이블 데이터를 표시해줘

**채점: 10/10점 — 완전 정답, 복습 없이 통과**

- 전체 결과 5행: 정답. Camera-A 2행, Camera-B 2행, Camera-C 1행.
- Camera-C는 일치하는 검사 이력이 없지만 LEFT JOIN이 왼쪽 machines 행을 유지하므로 나타나며, 오른쪽 inspections.result는 NULL.
- INNER JOIN은 ON 조건에 일치하는 양쪽 행만 반환하고 LEFT JOIN은 왼쪽의 모든 행을 유지한다는 설명 정확함.
- 보충: LEFT JOIN이 왼쪽 행을 유지하더라도 오른쪽에서 여러 행이 매칭되면 결과 행 수는 왼쪽 테이블의 행 수보다 많아질 수 있음.

**다음 학습:** 문제 3 — GROUP BY와 COUNT로 장비별 검사 이력 건수 집계.

## 문제 3 — GROUP BY와 COUNT 집계

**사용자 답변 (원문)**

1. 3행
2. 3, 2, 1
3. inspections 테이블의 id별로 1씩 나올 것 같아
4. 해당 id의 데이터가 얼마나 존재하는지 확인하기 위해서 사용하는 것 같아

**채점: 7/10점 — 부분 정답, 복습 필요**

- 1번: GROUP BY machine\_id 결과는 3개 그룹이므로 3행. 정답.
- 2번: machine\_id 1, 2, 3의 COUNT(\*)는 각각 3, 2, 1. 정답.
- 3번: 오답. `SELECT COUNT(*) FROM inspections;`는 전체 6행을 세므로 결과가 6인 1행만 반환함. id별로 1행씩 출력하지 않음.
- 4번: 같은 키 값의 행을 묶어 그룹별 개수나 합계, 평균 등을 집계한다는 취지로 대체로 정답. GROUP BY 자체는 개수를 세지 않으며 COUNT가 개수를 계산함.
- 주의: `SELECT machine_id, COUNT(*) FROM inspections`처럼 GROUP BY만 삭제하고 machine\_id를 그대로 선택하면 표준 SQL에서는 유효하지 않은 집계 쿼리.

**복습 상태:** 아직 미통과. GROUP BY 유무와 COUNT(\*)의 의미를 구분하는 유사 문제 3-A 재도전 후 이해가 확인되면 다음 문제로 진행.

## 문제 3-A — GROUP BY / COUNT 오답 복습

**사용자 답변 (원문)**

1. 1행, 5
2. 2행, 1 = 2, 2 = 3
3. COUNT(\*)는 그룹의 데이터가 몇개가 존재하는지 확인하는 역할이야, GROUP BY는 어떤 데이터로 그룹을 묶을지 정하는 역할이야

**채점: 10/10점 — 복습 통과**

- SQL A `SELECT COUNT(*) FROM inspections`는 5행 전체를 집계하여 1행, 값 5 반환. 정답.
- SQL B `GROUP BY machine_id`는 두 그룹을 만들고 각각 machine\_id 1 → 2건, 2 → 3건 반환. 정답.
- COUNT(\*)는 집계 대상 행 개수를 세며, GROUP BY는 집계할 그룹의 기준 열을 정한다는 설명 정확함. 그룹이 없으면 전체 행을 집계함.
- 문제 3 최초 7/10점에서 유사 문제 재도전 10/10점으로 개선. 개념 이해 확인 후 다음 문제 진행.

**다음 학습:** 문제 4 — WHERE와 HAVING의 차이.

## 문제 4 — WHERE와 HAVING

**사용자 답변 (원문)**

1. 2행, 1 = 1, 2 = 2
2. 2행, 1 = 3, 2 = 2
3. WHERE는 그룹으로 묶기 전에 필터링하는거고, HAVING은 그룹을 묶고 난 뒤에 필터링 하는거야

**채점: 10/10점 — 통과**

- SQL A: `WHERE result = 'NG'`로 먼저 NG만 남긴 뒤 `GROUP BY machine_id`를 적용하므로 2행, 1번=1건, 2번=2건. 정답.
- SQL B: 모든 검사 이력을 장비별로 묶은 뒤 `HAVING COUNT(*) >= 2`를 적용하므로 2행, 1번=3건, 2번=2건. 정답.
- WHERE는 그룹화 전 행 단위 필터, HAVING은 그룹화 후 그룹 단위 필터라는 설명 정확함.
- 보충: HAVING은 COUNT, SUM, AVG 같은 집계 결과 조건에 특히 유용함.

**다음 학습:** 문제 5 — 인덱스(INDEX)의 역할과 장단점.

## 문제 5 — SQL 인덱스(INDEX)

**사용자 답변 (원문)**

1. 전체 행을 하나 씩 다 확인할 필요없이 인덱스를 활용해 필요한 데이터를 효율적으로 찾을 수 있기 때문
2. 인덱스를 많이 만들수록 좋은건 아니야, 저장공간을 더 많이 차지하기 때문이야
3. 잘 모르겠어
4. 사용하지 않을 수도 있지

**채점: 6/10점 — 복습 필요**

- 1번 (3/3): 인덱스를 이용해 불필요한 전체 테이블 탐색을 줄일 수 있다는 목적을 정확하게 설명함.
- 2번 (2/2): 인덱스가 저장 공간을 추가로 차지한다는 단점을 정확하게 설명함. 보충: INSERT/UPDATE/DELETE 시 인덱스 유지 비용도 발생.
- 3번 (0/3): machine\_id를 자주 WHERE 조건으로 조회한다면 해당 열의 인덱스로 원하는 장비의 검사 이력 위치를 빠르게 찾을 수 있어 검색 비용을 줄일 가능성이 있음. 사용자 미이해.
- 4번 (1/2): 인덱스가 있어도 사용하지 않을 수 있다는 판단은 맞음. 다만 전체 행의 큰 비율을 읽어야 하거나 인덱스 사용 비용이 더 큰 경우 옵티마이저가 전체 테이블 스캔을 선택할 수 있다는 이유가 빠짐.

**복습 상태:** 미통과. 인덱스 적용 열 선택, 선택도, 조회 대비 쓰기 비용, 실행 계획의 인덱스 미사용 이유를 유사 문제 5-A로 확인한 뒤 다음 문제 진행.

## 문제 5-A — 인덱스 오답 복습 및 재도전

**사용자 답변 (원문)**

1. 100만건 중 100건만 찾으면 되는데 인덱스를 사용하지 않으면 모든 데이터를 다 확인해야하기 때문에
2. OK데이터 수와 전체 데이터 수가 비슷하기 때문에
3. 추가/삭제/수정 시 인덱스도 함께 관리를 해야하기 때문에 쓰기 비용이 증가해

**채점: 10/10점 — 복습 통과**

- 1번: 전체 100만 건 중 100건만 조회하는 선택도 높은 조건에서는 machine\_id 인덱스로 조회 비용을 줄일 가능성이 큼. 정답. 단, 인덱스가 없다고 반드시 모든 행을 하나씩 확인하는 것은 아니며 실행 계획에 따라 다름.
- 2번: OK가 95만 건으로 전체 100만 건의 대부분이므로 result 인덱스가 있어도 전체 테이블 스캔이 더 효율적일 수 있음. 정답.
- 3번: INSERT/UPDATE/DELETE 시 인덱스 유지 비용이 추가되어 쓰기 성능에 부담이 생김. 정답.
- 최초 문제 5는 6/10점이었지만 재도전 10/10점으로 인덱스 적용 이유와 비용을 모두 설명함. 이해 확인, 통과.

**다음 학습:** 문제 6 — JOIN과 GROUP BY를 결합한 실전 SQL 작성.

## 문제 6 — JOIN + GROUP BY 실전 SQL 작성

**사용자 답변 (원문)**

```sql
SELECT 
FROM machines m
LEFT JOIN inspections i
    ON m.id = i.machine_id
GROUP BY COUNT(i.id)
```

**COUNT(**[**i.id**](http://i.id)**) 사용 이유 (원문)**

COUNT(\*)을 사용할 경우 검사 이력이 없을 경우 생략되기 때문에 inspections 테이블에 있는 id인 [i.id](http://i.id)를 사용해야 검사이력이 없는 데이터도 출력이 돼

**채점: 3/10점 — 복습 후 재도전 필요**

- LEFT JOIN: 3/3점. 검사 이력이 없는 장비까지 유지하는 JOIN 종류 선택은 맞음.
- SELECT: 0/2점. 조회할 열 `m.name`, `COUNT(i.id) AS inspection_count`가 누락됨.
- GROUP BY: 0/2점. `GROUP BY COUNT(i.id)`는 잘못됨. 그룹 기준 열인 `m.id, m.name` 등을 사용해야 함.
- COUNT 개념: 0/3점. 검사 이력이 없는 장비를 결과에 포함하는 것은 LEFT JOIN의 역할. COUNT(\*)는 LEFT JOIN으로 생성된 NULL 확장 행도 1건으로 세며 COUNT([i.id](http://i.id))는 [i.id](http://i.id)가 NULL인 행을 제외해 0건으로 셈.

**올바른 SQL**

```sql
SELECT m.name, COUNT(i.id) AS inspection_count
FROM machines m
LEFT JOIN inspections i ON m.id = i.machine_id
GROUP BY m.id, m.name;
```

**실제 결과:** Camera-A=3, Camera-B=2, Camera-C=0.

**복습 상태:** 미통과. SELECT / GROUP BY / COUNT 구분과 NULL 집계를 재확인하는 문제 6-A를 풀고 통과한 경우에만 다음 단계 진행.

## 문제 6-A — JOIN + GROUP BY 오답 복습 및 재도전

**사용자 SQL (원문)**

```sql
SELECT
    m.name, COUNT(i.id) AS inspection_count
FROM machines m
LEFT JOIN inspections i
    ON m.id = i.machine_id
GROUP BY m.id, m.name
```

**사용자 설명 (원문)**

COUNT(\*)는 NULL이 들어가있는 행도 포함해서 개수를 세지만, COUNT([i.id](http://i.id))에서는 NULL이 들어가있는 행을 빼고 개수를 세기 때문이야

**채점: 10/10점 — 복습 통과**

- SELECT 2/2: [m.name](http://m.name), COUNT([i.id](http://i.id)) AS inspection\_count 올바름.
- LEFT JOIN 2/2: 검사 이력이 없는 Camera-C까지 포함.
- GROUP BY 2/2: [m.id](http://m.id), [m.name](http://m.name) 기준으로 장비별 집계.
- COUNT 사용 2/2: [i.id](http://i.id)가 NULL인 행을 제외해 Camera-C 검사 건수 0.
- 개념 설명 2/2: COUNT(\*)는 NULL이 있는 행도 세지만 COUNT([i.id](http://i.id))는 [i.id](http://i.id)가 NULL인 행을 세지 않는다는 설명 정확함.
- 기대 결과: Camera-A 2, Camera-B 1, Camera-C 0.
- 최초 문제 6의 3/10점에서 재도전 10/10점으로 개선. 이해 확인 후 다음 문제로 진행.

**다음 학습:** 문제 7 — JOIN, WHERE, GROUP BY, HAVING을 결합한 실전 SQL.

## 문제 7 — JOIN + WHERE + GROUP BY + HAVING 실전 응용

**사용자 SQL (원문)**

```sql
SELECT
    m.name,
    COUNT(*) AS ng_count
FROM machines m
INNER JOIN inspections i
    ON m.id = i.machine_id
WHERE result = 'NG'
GROUP BY m.id, m.name
HAVING count(*) >= 2
```

**사용자 설명 (원문)**

NG인 데이터만 뽑고 2개 이상인 데이터를 찾아야하기 때문이야

**채점: 10/10점 — 완전 정답**

- INNER JOIN 2/2: 장비와 검사 이력을 ON 조건으로 연결함.
- WHERE 2/2: NG 검사 행만 필터링함.
- GROUP BY 2/2: 장비 ID 및 이름 기준으로 묶음.
- HAVING 2/2: 그룹별 NG 건수가 2건 이상인 장비만 선택함.
- 개념 설명 2/2: NG 행 필터링과 그룹별 건수 필터링을 구분함.
- 실제 결과: Camera-A, ng\_count=2 한 행.
- 개선 팁: WHERE i.result = 'NG'처럼 테이블 별칭을 명시하면 여러 테이블 JOIN 시 모호함을 줄일 수 있음.

**다음 단계:** Day04 최종 학습 점검 진행. 최종 점검 통과 후에만 Day04 완료 처리.

## Day04 최종 학습 점검 — 완료 (2026-11-03)

**최종 채점: 10/10점 — 5문제 모두 정답, Day04 완료**

### 사용자 답안 (원문)

**1번**

INNER JOIN은 JOIN 테이블 기준으로 데이터를 정리하기 때문에 FROM기준 테이블의 정보가 일부 사라질 수 있지만 LEFT는 FROM기준 테이블의 정보를 모두 가지고 있기 때문에 자료가 없더라도 데이터를 표시해준다.

**2번**

COUNT(\*)는 NULL 값도 개수에 포함하고, COUNT([i.id](http://i.id))는 NULL 값은 개수에 포함하지 않는다.

**3번**

WHERE은 그룹으로 묶기 전 필터링을 하고 HAVING은 그룹으로 묶고 난 후 필터링을 진행해

**4번**

인덱스를 사용하면 특정 데이터만 골라내기가 쉬워, 단점은 쓰기 비용이 늘어나고 저장 비용 문제가 발생해

**5번** (SQL 재표시 요청 후 제출한 답변)

1. 2행
2. Camera-A, Camera-B
3. 2, 1
4. 출력 안돼, Having에서 걸러져셔

### 문제별 평가 및 피드백

- 1번 (2/2): INNER JOIN은 양쪽에서 ON 조건이 일치하는 행만 반환하고 LEFT JOIN은 왼쪽 행을 유지한다는 핵심을 이해함. 보충: INNER JOIN이 'JOIN 테이블 기준'이라는 표현보다는 '양쪽 테이블의 일치하는 행 기준'이라고 표현하면 정확함.
- 2번 (2/2): COUNT(\*)는 NULL 포함 여부와 관계없이 행을 세고 COUNT([i.id](http://i.id))는 [i.id](http://i.id)가 NULL인 행을 제외한다는 설명 정확함.
- 3번 (2/2): WHERE는 그룹화 전 행 필터링, HAVING은 그룹화 후 그룹 필터링이라는 설명 정확함.
- 4번 (2/2): 인덱스의 선택적 조회 이점과 INSERT/UPDATE/DELETE 유지 비용 및 저장 공간 부담을 설명함.
- 5번 (2/2): 아래 SQL의 결과를 2행, Camera-A=2 및 Camera-B=1로 정확하게 예측함. Camera-C는 LEFT JOIN 후에도 남지만 HAVING COUNT([i.id](http://i.id)) &gt;= 1에서 제외됨.

```sql
SELECT m.name, COUNT(i.id) AS cnt
FROM machines m
LEFT JOIN inspections i ON m.id = i.machine_id
GROUP BY m.id, m.name
HAVING COUNT(i.id) >= 1;
```

### 완료 판정

- [x] INNER JOIN / LEFT JOIN 차이 설명
- [x] GROUP BY / HAVING 쿼리 작성
- [x] 인덱스 장단점 설명
- [x] 실전 SQL 문제와 오답 기록
- [x] 최종 학습 점검 10/10점

**Day04 학습 완료.** 문제 1, 3, 5, 6에서 오답 후 재도전하여 이해를 확인했으며 문제 7과 최종 점검 모두 만점. 다음 단계: Day05 — HTTP / REST API / Git.
