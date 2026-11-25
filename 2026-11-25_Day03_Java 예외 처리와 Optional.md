# Day03 — Java 예외 처리와 Optional (11월 4일 · 선행 학습)

- 원문: [Notion 학습 기록](https://app.notion.com/p/40d0776638c181fdbc7fd1e310e44a15)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

> 2026년 11월 4일 학습 예정 · Day02 완료 후 진행. 이 페이지에 직접 작성한 답변·코드·피드백을 순서대로 누적한다.

## 오늘의 학습 목표

- Java 예외 처리의 목적과 try-catch-finally 실행 흐름 이해
- Checked / Unchecked Exception 차이 구분
- throw / throws 사용법 설명
- Optional.ofNullable, orElse, orElseThrow 사용
- 백엔드 상황의 실습 문제 직접 해결

## 1. 예외(Exception)란?

예외는 프로그램 실행 중 발생하는 비정상적인 상황을 나타내는 객체다. Java에서는 예외를 적절하게 처리하거나 호출자에게 전파할 수 있다.

### try-catch-finally

```java
try {
    int result = 10 / 0;
    System.out.println(result);
} catch (ArithmeticException e) {
    System.out.println("0으로 나눌 수 없습니다.");
} finally {
    System.out.println("정리 작업");
}
```

- try: 예외가 발생할 수 있는 코드
- catch: 일치하는 예외를 처리
- finally: 정상 처리 또는 예외 처리 후 실행되는 정리 코드 (JVM 강제 종료 등의 예외적 상황에서는 실행 보장되지 않음)

### Checked / Unchecked

- Checked Exception: IOException, SQLException 등. 컴파일러가 catch 또는 throws 처리를 요구한다.
- Unchecked Exception: RuntimeException 하위 타입. NullPointerException, IllegalArgumentException 등. 컴파일러가 처리를 강제하지 않는다.

### throw / throws

```java
void validateAge(int age) {
    if (age < 0) throw new IllegalArgumentException("나이는 음수일 수 없습니다.");
}
```

- throw: 실제 예외 객체를 발생시킴
- throws: 메서드 선언부에서 호출자에게 전파 가능한 예외를 명시

## 2. Optional

값이 없을 가능성을 명시하는 컨테이너. 주로 반환값에 사용하며, 모든 null을 무조건 Optional로 바꾸는 것은 권장되지 않는다.

```java
String name = null;
String fallback = Optional.ofNullable(name).orElse("익명"); // 익명
```

- ofNullable(value): null이면 빈 Optional 생성
- orElse(defaultValue): 값이 없으면 기본값 반환
- orElseGet(supplier): 값이 없을 때만 공급 함수 실행
- orElseThrow(): 값이 없으면 예외 발생

```java
String username = Optional.ofNullable(name)
    .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));
```

## 문제 풀이 및 피드백 기록

문제 1부터 사용자 원문 답변, 채점, 개선 코드를 누적한다.

## 실전 과제

검사 이력 조회 결과가 없을 때 Optional을 이용해 적절한 예외를 발생시키는 메서드 작성.

## 완료 기준

- [x] try-catch-finally 흐름 설명
- [x] Checked / Unchecked 구분
- [x] throw / throws 차이 설명
- [x] Optional 주요 메서드 사용
- [x] 직접 작성한 코드와 문제 풀이 기록
- [x] 오답·복습 포인트 정리

## 문제 1 — try-catch-finally 실행 순서

**사용자 답변 (원문)**

1. A B D E F
2. 출력 안돼, int result = 10 / 0;에서 ArithmeticException 에러 발생해서 catch문으로 이동한 뒤 finally문을 걸쳐 빠져나오기 때문이야
3. try-catch문을 돌고 나서 끝에 무조건 실행되는 부분이야

**평가: 10/10점 — 정답**

- 출력 순서 `A B D E F` 정확함.
- `10 / 0`에서 `ArithmeticException`이 발생하여 그 이후의 `System.out.println("C")`는 실행되지 않음.
- 일치하는 catch가 예외를 처리하고 finally 실행 후 마지막 F까지 정상 진행함.
- 보완: finally는 일반적으로 예외 발생 여부와 관계없이 실행되지만 JVM 종료(`System.exit()`) 등에서는 실행되지 않을 수 있으므로 '무조건'이라는 표현은 주의.
- 실무 연결: 자원 정리에는 finally 외에도 try-with-resources가 많이 사용됨.

**다음 학습:** 문제 2 — throw와 throws 차이.

## 문제 2 — throw / throws 및 Unchecked Exception

**사용자 답변 (원문)**

1. 나이는 음수일 수 없습니다 B
2. checkAge()메서드에서 IllegalArgumentException 예외를 던져줘서 catch문으로 넘어갔기 때문이야
3. throw는 메서드에서 반환(?)하는것 처럼 던져주는거고 throws는 메소드에 직접 이런 예외가 발생할 수 있다는 것을 선언해주는것 같아 이 부분은 잘 모르겠어
4. 기본적으로 포함된 예외이기 때문에?

**평가: 8/10점**

- 출력 결과: `나이는 음수일 수 없습니다.` 이후 `B` 출력. 정답.
- `checkAge(-5)`에서 예외 발생으로 호출자의 catch로 이동하여 A가 실행되지 않는다는 설명 정확함.
- `throw`는 정상적인 반환(return)이 아니라 예외를 실제 발생시키는 명령. `throws`는 메서드 선언부에 전파 가능한 예외를 명시하는 구문.
- `IllegalArgumentException`은 `RuntimeException` 하위 타입인 Unchecked Exception이므로 컴파일러가 catch/throws를 강제하지 않음. 기본 내장 예외라서 생략 가능한 것은 아님.
- Unchecked Exception도 필요하면 throws 선언을 할 수 있으나 필수는 아님.

**복습 코드**

```java
void validate(int age) {
    if (age < 0) throw new IllegalArgumentException("잘못된 나이");
}
```

**다음 학습:** 문제 3 — Checked Exception과 Unchecked Exception 구분 및 컴파일 여부.

## 문제 3 — Checked / Unchecked Exception 컴파일 여부

**사용자 답변 (원문)**

1. B
2. IOException은 checkedException인데 throws로 명시를 해주지 않았어
3. public static void testB() throws IOException로 수정해줘야해

**평가: 10/10점 — 정답**

- A의 `IllegalArgumentException`은 Unchecked Exception이므로 catch/throws 선언 없이 컴파일 가능.
- B의 `IOException`은 Checked Exception이므로 처리하지 않고 던지면 컴파일 오류 발생.
- `public static void testB() throws IOException`로 수정하는 방법 정확함.
- 보충: Checked Exception은 반드시 throws만 사용해야 하는 것은 아니며, 메서드 내부의 try-catch로 처리해도 됨.

**예시 — throws 방식**

```java
public static void testB() throws IOException {
    throw new IOException("파일 오류");
}
```

**예시 — try-catch 방식**

```java
public static void testB() {
    try {
        throw new IOException("파일 오류");
    } catch (IOException e) {
        System.out.println(e.getMessage());
    }
}
```

**다음 학습:** 문제 4 — Optional.ofNullable, orElse, orElseThrow.

## 문제 4 — Optional.ofNullable / orElse

**사용자 답변 (원문)**

1. resultA : Guest, result B : Kim
2. name이 null일때 orElse()로 전달받은 데이터를 저장해
3. ofNullable()로 전달받은 데이터가 null일때 "Guest"를 반환해

**평가: 9/10점 — 거의 정답**

- resultA = Guest, resultB = Kim: 정확함.
- ofNullable(name)은 name이 null일 때 빈 Optional(`Optional.empty()`)을 생성함. 기본값을 저장하거나 반환하는 역할은 아님.
- orElse("Guest")는 Optional에 값이 없을 때 "Guest"를 반환함. 이 부분 정확함.

**복습 코드**

```java
Optional<String> optional = Optional.ofNullable(null); // Optional.empty
String result = optional.orElse("Guest"); // Guest
```

**다음 학습:** 문제 5 — Optional.orElseThrow()를 이용한 검사 이력 조회 예외 처리.

## 문제 5 — Optional.orElseThrow 설명 후 재도전

**사용자 답변 (원문)**

> 이거는 잘 모르겠어 설명해주면 다시 문제 풀어볼게

**진행 상태: 채점 보류 / 재도전 예정**

- 사용자가 아직 문제 답을 제출하지 않고 개념 설명을 요청했으므로 점수나 오답으로 처리하지 않음.
- `findInspection(1)`은 "OK", `findInspection(2)`는 null 반환.
- `Optional.ofNullable(null)`은 빈 Optional 생성.
- `orElseThrow(() -> new IllegalArgumentException(...))`는 값이 없을 때 예외를 발생시킴. 값이 있으면 해당 값을 반환함.
- 예외 발생 시 try의 이후 출력문을 건너뛰고 catch에서 예외 메시지를 출력한 뒤 try-catch 이후 코드로 진행함.
- 다음 단계: 동일 문제의 출력 결과를 사용자가 직접 다시 예측하도록 요청하고, 답변을 받은 후 채점.

## 문제 5 — Optional.orElseThrow 재도전 결과

**사용자 답변 (원문)**

1. 검사 이력을 찾을 수 없습니다. / 조회 종료
2. orElseThrow()는 예외를 던져주는거고, orElse("NG")는 "NG"를 반환해 주는거야
3. 결과: OK / 조회 종료

**평가: 10/10점 — 정답**

- `findInspection(2)`는 null이므로 Optional이 비어 있고, orElseThrow에서 IllegalArgumentException 발생. catch가 "검사 이력을 찾을 수 없습니다."를 출력하고 이어서 "조회 종료" 출력.
- `orElseThrow()`는 Optional이 비어 있을 때 예외를 발생시키고, `orElse("NG")`는 비어 있을 때 기본값 "NG"를 반환함.
- `findInspection(1)`은 "OK"를 반환하므로 "결과: OK"와 "조회 종료" 출력. catch는 실행되지 않음.
- 설명 요청 후 재도전하여 세 문항 모두 정답. 최초 시도는 채점 보류 상태였으며 최종 점수는 10/10점.

**다음 학습:** 문제 6 — Optional.orElse와 orElseGet의 평가 시점 및 실무 활용.

## 문제 6 — Optional.orElse와 orElseGet 평가 시점

**사용자 답변 (원문)**

1. A: Guest / B: Kim
2. orElse()에서는 내부에 메서드가 바로 실행되기 때문에 Guest가 반환돼서
3. orElseGet()이 좋을 것 같아, orElse()를 사용하면 내부 메서드가 실행시간이 길어서 데이터 베이스 조회 속도가 느릴 것 같아

**평가: 6/10점 — 복습 필요**

- 실제 출력 순서: `기본값 생성` → `A: Kim` → `B: Kim`.
- `orElse(getDefaultName())`는 인자 표현식인 getDefaultName()을 먼저 실행하므로 '기본값 생성'이 출력되지만, Optional에 이미 Kim이 있으므로 반환값은 Kim. 생성된 Guest는 선택되지 않음.
- `orElseGet(() -> getDefaultName())`은 Optional에 값이 존재하면 공급 함수를 호출하지 않으므로 추가 출력 없이 Kim 반환.
- 시간이 오래 걸리는 기본값 계산에는 `orElseGet()`이 불필요한 작업을 피하므로 적절하다는 판단은 정답.

**핵심 복습:** 기본값을 '계산한다'와 기본값을 '선택한다'는 서로 다른 동작이다.

**다음 학습:** 문제 7 — orElse와 orElseGet의 반환값과 부수효과를 재확인하는 짧은 복습 문제.

## 문제 7 — orElse / orElseGet 복습

**사용자 답변 (원문)**

1. Guest 생성! / A: Guest / Guest 생성! / B: Guest
2. 2번
3. 이번에는 name이 Optional.empty()이기 때문에 값이 없어서 createGuest를 실행하는거야

**평가: 10/10점 — 정답**

- 실제 출력 순서: `Guest 생성!` → `A: Guest` → `Guest 생성!` → `B: Guest`.
- `createGuest()` 호출 횟수는 총 2회로 정확함.
- `orElse(createGuest())`는 인자를 먼저 평가하므로 항상 호출되고, `orElseGet(() -> createGuest())`은 Optional이 비어 있으므로 공급 함수를 호출함.
- 문제 6에서 혼동했던 '기본값 계산'과 '기본값 선택'의 차이를 이번 문제에서 정확하게 이해함.

**다음 학습:** 문제 8 — 검사 이력 조회 메서드 직접 구현 (Optional + orElseThrow).

## 문제 8 — 검사 이력 조회 메서드 구현 (Stream + Optional)

**사용자 작성 코드 (원문)**

```java
import java.util.*;
import java.util.stream.Collectors;

class Inspection {
	int id;
	String result;

	Inspection(int id, String result) {
		this.id = id;
		this.result = result;
	}
}

public class Main {
	public static void main(String[] args) {
		List<Inspection> inspections = Arrays.asList(new Inspection(1, "OK"), new Inspection(2, "NG"),
				new Inspection(3, "OK"));
		int id = 1;
		findInspection(inspections, id);
	}
	static Inspection findInspection(List<Inspection> inspections, int id) {
	    return inspections.stream()
	    		.filter(i -> i.id == id)
	    		.findFirst().orElseThrow(() -> {
	    	new IllegalArgumentException("검사 이력을 찾을 수 없습니다.");
	    });
	}
}
```

**평가: 8/10점 — 핵심 로직 정답, 컴파일 오류 1개**

- `filter(i -> i.id == id)`로 ID 조건 필터링: 정답.
- `findFirst()`로 Optional\&lt;Inspection&gt; 반환: 정답.
- `orElseThrow()` 사용 방향: 정답.
- 오류: `() -> { new IllegalArgumentException(...); }`는 예외 객체를 반환하지 않음. `orElseThrow`의 Supplier는 예외 객체를 반환해야 하므로 컴파일되지 않음.
- 수정 1: `() -> new IllegalArgumentException("검사 이력을 찾을 수 없습니다.")`.
- 수정 2: `() -> { return new IllegalArgumentException("검사 이력을 찾을 수 없습니다."); }`.
- `main()`에서 반환값을 출력하지 않아 정상 조회 시 콘솔 출력은 없음. `Collectors` import 불필요.

**권장 정답**

```java
static Inspection findInspection(List<Inspection> inspections, int id) {
    return inspections.stream()
        .filter(i -> i.id == id)
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("검사 이력을 찾을 수 없습니다."));
}
```

**다음 학습:** 문제 9 — 람다식의 return과 throw 구분, 조회 성공/실패 흐름 복습.

## 문제 9 — 람다식 return과 throw 구분

**사용자 답변 (원문)**

1. A, B
2. 잘 모르겠어
3. B가 제일 좋을 것 같아

**평가: 6/10점 — 핵심 개념 복습 필요**

- 1번: A, B뿐 아니라 C도 컴파일 가능. 블록 람다에서 throw로 모든 경로가 종료되는 경우 Supplier의 반환 타입과 양립할 수 있음.
- 2번: `return new IllegalArgumentException("오류")`는 예외 객체를 반환하여 orElseThrow가 발생시키도록 함. `throw new IllegalArgumentException("오류")`는 람다 내부에서 즉시 예외를 발생시킴.
- 3번: B가 가장 간결하고 의도가 명확하다는 판단 정답.
- A와 B는 결과적으로 같은 동작. C도 예외를 발생시키지만 방식이 다름.

**다음 학습:** Day03 마지막 복습 — try/catch, checked/unchecked, Optional의 핵심 개념 종합 확인.

## Day03 최종 복습 — 완료

**사용자 답변 (원문)**

1번 IOException / 2번 일반적으로 예외 발생 여부와 관계없이 실행한다 / 3번 Guest / 4번 orElseGet(() -&gt; expensive()) / 5번 컴파일 가능하며 Optional이 비어 있으면 예외가 발생한다.

**평가: 10/10점 — 5문제 모두 정답, Day03 완료**

- 1번: IOException은 Checked Exception — 정답.
- 2번: finally는 일반적으로 예외 발생 여부와 무관하게 실행 — 정답.
- 3번: Optional.ofNullable(null).orElse("Guest")는 Guest 반환 — 정답.
- 4번: 이미 값이 있을 때 불필요한 기본값 계산을 피하려면 orElseGet 사용 — 정답.
- 5번: throw만 수행하는 블록 람다도 컴파일 가능하며 Optional이 비어 있으면 예외 발생 — 정답.

**종합 피드백:** 문제 8에서 람다 블록의 return 누락으로 컴파일 오류가 있었고 문제 9에서 throw의 동작을 혼동했으나, 최종 복습에서는 핵심 개념을 정확히 구분함. 다음 학습은 Day04 SQL JOIN / GROUP BY / 인덱스.
