# Day02 — Java Stream API (11월 3일 · 선행 학습)

- 원문: [Notion 학습 기록](https://app.notion.com/p/40c0776638c1816fb1a2c871b2ee5733)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

> 11월 2일 선행 학습 시작. 공식 일정은 11월 3일. 이 페이지에 실제 학습 답변·피드백·코드를 순서대로 기록한다.

## 오늘의 목표

- Stream의 목적과 컬렉션과의 관계 이해
- filter, map, collect, groupingBy 사용
- 데이터 필터링 및 집계 실습

## 핵심 개념

### Stream이란?

컬렉션 등의 데이터를 선언형 파이프라인으로 처리하는 API다. Stream은 데이터를 보관하는 컬렉션 자체가 아니며, 중간 연산은 지연 평가되고 최종 연산 시 실행된다.

### 주요 연산

- `filter(predicate)`: 조건을 만족하는 요소만 남긴다.
- `map(function)`: 각 요소를 다른 값으로 변환한다.
- `collect(...)`: 결과를 List, Map 등으로 수집한다.
- `Collectors.groupingBy(...)`: 기준에 따라 요소를 그룹화한다.

## 문제 풀이 기록

문제 1부터 사용자 답변과 피드백을 순서대로 추가한다.

## 실전 과제

검사 데이터 또는 로그인 이력을 Stream으로 필터링하고 그룹별 개수를 집계한다.

## 완료 기준

- [ ] 핵심 개념 설명 가능
- [ ] 문제 풀이와 피드백
- [ ] 직접 작성한 Stream 실습 코드
- [ ] 오답·복습 포인트 정리

## 문제 1 — Stream filter/map/collect

**문제 코드**

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
List<Integer> result = numbers.stream()
    .filter(n -> n % 2 == 0)
    .map(n -> n * 10)
    .collect(Collectors.toList());
System.out.println(result);
```

**사용자 답변 (원문)**

1. n을 2로 나눈 나머지가 0인 데이터들만 분류
2. 분류한 데이터들만 \* 10을 해줌
3. 처리 결과를 반환해주기 위해 List로 형태를 바꿔주어야 하기 때문

**피드백: 2.5/3점**

- filter(): 짝수만 남김 — 정답.
- map(): 남은 값에 10을 곱함 — 정답.
- collect(toList()): Stream 결과를 List로 수집하는 최종 연산 — 부분 정답. 결과 반환을 위해 반드시 List로 변환해야 하는 것은 아님.
- 출력값은 답변에서 누락됨. 정답: `[20, 40, 60]`.
- filter와 map은 중간 연산, collect는 최종 연산이다.

## 문제 2 — Stream 지연 평가와 실행 순서

**사용자 답변 (원문)**

> 1 2 3 A 2 3 B

> 인것 같은데 잘 모르겠어

**정확한 출력**

```txt
A
filter: 1
filter: 2
result: 2
filter: 3
result: 3
B
```

**피드백: 부분 정답**

- 1은 필터에서 탈락하고 2와 3이 통과한다는 점은 이해함.
- `filter()`는 중간 연산이므로 선언 시점에 실행되지 않음. `forEach()` 최종 연산 호출 시 평가됨.
- 이 순차 스트림에서는 요소별로 `filter → forEach`가 이어져 실행되므로 `filter: 2` 뒤에 `result: 2`가 출력됨.
- **복습 포인트:** 지연 평가(Lazy Evaluation), 중간 연산과 최종 연산의 차이, 요소별 파이프라인 처리.

## 문제 3 — map과 filter 순서

**사용자 답변 (원문)**

1. \[6, 8, 10\]
2. 순서를 바꾸면 아무데이터도 들어가있지 않은 빈 리스트가 나올 것 같아, map이 먼저일때는 2를 먼저 곱해준 뒤에 5보다 큰 숫자만 남기는데 반대 상황에서는 5보다 큰 수만 2를 곱하기 때문이야

**평가: 2/2점 — 정답**

- `map(n -> n * 2)` 먼저 적용 시 `[2, 4, 6, 8, 10]`, 이후 `filter(n -> n > 5)`로 `[6, 8, 10]`.
- 순서를 바꾸면 원본 `[1, 2, 3, 4, 5]`에 `filter(n -> n > 5)`가 먼저 적용되어 빈 Stream이 되므로 최종 결과 `[]`.
- 핵심: Stream 연산 순서가 결과에 영향을 줄 수 있으며, 성능을 위해 filter를 앞에 둘 때도 의미가 보존되는지 검토해야 한다.

## 문제 4 — distinct와 메서드 참조

**사용자 답변 (원문)**

1. \[KIM, LEE\]
2. equals랑 똑같을 것 같아
3. 모든 영어글자를 대문자로 만드는거야

**평가: 2.5/3점**

- 출력 `[KIM, LEE]` 정답. `distinct()` → `[Kim, Lee, Park]`, 길이 3 필터 → `[Kim, Lee]`, 대문자 변환 → `[KIM, LEE]`.
- `distinct()`는 `equals()`에 따른 동등성으로 중복 제거. `hashCode()` 계약도 중요함.
- `String::toUpperCase`가 대문자 변환이라는 설명은 정답. 다만 람다식 표현 요청이 누락됨.
- 대응 람다식: `.map(name -> name.toUpperCase())`.
- **복습 포인트:** 메서드 참조(Method Reference)와 람다식 변환.

## 문제 5 — Collectors.groupingBy / counting

**사용자 답변 (원문)**

1. \[\{Kim:3\}, \{Lee:2\}, \{Park:1\}\]
2. 이거는 잘 모르겠어 name값으로 묶는다는건가
3. 데이터가 반복되는 횟수 반환 해주는 것 같아

**평가: 2.5/3점**

- 이름별 개수 Kim=3, Lee=2, Park=1은 정확함.
- 결과 자료구조는 List 안의 Map 여러 개가 아니라 `Map<String, Long>` 한 개임. 예: `{Kim=3, Lee=2, Park=1}`. 출력 순서는 보장되지 않음.
- `groupingBy(name -> name)`은 각 요소의 이름 자체를 그룹 키로 사용함 — 사용자 추측이 정확함.
- `Collectors.counting()`은 각 그룹의 요소 개수를 `Long`으로 집계함.
- **실무 연결:** 장비별 검사 건수, OK/NG 결과별 건수 집계에 활용 가능.
- **복습 포인트:** `Map`의 키-값 쌍 구조와 `groupingBy(classifier, downstream)`의 두 인자 역할.

## 문제 6 — 검사 결과 OK/NG 집계

**사용자 답변 (원문)**

> \{NG:2\}

> 필터를 제거하면 \{OK:4, NG:2\}

> 필터로 NG만 꺼냈었는데 필터를 빼면 OK, NG 모든 데이터들이 나올꺼고

> collect로 result가 같은 데이터들을 그룹으로 묶고 카운팅으로 갯수를 세니까 저렇게 나올 것 같아

**평가: 2/2점 — 정답**

- `filter(result -> result.equals("NG"))` 적용 시 NG만 남아 `{NG=2}`.
- 필터 제거 시 OK 4건, NG 2건으로 `{OK=4, NG=2}` (Map 출력 순서 미보장).
- `filter`, `groupingBy`, `counting`의 역할과 실행 흐름을 정확히 설명함.
- Java `Map.toString()`의 표기는 콜론 `:` 대신 등호 `=`를 사용함.

**실무 연결:** 검사 결과별 OK/NG 건수 집계는 검사 이력 관리 프로젝트의 통계 API에 활용할 수 있음.

## 문제 7 — OK 검사 건수 직접 구현

**요구사항:** `filter()`와 `count()`만 사용해 OK 검사 개수를 `long okCount`에 저장하고 `OK Count: 4` 출력하기.

**사용자 작성 코드 (원문)**

```java
import java.util.*;
import java.util.Map.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
	public static void main(String[] args) {
		List<String> results = Arrays.asList("OK", "NG", "OK", "OK", "NG", "OK", "NG");
		Map<String, Long> map = results.stream()
				.filter(result -> result.equals("OK"))
				.collect(Collectors.groupingBy(
						result -> result,
						Collectors.counting()
				));
		for(Map.Entry<String, Long> entry : map.entrySet())
			System.out.println(entry.getKey() + " Count: " + entry.getValue());
	}
}
```

**실행 결과:** `OK Count: 4` — 정확함.

**평가: 7/10점**

- 필터링, 그룹화 및 카운팅 구현은 정상 작동함.
- 다만 문제에서 `groupingBy()` 없이 `filter()`와 `count()`를 사용하고 `long okCount` 변수에 저장하도록 요구했으므로 구현 조건을 충족하지 못함.
- `Stream.count()`는 요소 개수를 `long`으로 반환하는 최종 연산. `Collectors.counting()`은 `collect()`와 함께 쓰는 Collector임.

**권장 정답**

```java
long okCount = results.stream()
    .filter(result -> result.equals("OK"))
    .count();
