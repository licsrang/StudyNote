# Day03 — 결측치 및 이상치 탐색·처리

[Notion 원문](https://app.notion.com/p/42c0776638c180e1b8eada58b07ea8d0)

## 데이터 품질 점검

결측치 : 값이 비어 있는 경우
이상치 : 다른 값들과 비교했을 때 지나치게 크거나 작은 값

## 결측치 탐색

Pandas에서는 isnull() 또는 isna() 함수를 사용하여 결측치를 확인할 수 있습니다.

```python
df.isnull().sum()
df.isna().sum()
# 동일한 실행 결과
```

실행 결과

```text
PassengerId      0
Survived         0
Pclass           0
Name             0
Sex              0
Age            177
SibSp            0
Parch            0
Ticket           0
Fare             0
Cabin          687
Embarked         2
dtype: int64
```

## 이상치 탐색

이상치란 다른 데이터 값들과 비교했을 때 비정상적으로 크거나 작은 값을 의미합니다.
이러한 이상치들은 평균과 같은 통계 수치를 왜곡하고, 머신러닝 모델의 예측 성능을 저하시키는 주된 원인이 될 수 있습니다.

- 범위 탐색

  이상치를 찾는 가장 간단한 방법 중 하나는 데이터의 범위를 확인하는 것입니다.
Fare(요금) 변수의 경우를 살펴보겠습니다.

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

결과를 보면 75%의 승객이 31달러 이하의 요금을 냈지만, 최대값(max)은 무려 512달러에 달합니다.
이처럼 75% 지점과 최대값 사이에 큰 차이가 있는 것은, 소수의 값이 다른 대부분의 값과 크게 다를 가능성, 즉 이상치일 가능성을 시사합니다.

- IQR(사분위수 범위)

  IQR은 이상치를 정의하고 찾아내는 데 널리 사용되는 통계적 방법입니다.
데이터의 중간 50%가 모여 있는 구간을 기준으로, 이 범위를 일정 기준 이상 벗어나는 값을 이상치로 판단하는 기법입니다.

  1. 사분위수 계산
     1. Q1(1사분위수) : 데이터의 하위 25%지점
     2. Q3(3사분위수) : 데이터의 하위 75% 지점
  2. IQR 계산 : IQR = Q3 - Q1
  3. 이상치 경계 설정
     1. 최소 경계 (Lower Bound) : Q1 - 1.5 \* IQR
     2. 최대 경계 (Upper Bound) : Q3 + 1.5 \* IQR
  4. 판단 : 위 경계를 벗어나는 모든 값은 이상치로 간주합니다.

```python
# 1. 사분위수 계산
Q1 = df['Fare'].quantile(0.25)
Q3 = df['Fare'].quantile(0.75)
IQR = Q3 - Q1;

# 2. 이상치 경계 설정
lower_bound = Q1 - 1.5 * IQR
upper_bound = Q3 + 1.5 * IQR

print(f"01: {Q1}, 03: {Q3}, IQR: {IQR}")
print(f"이상치 최소 경계: {lower_bound:.2f}")
print(f"이상치 최대 경계: {upper_bound:.2f}")

# 3. 경계를 벗어나는 이상치 데이터 확인
outliers = df[(df['Fare'] < lower_bound) | (df['Fare'] > upper_bound)]
print(f"\n총 {len(outliers)}개의 이상치 발견")
print(outliers.head())
```

실행 결과

```text
01: 7.9104, 03: 31.0, IQR: 23.0896
이상치 최소 경계: -26.72
이상치 최대 경계: 65.63

총 116개의 이상치 발견
    PassengerId  Survived  Pclass  \
1             2         1       1   
27           28         0       1   
31           32         1       1   
34           35         0       1   
52           53         1       1   

                                                 Name     Sex   Age  SibSp  \
1   Cumings, Mrs. John Bradley (Florence Briggs Th...  female  38.0      1   
27                     Fortune, Mr. Charles Alexander    male  19.0      3   
31     Spencer, Mrs. William Augustus (Marie Eugenie)  female   NaN      1   
34                            Meyer, Mr. Edgar Joseph    male  28.0      1   
52           Harper, Mrs. Henry Sleeper (Myna Haxtun)  female  49.0      1   

    Parch    Ticket      Fare        Cabin Embarked  
1       0  PC 17599   71.2833          C85        C  
27      2     19950  263.0000  C23 C25 C27        S  
31      0  PC 17569  146.5208          B78        C  
34      0  PC 17604   82.1708          NaN        C  
52      0  PC 17572   76.7292          D33        C  
```

- 다양한 이상치 탐색 기법

  IQR 외에도 다양한 이상치 탐색 기법이 존재하며, 데이터의 특성과 분석 목적에 따라 적절한 방법을 선택할 수 있습니다.

  1. Z-점수(Z-Score)

     데이터가 정규분포에 가깝다고 가정할 때 사용하는 방법입니다.
평균으로부터 각 데이터 포인트가 표준편차의 몇 배만큼 떨어져 있는지를 측정하며, 보통 Z-점수가 -3보다 작거나 +3보다 큰 값을 이상치로 판단합니다.

  2. 머신러닝 기법

     DBSCAN과 같은 밀도 기반 클러스터링 알고리즘이나 Isolation Forest와 같은 알고리즘을 사용하기도 합니다. 이러한 기법들은 데이터의 분포를 가정하지 않으며, 다차원의 복잡한 데이터에서도 효과적으로 이상치를 탐지할 수 있습니다.

## 결측치 처리 : 삭제와 대체

결측치를 처리하는 방법은 크게 두가지 입니다. 결측치가 있는 행(또는 열)을 삭제하거나, 적절한 값으로 대체하는 것입니다. 어떤 방법을 선택할지는 데이터의 양과 결측치의 비율에 따라 달라집니다.

1. 방법 1 : 결측치 삭제 - dropna()

   결측치가 포함된 행을 통째로 삭제하는 가장 간단한 방법 입니다. 데이터가 충분히 많고, 결측치가 전체 데이터에서 차지하는 비율이 낮을 때 사용합니다.

```python
# Titanic 데이터에서 Age에 결측치가 있는 행 확인
print("처리 전 데이터 수:", len(df))
print("Age 결측치 수:", df['Age'].isnull().sum())

# 결측치가 있는 행 삭제
df_dropped = df.dropna(subset=['Age'])

print("처리 후 데이터 수:", len(df_dropped))
```

2. 방법2: 결측치 대체 - fillna()

   결측치를 삭제하면 일부 데이터가 손실될 수 있습니다. 대안으로, 적절한 값으로 채워 넣는 방법이 있습니다. Pandas의 fillna()는 결측치를 원하는 값으로 대체해 줍니다.
평균으로 대체하는 것이 가장 일반적인 방법이지만, 데이터의 특성에 따라 중앙값이나 최빈값을 사용하기도 합니다.

```python
# 원본 Age에서 중앙값으로 대체한 결과를 별도로 계산
age_filled_with_median = df['Age'].fillna(df['Age'].median())

# Age 컬럼의 결측치를 평균(mean)으로 대체
df['Age'] = df['Age'].fillna(df['Age'].mean())

# 확인: 결측치가 0인지 체크
print("Age 결측치 수:", df['Age'].isnull().sum())

# 최빈값으로 대체 (범주형 데이터에 적합)
df['Embarked'] = df['Embarked'].fillna(df['Embarked'].mode()[0])
```

## 이상치 처리 : 삭제, 대체, 유지

이상치를 발견했을 때 처리 방법은 크게 세 가지 입니다. 삭제하거나, 다른 값으로 대체하거나, 그대로 유지하는 것입니다. 각각의 장단점을 알아보겠습니다.

1. 방법 1 : 이상치 삭제

   이상치가 명백한 오류인 경우, 해당 행을 삭제할 수 있습니다.

```python
# 앞에서 구한 IQR 기반 이상치 경계를 활용
Q1 = df['Fare'].quantile(0.25)
Q3 = df['Fare'].quantile(0.75)
IQR = Q3 - Q1;
lower = Q1 - 1.5 * IQR
upper = Q3 + 1.5 * IQR

# 이상치를 제외한 데이터만 필터링
df_no_outlier = df[(df['Fare'] >= lower) & (df['Fare'] <= upper)]

print(f"원본: {len(df)}행 -> 이상치 제거 후: {len(df_no_outlier)}행")
```

2. 방법 2 : 이상치 대체 - clip()

   이상치를 삭제하면 데이터를 잃게 됩니다. clip() 함수는 특정 범위를 벗어나는 값을 경계값으로 제한하는 방법으로, 데이터를 보존하면서 이상치의 영향을 줄일 수 있는 가장 실용적인 방법입니다.

```python
# 하한과 상한을 동시에 설정
df['Fare'] = df['Fare'].clip(lower=10, upper=300)

# IQR 기반으로 자동 계산하여 clip하는 방법
Q1 = df['Fare'].quantile(0.25)
Q3 = df['Fare'].quantile(0.75)
IQR = Q3 - Q1;
lower_bound = Q1 - 1.5 * IQR
upper_bound = Q3 + 1.5 * IQR
df['Fare'] = df['Fare'].clip(lower=lower_bound, upper=upper_bound)

print(f"Fare 범위: {df['Fare'].min()} ~ {df['Fare'].max()}")
```

3. 방법 3 : 이상치 유지

   모든 이상치를 제거하거나 대체해야 하는 것은 아닙니다. 이상치가 실제 데이터의 특성을 반영하는 경우에는 그대로 유지하는 것이 더 적합합니다. 이러한 판단은 도메인 지식과 분석 목적에 따라 달라집니다.

4. 이상치 처리 방법 비교

| 방법 | 코드 | 장점 | 단점 |
| --- | --- | --- | --- |
| 삭제 | 불리언 인덱싱 | 명백한 오류 제거 | 데이터 손실 |
| 경계값 대체 | `df['col'].clip(lower, upper)` | 행 수 유지, 값 범위 제한 | 원래 값의 정보 일부 손실 |
| 평균·중앙값 대체 | 이상치를 평균이나 중앙값으로 대체 | 행 수 유지 | 분포 왜곡 가능 |
| 유지 | 원본 값 유지 | 원본 데이터 보존 | 모델 성능에 영향을 줄 수 있음 |
