# Day01 — 환경 설정 · NumPy · Pandas 기초

[Notion 원문](https://app.notion.com/p/42a0776638c1808b9010db21b41129f4)

## 환경 설정 및 라이브러리 확인

```python
# 데이터 처리 기본 라이브러리
import numpy
import pandas

# 데이터 시각화 라이브러리
import matplotlib
import seaborn

# 머신러닝 & 딥러닝 라이브러리
import sklearn
import xgboost
import tensorflow

#모든 라이브러리가 성공적으로 로드되었습니다!
print("모든 필수 라이브러리가 성공적으로 로드되었습니다. 분석을 시작할 준비가 되었습니다.")
```

정형 데이터 : 가장 다루기 쉬운 형태로, 표 형태의 데이터를 말합니다.

반정형 데이터 : JSON 이나 XML처럼 특정 규칙이나 태그를 통해 구조를 파악할 수 있는 데이터입니다.

비정형 데이터 : 가장 다루기 어려운 형태로 정해진 구조가 없는 데이터를 말합니다.

## 파이썬의 기본 데이터 구조

- 변수 : 데이터를 담는 상자
- 리스트 : 순서가 있는 데이터의 나열
- 딕셔너리 : 이름표가 붙은 데이터
- 리스트의 리스트 : 표 형태 데이터의 표현

## 파이썬 기본 구조의 한계

- 열(Column)을 다루기 어렵다
- 계산이 번거롭다
- 더 전문적인 도구가 필요하다

## NumPy 배열

Numpy란? : Numerical Python의 줄임말로, 이름 그대로 파이썬에서 숫자 데이터를 다루는 데 특화된 기본적이고 강력한 라이브러리입니다.

NumPy 배열의 장점

- 동일한 자료형의 데이터만 담을 수 있으며, 메모리의 데이터 버퍼에 배열 요소를 저장합니다. 이러한 구조 덕분에 C언어로 작성된 코드를 통해 데이터를 처리하고 훨씬 빠른 속도로 동일한 계산을 수행할 수 있습니다.
- 수많은 수학 함수를 내장하고 있습니다.

## 리스트를 NumPy 배열로 변환

```python
# NumPy 라이브러리를 'np' 라는 별칭으로 불러옵니다.
import numpy as np

# 파이썬 리스트 생성
scores_list = [95, 88, 100]

# 리스트를 NumPy 배열로 변환
scores_array = np.array(scores_list)

print("파이썬 리스트:", scores_list)
print("NumPy 배열:", scores_array)
print("배열의 타입:", type(scores_array))
```

## 벡터화 연산

- 파이썬의 기본 리스트 사용 코드

```python
# 파이썬 리스트를 사용한 단계별 작업
scores_list = [70, 85, 92, 68]
updated_scores = [] # 결과를 담을 빈 리스트 준비

# scores_list의 모든 정수에 대해 반복 작업을 시작
for score in scores_list:
    updated_scores.append(score + 5)

print(updated_scores)
#[75, 90, 97, 73]
```

- NumPy 사용 코드

```python
import numpy as np

#NumPy 배열을 사용한 벡터화 연산
scores_array = np.array([70, 85, 92, 68])
updated_scores = scores_array + 5

print(updated_scores)
#[75 90 97 73]
```

## 인덱싱과 슬라이싱

- 인덱싱 : 배열의 특정 위치에 있는 단 하나의 원소를 콕 집어 선택하는 방법입니다.

```python
import numpy as np

scores = np.array([88, 92, 75, 99, 81])

# 첫 번째(0번 인덱스) 원소 꺼내기
first_score = scores[0]

# 네 번째(3번 인덱스) 원소 꺼내기
fourth_score = scores[3]

print("전체 점수:", scores)
print("첫 번째 점수:", first_score)
print("네 번째 점수:", fourth_score)
```

- 슬라이싱

```python
import numpy as np
scores = np.array([88, 92, 75, 99, 81])

# 1번 인덱스부터 4번 인덱스 "앞까지" (즉, 1~3번) 잘라내기
middle_scores = scores[1:4]

# 처음부터 3번 인덱스 "앞까지" (즉, 0~2번) 잘라내기
# 시작 인덱스는 생략할 수 있습니다.
first_half = scores[:3]

# 2번 인덱스부터 "끝까지" 잘라내기
# 끝 인덱스는 생략할 수 있습니다.
second_half = scores[2:]

print("1번부터 3번까지:", middle_scores)
print("처음부터 2번까지:", first_half)
print("2번부터 끝까지:", second_half)
```

## Pandas의 Series와 DataFrame

Pandas의 핵심 자료 구조

- 시리즈(Series) : 데이터가 한 줄로 나열된다는 점은 NumPy와 비슷하지만 단순 순서 번호만이 아닌 직접 의미를 부여한 이름표를 붙일 수 있음

```python
import pandas as pd
import numpy as np

# NumPy 배열 (숫자 주소만 있음)
scores_np = np.array([95, 88, 100])

# Pandas Series (인덱스 이름표를 직접 지정)
scores_pd = pd.Series([95, 88, 100], index=['Alice', 'Bob', 'Charlie'])

print("--- NumPy Array ---")
print(scores_np)
print("\n--- Pandas Series ---")
print(scores_pd)
```

- 데이터프레임

```python
import pandas as pd

# 1. 성적표에 넣을 '열(column)' 단위로 데이터를 준비합니다.
student_data = {
    '국어' : [95, 100, 85],
    '영어' : [85, 95, 90],
    '수학' : [100, 80, 95]
}

# 2. pd.DataFrame()이라는 틀에 준비된 데이터를 넣어줍니다.
df = pd.DataFrame(student_data, index=['Alice', 'Bob', 'Charlie'])

# 3. 완성된 성적표(DataFrame)를 출력합니다.
print(df)
```

## DataFrame에서 행과 열 선택

- 열(Column) 선택하기

```python
math_scores = df['수학']
print("\n--- 수학 점수 ---")
print(math_scores)
```

```python
kor_eng_scores = df[['국어', '영어']]
print("\n--- 국어, 영어 점수 ---")
print(kor_eng_scores)
```

- 행(Row) 선택하기

```python
# 'Bob' 학생의 모든 과목 점수 (행) 선택
bob_scores = df.loc['Bob']

# 'Charlie' 학생의 '영어' 점수만 선택 (행, 열 동시 지정)
charlie_eng_score = df.loc['Charlie', '영어']

print("\n--- Bob의 모든 점수 ---")
print(bob_scores)
print("\nCharlie의 영어 점수:", charlie_eng_score)
```

```python
# 1번 위치의 행 (Bob) 선택 (Alice가 0번이므로 Bob은 1번)
second_student = df.iloc[1]

# 0번 위치의 행(Alice)의 2번 위치의 열(수학) 선택
alice_math_score = df.iloc[0, 2]

print("\n--- 1번 위치 학생의 점수 ---")
print(second_student)
print("\n[0, 2] 위치의 값:", alice_math_score)
```