System.out.println("OK Count: " + okCount);
```

**복습 포인트:** `count()`와 `Collectors.counting()`의 차이, 요구사항에 맞는 간결한 구현, 불필요한 import 정리.

## 문제 8 — count()와 Collectors.counting() 비교

**사용자 답변 (원문)**

1. 4, 2가 저장돼
2. count는 해당 데이터가 저장되어있는 개수, Collectors.counting은 저장된 데이터 종류의 개수를 나타내
3. A를 사용하는게 좋아 OK 개수만 확인하기 때문이야, B를 사용할 경우 NG의 개수도 같이 확인을 한 뒤 Key가 A인 데이터를 찾고 value값을 확인해야해

**평가: 7/10점**

- 방법 A의 결과는 `countA = 4`로 정확함.
- 방법 B의 결과는 숫자 두 개가 아니라 `Map<String, Long>` 형태인 `{OK=4, NG=2}`임. 순서는 보장되지 않음.
- `Stream.count()`는 Stream 요소의 수를 반환하는 최종 연산.
- `Collectors.counting()`은 요소 개수를 세는 Collector이며, `groupingBy()`와 결합할 때 그룹별 개수가 계산됨. counting 자체가 데이터 종류의 수를 세는 것은 아님.
- 단순 OK 건수에는 A가 간단하다는 선택과 근거가 적절함. 다만 B에서 찾는 키는 A가 아니라 `"OK"`임.

**복습 예제**

```java
long total = results.stream().collect(Collectors.counting()); // 6
long ok = results.stream().filter("OK"::equals).count(); // 4
```

**다음 학습:** 문제 9 — 검사 결과 객체를 Stream으로 필터링하고 집계하기.

## 문제 9 — Inspection 객체 Stream 필터링 및 집계

**요구사항:** 장비가 A이고 결과가 NG인 검사 건수를 `long ngCount`로 계산하기.

**사용자 작성 코드 (원문)**

```java
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Inspection {
	String machine;
	String result;

	Inspection(String machine, String result) {
		this.machine = machine;
		this.result = result;
	}
}

