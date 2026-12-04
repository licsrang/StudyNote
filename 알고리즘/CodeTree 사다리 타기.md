# CodeTree 사다리 타기

- 출처 CodeTree
- 원문 상태 복습 · 채점 결과 미확인

## 풀이 메모

세로줄 `N`개에 놓인 가로줄 `M`개를 높이 순으로 처리한다. 각 가로줄에서 인접한 두 사람의 위치를 `mem`에서 바꾸고, `del`에 저장한 사람 쌍의 교환 여부를 뒤집는다. 같은 쌍의 두 번째 교환에서는 결과에서 2를 뺀다.

원문 예시에서 `N = 4`, `M = 6`일 때 도착 위치에 적힌 사람의 순서는 `3, 4, 1, 2`다. 아래 코드는 도착 순서 대신 위 교환 규칙으로 계산한 `result`를 출력한다. 온라인 채점 결과는 원문에서 미확인이다.

## 복잡도

시간 `O(N² + M log M)`, 공간 `O(N² + M)`.

## Java 풀이

```java
import java.util.*;

public class Main {
	static int[] mem;
	static int m1, m2;

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int result = m;
		mem = new int[n];
		List<int[]> list = new ArrayList<>();
		boolean[][] del = new boolean[n][n];
		for (int i = 0; i < n; i++) {
			mem[i] = i;
		}
		for (int i = 0; i < m; i++) {
			int a = sc.nextInt();
			int b = sc.nextInt();
			list.add(new int[] { a, b });
		}
		list.sort((o1, o2) -> o1[1] - o2[1]);
		for (int[] data : list) {
			swap(data[0]);
			if (del[m1][m2]) {
				del[m1][m2] = false;
				del[m2][m1] = false;
				result -= 2;
			} else {
				del[m1][m2] = true;
				del[m2][m1] = true;
			}
		}
		System.out.println(result);
	}

	static void swap(int n1) {
		m1 = mem[n1 - 1];
		m2 = mem[n1];
		mem[n1 - 1] = m2;
		mem[n1] = m1;
	}
}
```

[아카이브 원본 데이터](https://github.com/licsrang/MyStudyArchive/blob/main/public/data/db.json)
