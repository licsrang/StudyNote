# SWEA 7532 세영이의 SEM력 연도

- 출처 SWEA · D3
- 원문 상태 풀이 완료로 기록됨

## 풀이 메모

`S`에서 시작해 365년씩 건너뛰며 `E`, `M` 주기까지 맞는 해를 찾는다. 입력의 `24`와 `29`는 나머지 `0`에 대응하므로 입력 단계에서 각각 `% 24`, `% 29`를 적용한다. 365와 두 주기 24, 29는 각각 서로소이며 24와 29도 서로소이므로 최대 `24 × 29`개 후보를 확인한다.

## 복잡도

케이스당 후보는 최대 `24 × 29`개다. 문제의 고정 주기를 기준으로 시간과 추가 공간은 `O(1)`이다.

## Java 풀이

```java
import java.io.*;
import java.util.*;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		int T = Integer.parseInt(br.readLine().trim());
		for (int test_case = 1; test_case <= T; test_case++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			int result = Integer.parseInt(st.nextToken());
			int e = Integer.parseInt(st.nextToken()) % 24;
			int m = Integer.parseInt(st.nextToken()) % 29;
			for (int i = 0; i < 24 * 29; i++) {
				if (result % 24 == e && result % 29 == m)
					break;
				result += 365;
			}
			System.out.println("#" + test_case + " " + result);
		}
	}
}
```

[아카이브 원본 데이터](https://github.com/licsrang/MyStudyArchive/blob/main/public/data/db.json)