public class Main {
	public static void main(String[] args) {
		List<Inspection> inspections = Arrays.asList(new Inspection("A", "OK"), new Inspection("B", "NG"),
				new Inspection("A", "NG"), new Inspection("A", "OK"), new Inspection("B", "OK"));
		long ngCount = inspections.stream().filter(i -> {
			if(i.machine.equals("A")) {
				if(i.result.equals("NG"))
					return true;
			}
			return false;
		}).count();
		System.out.println(ngCount);
	}
}
```

**실행 예상 결과:** `1` (A 장비의 NG 1건).

**평가: 10/10점 — 정답**

- 객체 리스트에서 machine=A와 result=NG 조건을 정확히 적용함.
- `filter()`의 Predicate가 조건을 만족할 때 true를 반환하고, `count()`로 결과를 long으로 계산함.
- 조건이 올바르고 코드가 정상 컴파일 가능한 형태임.
- 개선: 중첩 if 대신 `&&`를 사용하면 읽기 쉬움. 사용하지 않는 Collector/Collectors import는 삭제 권장.

**권장 간결 코드**

```java
long ngCount = inspections.stream()
    .filter(i -> i.machine.equals("A") && i.result.equals("NG"))
    .count();
System.out.println(ngCount); // 1
```

**다음 학습:** 문제 10 — 장비별 NG 건수를 groupingBy와 counting으로 집계.

## 문제 10 — 장비별 NG 건수 groupingBy 집계

**요구사항:** NG 검사만 남기고 장비별 건수를 `Map<String, Long>`으로 집계하기.

**사용자 작성 코드 (원문)**

```java
import java.util.*;
import java.util.stream.Collectors;

