# SWEA 16546 Baby-gin 실습

- 출처 SWEA · D2
- 원문 상태 풀이 완료로 기록됨

## 풀이 메모

숫자 6개를 빈도 배열에 기록한다. 같은 숫자가 3개 모이면 트리플렛으로 제거한다. 남은 숫자가 없으면 성공이고, 남아 있으면 연속한 세 숫자의 빈도를 검사해 런을 판정한다. 결과는 테스트 케이스 번호와 함께 출력한다.

## 복잡도

케이스당 숫자 6개와 빈도 배열 10칸을 다루므로 시간과 추가 공간은 `O(1)`이다.

## Java 풀이

```java
import java.util.*;
import java.io.*;

class Solution {
	static int N;

	public static void main(String args[]) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int T = Integer.parseInt(br.readLine().trim());
		for (int test_case = 1; test_case <= T; test_case++) {
			int[] count = new int[10];
			int mod = 0;
			String str = br.readLine();
			int idx = 0;
			for (int i = 0; i < 6; i++) {
				idx = str.charAt(i) - '0';
				count[idx]++;
				mod++;
				if (count[idx] == 3) {
					count[idx] = 0;
					mod -= 3;
				}
			}
			boolean result = true;
			if (mod != 0) {
				result = false;
				for (int i = 1; i < 9; i++) {
					if (count[i - 1] == count[i] && count[i] == count[i + 1] && count[i] != 0) {
						result = true;
						break;
					}
				}
			}
			System.out.println("#" + test_case + " " + result);
		}
	}
}
```

[아카이브 원본 데이터](https://github.com/licsrang/MyStudyArchive/blob/main/public/data/db.json)
