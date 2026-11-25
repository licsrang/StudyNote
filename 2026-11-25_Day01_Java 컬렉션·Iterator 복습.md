# Day01 — Java 컬렉션·Iterator 복습 (11월 2일)

- 원문: [Notion 학습 기록](https://app.notion.com/p/40c0776638c1817eb4e0e76a6ad81494)
- 동기화일: 2026-11-25 (파일명 날짜는 동기화일이며 학습일은 원문 기록 기준)
- 최종 상태: 완료 (원문 마지막 완료 판정 기준)

> 원문의 초기 계획, 진행 중 표시, 오답, 재도전, 사용자 보고 및 실제 실행 결과를 시간 순서대로 보존했다. 과거의 대기·진행 표시는 당시 기록이며, 최종 상태는 마지막 평가를 따른다. 이번 작업에서 API를 다시 실행한 것은 아니다.

## 오늘의 목표

- 기존 Java 컬렉션 학습 내용을 실무 관점에서 정리한다.
- HashMap·HashSet·Iterator·ArrayList·LinkedList의 동작 원리를 설명한다.
- Map을 활용해 로그인 횟수 집계 코드를 직접 구현한다.

## 학습한 핵심 개념

### 1. HashMap / HashSet

- `put(key, value)`는 동일 키가 있으면 값을 덮어쓰며 이전 값을 반환한다.
- `getOrDefault(key, 0)`로 빈도 집계를 구현할 수 있다.
- `keySet()`, `values()`, `entrySet()`의 역할을 구분한다.
- 사용자 정의 객체를 키로 사용할 때 `equals()`와 `hashCode()`를 일관되게 재정의해야 한다.
- 해시 충돌은 같은 버킷에서 동등성 검사를 추가로 유발할 수 있어 성능에 불리하다.
- 해시 키·Set 원소의 해시 계산에 쓰이는 필드를 저장 후 변경하면 조회·중복 판정이 깨질 수 있다.
- HashSet은 내부적으로 HashMap을 활용하며 `add()`는 신규 삽입 여부를 boolean으로 반환한다.

### 2. Iterator / 컬렉션 수정

- `ArrayList.remove(int)`는 인덱스 삭제, `remove(Object)`는 값 기준 삭제다.
- for-each 중 리스트 구조를 직접 변경하면 `ConcurrentModificationException`이 발생할 수 있다.
- Iterator의 `hasNext()`, `next()`, `remove()`를 활용해 순회 중 안전하게 삭제한다.
- `next()` 호출 없이 `remove()`하거나 연속으로 `remove()`하면 `IllegalStateException`이 발생한다.

### 3. ArrayList / LinkedList

- 맨 앞 삽입은 ArrayList에서 원소 이동으로 O(n), LinkedList에서 링크 갱신으로 O(1)이다.
- 인덱스 기반 접근은 ArrayList O(1), LinkedList O(n)이다.
- 실제 성능은 메모리 지역성, 객체 할당 등도 영향을 준다.

## 직접 작성한 코드 — 로그인 횟수 집계

사용자 작성 원본 코드:

```java
import java.util.*;
import java.util.Map.*;

public class Main {
    public static void main(String[] args) {
        List<String> users = Arrays.asList("Kim", "Lee", "Kim", "Park", "Lee", "Kim", "Choi");
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        for (String str : users) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }
        for (Entry<String, Integer> entry : map.entrySet()) {
            if(entry.getValue() >= 2)
                System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
```

실행 결과:

```txt
Kim: 3
Lee: 2
```

- LinkedHashMap으로 첫 등장 순서를 유지하면서 집계했다.
- `entrySet()` 순회와 조건 필터링을 올바르게 구현했다.
- 해당 실습 평가: 100%.
- `import java.util.Map.*;`도 중첩 타입 `Entry` 임포트에 유효하지만 `Map.Entry` 또는 `import java.util.Map.Entry;`가 의도가 더 명확하다.

## 학습 과정에서 보완한 점

- HashMap에서 같은 해시값이 나오는 충돌과 객체의 동등성 판단을 구분했다.
- Iterator의 안전한 삭제는 순서대로 접근하기 때문이 아니라 Iterator가 수정 상태를 함께 관리하기 때문이다.
- Iterator.remove()의 호출 조건과 IllegalStateException을 복습했다.

## 완료 기준

- [x] Java 컬렉션·Iterator 복습
- [x] HashMap / HashSet 동작 원리 점검
- [x] ArrayList / LinkedList 시간 복잡도 비교
- [x] 로그인 빈도 집계 실습 완료
- [x] 30일 취업 집중 과정 목표 확정

## 기존 상세 문제 풀이 기록

- [11월 1일 — Java 제네릭·오토박싱 복습](https://app.notion.com/p/40b0776638c18168a771f33f92e2a42f)
- [11월 2일 — Java 컬렉션·Iterator 복습 및 진도 관리](https://app.notion.com/p/40c0776638c181d4a2fbf563255fe5f8)

> 이 페이지는 30일 과정의 Day01 요약이며, 원래의 90일 학습 기록과 사용자 답변·피드백은 기존 페이지에 그대로 보존한다.

## 다음 학습 — Day02 (11월 3일)

Java Stream API: `filter`, `map`, `collect`, `groupingBy` 학습 후 데이터 집계 코드 작성.