class Inspection {
	String machine;
	String result;

	Inspection(String machine, String result) {
		this.machine = machine;
		this.result = result;
	}
}

public class Main {
	public static void main(String[] args) {
		List<Inspection> inspections = Arrays.asList(new Inspection("A", "OK"), new Inspection("B", "NG"),
				new Inspection("A", "NG"), new Inspection("A", "OK"), new Inspection("B", "OK"));
		Map<String, Long> map = inspections.stream()
				.filter(i -> i.result.equals("NG"))
				.collect(Collectors.groupingBy(
					i -> i,
					Collectors.counting()
				));
		
		System.out.println(map);
	}
}
```

**평가: 7/10점 — 부분 정답**

- `filter(i -> i.result.equals("NG"))`는 정확함.
- `Collectors.counting()`도 그룹별 건수 집계에 적합함.
- 오류: `groupingBy(i -> i, ...)`는 Inspection 객체 자체를 키로 하는 `Map<Inspection, Long>`을 생성함. 선언한 `Map<String, Long>`과 타입이 달라 컴파일되지 않음.
- 장비별 집계이므로 `groupingBy(i -> i.machine, ...)`을 사용해야 함.

**권장 정답**

```java
Map<String, Long> map = inspections.stream()
    .filter(i -> i.result.equals("NG"))
    .collect(Collectors.groupingBy(
        i -> i.machine,
        Collectors.counting()
    ));
System.out.println(map); // {A=1, B=1} (순서 미보장)
```

**복습 포인트:** `groupingBy(classifier, downstream)`에서 classifier가 Map의 키 타입을 결정한다. `i -> i`와 `i -> i.machine`의 차이.

**다음 단계:** groupingBy 분류 기준을 확인하는 짧은 복습 문제 후 Day02 완료 기준 점검.

## Day02 최종 복습 — groupingBy 분류 기준 확인

**문제:** `inspections.stream().collect(Collectors.groupingBy(i -> i.result, Collectors.counting()))`의 결과와 이유 설명.

**사용자 답변 (원문)**

> \{OK=3, NG=2\}

> 결과 값으로 분류를 했기 때문이야

**평가: 10/10점 — 정답**

- 검사 결과 필드 `i.result`를 그룹 키로 사용한다는 점을 정확하게 이해함.
- OK 3건, NG 2건을 정확하게 계산함. Map의 출력 순서는 보장되지 않음.
- 문제 10에서 혼동했던 `i -> i`와 `i -> i.result`의 차이를 해결함.

## Day02 학습 마무리

- [x] Stream의 목적과 중간/최종 연산 설명
- [x] filter, map, collect, groupingBy 실습
- [x] 문제 풀이 및 피드백 기록 (문제 1\~10, 최종 복습)
- [x] 직접 작성한 Stream 실습 코드 기록
- [x] 오답·복습 포인트 정리 (지연 평가, Map 구조, count/counting, groupingBy 키 타입)

**학습 결과:** Day02 완료. 다음은 Day03 — Java 예외 처리 및 Optional 학습.
