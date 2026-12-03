# Day02 — Titanic 데이터 탐색 · EDA

[Notion 원문](https://app.notion.com/p/42b0776638c1803994b6d9e013d018f4)

## 탐색적 데이터 분석(EDA)

- EDA란?

  데이터를 ‘탐색’하고 ‘탐험’하는 과정입니다. 분석가가 데이터를 이해하고, 숨겨진 패턴을 발견하며, 모델링 이전에 필요한 정리 작업을 결정하는 단계입니다.

- EDA를 하는 과정에서 핵심적인 부분
  - 데이터의 품질을 확인합니다. 빠진 값이나 비정상적인 값이 있는지, 잘못 입력된 값은 없는지 확인해야 이후의 분석 결과가 왜곡되지 않습니다.
  - 데이터 속에 숨어있는 패턴과 관계를 발견합니다. 어떤 변수가 중요한 역할을 하는지, 변수들 사이의 관계나 상관성을 탐색하면서 분석의 방향을 설정하게 됩니다.
  - 마지막으로, 모델링을 위한 준비를 마무리합니다. 머신러닝이나 통계 모델은 데이터의 상태에 매우 민감하기 때문에, 깨끗하고 잘 정리된 데이터를 만드는 것은 모델의 성능을 좌우하는 결정적인 단계입니다.

이처럼 EDA는 단순히 ‘첫 확인 작업’이 아니라, 분석 전체의 성패를 좌우하는 핵심 과정입니다.

## Titanic 데이터 불러오기

```python
import pandas as pd

# Titanic 데이터 불러오기
df = pd.read_csv("Part2 Titanic.csv")

# 데이터의 처음 5행 확인
print(df.head())
```

우리는 Titanic.csv 파일을 중심으로 학습하지만, 실제 현업에서는 데이터가 CSV, Excel, JSON, 기타 텍스트 파일 등 다양한 형태로 존재합니다. Pandas는 `read_csv()`와 같이 파일 형식에 맞는 함수로 표 형태의 데이터를 DataFrame으로 읽을 수 있습니다.

## 데이터의 기본 구조 확인

```python
print(df.shape)
```

실행 결과는 (행의 수, 열의 수) 형태로 나타납니다. (891, 12)

```python
df.info()
```

Pandas의 info() 함수는 데이터의 전체 구조를 한눈에 보여주는 도구입니다.

실행 결과

```text
<class 'pandas.DataFrame'>
RangeIndex: 891 entries, 0 to 890
Data columns (total 12 columns):
 #   Column       Non-Null Count  Dtype  
---  ------       --------------  -----  
 0   PassengerId  891 non-null    int64  
 1   Survived     891 non-null    int64  
 2   Pclass       891 non-null    int64  
 3   Name         891 non-null    str    
 4   Sex          891 non-null    str    
 5   Age          714 non-null    float64
 6   SibSp        891 non-null    int64  
 7   Parch        891 non-null    int64  
 8   Ticket       891 non-null    str    
 9   Fare         891 non-null    float64
 10  Cabin        204 non-null    str    
 11  Embarked     889 non-null    str    
dtypes: float64(2), int64(5), str(5)
memory usage: 118.9 KB
```

위 출력 결과에서 몇 가지 중요한 사실을 알 수 있습니다.

1. 전체 데이터는 891개의 행(승객 정보), 12개의 열(속성)로 이루어져 있다.
2. Age, Cabin, Embarked 열의 Non-Null Count가 다른 열보다 적은 것으로 보아 결측치가 존재한다.
3. int64, float64, object와 같은 자료형을 통해 해당 열이 숫자형인지, 문자열인지 구분할 수 있다.

숫자형 데이터가 어떤 분포를 가지고 있는지, 평균이나 표준편차는 어떤지를 확인하는 것도 EDA의 핵심입니다.

describe() 함수는 이를 간단히 보여줍니다.

```python
print(df.describe())
```

실행 결과

```text
       PassengerId    Survived      Pclass         Age       SibSp  \
count   891.000000  891.000000  891.000000  714.000000  891.000000   
mean    446.000000    0.383838    2.308642   29.699118    0.523008   
std     257.353842    0.486592    0.836071   14.526497    1.102743   
min       1.000000    0.000000    1.000000    0.420000    0.000000   
25%     223.500000    0.000000    2.000000   20.125000    0.000000   
50%     446.000000    0.000000    3.000000   28.000000    0.000000   
75%     668.500000    1.000000    3.000000   38.000000    1.000000   
max     891.000000    1.000000    3.000000   80.000000    8.000000   

            Parch        Fare  
count  891.000000  891.000000  
mean     0.381594   32.204208  
std      0.806057   49.693429  
min      0.000000    0.000000  
25%      0.000000    7.910400  
50%      0.000000   14.454200  
75%      0.000000   31.000000  
max      6.000000  512.329200  
```

## 개별 변수의 특성 파악

describe() 함수는 숫자형 변수의 기술 통계량을 한 번에 보여주는 편리한 기능이지만, 때로는 특정 변수 하나하나를 집중적으로 탐색해야 할 때가 있습니다. Pandas는 각 변수(열)에 대한 통계치를 개별적으로 계산할 수 있는 다양한 함수를 제공합니다.

```python
# 나이(Age) 변수의 평균 계산
mean_age = df['Age'].mean()
print(f"승객 평균 나이: {mean_age:.2f}세")

# 나이(Age) 변수의 중앙값 계산
median_age = df['Age'].median()
print(f"승객 나이 중앙값: {median_age:.2f}세")

# 최고령 및 최연소 승객 나이 확인
min_age = df['Age'].min()
max_age = df['Age'].max()
print(f"최고령 승객: {max_age}세, 최연소 승객: {min_age}세")

# 전체 요금(Fare)의 합계 계산
total_fare = df['Fare'].sum()
print(f"총 탑승 요금: {total_fare:.2f}달러")

# 나이가 기록된 승객 수 계산 (결측치 제외)
age_count = df['Age'].count()
print(f"나이가 기록된 승객 수: {age_count}명")
```

## 범주형 변수 탐색

범위 내의 문자열이나 숫자로 구성된 데이터를 범주형 변수라고 합니다. 이러한 변수들은 각 값들이 몇 개씩 나타나는지 빈도를 확인하는 것이 일반적입니다.

```python
# 성별(Sex)에 따른 승객 수 계산
gender_counts = df['Sex'].value_counts()
print("\n성별에 따른 승객 수:\n", gender_counts)
print("-" * 30)

# 객실 등급(Pclass)에 따른 승객 수 계산
pclass_counts = df['Pclass'].value_counts()
print("\n객실 등급에 따른 승객 수:\n", pclass_counts)
print("-" * 30)

# 승선항(Embarked)의 종류 확인
embarked_unique = df['Embarked'].unique()
print("승선항 종류:", embarked_unique)
```
