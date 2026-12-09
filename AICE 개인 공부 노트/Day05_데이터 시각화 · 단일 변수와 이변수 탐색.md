# Day05 — 데이터 시각화 · 단일 변수와 이변수 탐색

> **2026-12-09 업데이트** · 추가 시각화 예제 및 해석 반영

[Notion 원문](https://app.notion.com/p/42f0776638c1801fb074e96b2d632b09)

## 데이터 시각화 라이브러리

파이썬으로 데이터 시각화를 할 때, AICE ASSOCIATE 시험에서는 주로 두 가지의 라이브러리를 함께 사용하게 됩니다. 바로 Matplotlib과 Seaborn입니다. 이 둘의 관계를 이해하면 앞으로의 시각화 작업을 훨씬 효율적으로 수행할 수 있습니다.

### Matplotlib

파이썬 데이터 시각화의 기반이 되는 대표적인 라이브러리입니다.
파이썬으로 그래프를 그릴 때 가장 먼저 언급되는 라이브러리 중 하나이며, 거의 모든 종류의 그래프를 만들 수 있을 만큼 강력한 기능을 제공합니다.
가장 큰 특징은 사용자가 플롯의 모든 요소를 직접 제어할 수 있다는 점입니다.
그래프의 크기, 선의 색상, 글꼴, 축의 간격 등 세밀한 부분까지 코드로 조정할 수 있는 높은 자유도를 제공합니다.

### Seaborn

Matplotlib을 더 쉽고 보기 좋게 사용할 수 있도록 만들어진 라이브러리입니다.
Matplotlib을 기반으로 더 세련된 그래프를 간결한 코드로 그릴 수 있게 도와주는 도구입니다.
특히 통계적인 데이터 시각화에 특화되어 있어, 단순히 데이터를 표시하는 것을 넘어 데이터의 분포나 관계를 보여주는 데 매우 효과적입니다.
가장 큰 장점은 Pandas 데이터프레임과 완벽하게 호환된다는 점입니다. 예를 들어, 타이타닉 데이터에서 객실 등급별 평균 생존율을 막대그래프로 그리고 싶을 때, Seaborn을 사용하면 단 한 줄의 코드로도 보기 좋은 그래프를 완성할 수 있습니다.

### Matplotlib과 Seaborn 함께 사용하기

전체적인 그래프는 Seaborn으로 빠르고 간단하게 그린 뒤, 그래프의 제목을 추가하거나(plt.title()) 축의 이름을 바꾸는(plt.xlabel()) 등의 세부적인 마무리는 Matplotlib 함수를 이용해 완성하는 방식입니다.

```python
# 데이터 분석 및 시각화에 필요한 기본 라이브러리를 불러옵니다.
import pandas as pd
import seaborn as sns
import matplotlib.pyplot as plt

# Chapter 03에서 사용한 Titanic 데이터를 다시 불러옵니다.
df = pd.read_csv("Part2 Titanic.csv")
```

## 단일 변수 탐색

가장 먼저 해야 할 일은 각 변수(데이터의 각 열)가 개별적으로 어떤 특성을 가지는지 살펴보는 것입니다.
이를 단일 변수 탐색(Univariate Analysis)이라고 합니다. 즉, 한 번에 하나의 변수만 집중적으로 분석하며 데이터의 기본적인 분포와 특징을 파악하는 단계입니다.
각 범주에 데이터가 몇 개씩 있는지 시각화할 때는 countplot이 가장 효과적입니다.
”질문 1 : 생존자와 사망자는 각각 몇 명이었을까?”
이 질문에 답하기 위해 countplot을 사용할 수 있습니다. countplot은 특정 열(column)에 있는 값들의 개수를 세어 막대그래프로 보여주는 함수입니다. `x='Survived'`는 Survived 열의 값을 기준으로 개수를 세라는 의미이며, `data=df`는 사용할 데이터프레임을 지정합니다.

```python
plt.figure(figsize=(8, 6))

# Survived 변수의 각 값(0, 1)이 몇 개인지 세어 막대그래프로 그립니다.
sns.countplot(x='Survived', data=df)

plt.title('생존자 vs 사망자 수 (0: 사망, 1: 생존)')
plt.show()
```

“질문 2 : 객실 등급별 승객 수는 몇 명이었을까?”

```python
plt.figure(figsize=(8, 6))
# Pclass 변수의 각 값(1, 2, 3)의 개수를 세어 막대그래프로 그립니다.
sns.countplot(x='Pclass', data=df)

plt.title('객실 등급별 승객 수')
plt.show()
```

“질문 3 : 승객들의 나이 분포는 어땠을까?”

bins=30은 전체 나이 범위를 30개의 구간으로 나누어 막대를 그리라는 뜻이며, kde=True 옵션은 데이터의 분포를 부드러운 곡선(Kernel Density  Estimate)으로 함께 보여 주어 전체적인 분포 형태를 파악하는 데 도움을 줍니다.

```python
plt.figure(figsize=(8, 6))

# Age 변수에 대한 히스토그램을 그립니다.
sns.histplot(data=df, x='Age', bins=30, kde=True)

plt.title('승객 나이 분포')
plt.xlabel('나이 (Age)')
plt.ylabel('빈도 (Frequency)')
plt.show()
```

## 이변수 탐색

이제부터는 두 개의 변수를 함께 분석하여 변수들 사이에 숨어있는 관계와 패턴을 찾아보겠습니다.
이를 이변수 탐색(Bivariate Analysis)이라고 합니다.

### `barplot()`으로 그룹별 평균 비교

특정 그룹(범주형 데이터)에 따라 다른 변수(숫자형 데이터)의 평균 값이 어떻게 달라지는지 비교할 때 barplot은 매우 효과적입니다. Seaborn의 barplot은 y축 변수의 평균을 자동으로 계산하여 막대의 높이로 보여주는 유용한 기능을 제공합니다.

“질문 4 : 객실 등급에 따라 생존율은 어떻게 달라졌을까?”

```python
plt.figure(figsize=(8, 6))

# Pclass에 따른 Survived의 평균을 막대그래프로 그립니다.
sns.barplot(x='Pclass', y='Survived', data=df)

plt.title('객실 등급에 따른 생존율')
plt.ylabel('생존율 (Survived Rate)')
plt.show()
```

객실 등급이 높을수록(1등급) 생존율 막대기가 높고, 등급이 낮아질수록 막대의 높이가 급격하게 낮아지는 그래프를 볼 수 있습니다. 이를 통해 객실 등급과 생존율 사이에 뚜렷한 관계가 있음을 확인할 수 있습니다.

“질문 5 : 성별에 따라 생존율은 어떻게 달라졌을까?”

```python
plt.figure(figsize=(8, 6))

# Sex에 따른 Survived의 평균을 막대그래프로 그립니다.
sns.barplot(x='Sex', y='Survived', data=df)

plt.title('성별에 따른 생존율')
plt.ylabel('생존율 (Survived)')
plt.show()
```

여성의 생존율을 나타내는 막대가 남성의 막대보다 훨씬 높게 나타나며, 구조 우선순위는 이 그래프만으로 확인하기 어렵습니다.

### `boxplot()`으로 객실 등급별 요금 분포 비교

“질문 6 : 객실 등급별로 승객들이 낸 요금의 분포는 어떻게 달라질까?”

```python
plt.figure(figsize=(8, 6))

# Pclass에 따른 Fare의 분포를 상자 그림으로 그립니다.
sns.boxplot(x='Pclass', y='Fare', data=df)

plt.title('객실 등급별 요금 분포')
plt.ylabel('요금 (Fare)')
plt.show()
```

이 그래프는 단순히 1등실의 평균 요금이 비싸다는 것을 넘어, 요금의 전체적인 범위와 변동폭 역시 1등실이 훨씬 크다는 것을 보여줍니다. 또한 우리가 EDA 파트에서 확인했던 요금 이상치(outlier)들이 대부분 1등실에 집중되어 있다는 사실도 다시 한 번 시각적으로 확인할 수 있습니다.

### `scatterplot()`으로 나이와 요금의 관계 확인

scatterplot(산점도)은 두 개의 숫자형 변수를 각각 x축과 y축에 놓고, 각 데이터 포인트를 점으로 표현하는 그래프입니다. 점들이 모여 있는 패턴을 통해 두 변수 간의 관계(선형성, 군집, 분포 등)를 파악할 수 있습니다.

“질문 7 : 승객의 나이와 요금 사이에는 어떤 관계가 있을까?”

```python
plt.figure(figsize=(10, 8))

# Age와 Fare의 관계를 산점도로 그립니다.
sns.scatterplot(x='Age', y='Fare', data = df)

plt.title('나이와 요금의 관계 (산점도)')
plt.xlabel('나이 (Age)')
plt.ylabel('요금 (Fare)')
plt.show()
```

그래프 전반에 걸쳐 점들이 넓게 퍼져 있어, 나이와 요금 사이에 뚜렷한 선형 관계는 보이지 않습니다. 하지만 요금이 매우 높은 이상치들은 대부분 20대에서 50대 사이에 분포하는 것을 확인할 수 있습니다.

### `jointplot()`으로 관계와 분포 확인

scatterplot이 두 변수의 관계를 점으로만 보여줬다면, Seaborn의 jointplot은 여기에 각 변수의 분포(히스토그램)까지 함께 보여주는 강력한 시각화 도구입니다. 하나의 그래프에서 두 변수의 관계(중앙의 산점도)와 각 변수의 분포(상단과 우측의 히스토그램)를 동시에 확인 할 수 있어, 데이터를 더 깊이 이해하는데 매우 유용합니다.

“질문 8 : 승객의 나이(Age)와 요금(Fare)의 관계와 분포는 어떻게 나타날까?”

```python
# 나이와 요금의 관계 및 분포를 jointplot으로 그립니다.
sns.jointplot(x='Age', y='Fare', data=df)
plt.show()
```

그래프 중앙에는 scatterplot과 동일한 산점도가, 상단에는 Age의 분포(히스토그램), 우측에는 Fare의 분포가 함께 나타납니다.

## `heatmap()`으로 상관계수 시각화

heatmap(히트맵)은 여러 숫자형 변수 사이의 상관계수 행렬을 색상으로 시각화 하는 도구입니다.

“질문 9 : 타이타닉 데이터의 숫자형 변수들 사이에는 어떤 상관관계가 나타날까?”

```python
# 상관계수 행렬을 계산합니다
corr_matrix = df.corr(numeric_only=True)

plt.figure(figsize=(12, 10))

# 히트맵을 생성합니다
sns.heatmap(corr_matrix, annot=True, cmap='coolwarm')
plt.title('변수 간 상관관계 히트맵')
plt.show()
```

이 히트맵을 통해 Pclass와 Fare 사이의 강한 음의 상관관계(진한 파란색)나 SibSp와 Parch 사이의 양의 상관관계(붉은색)를 색상만으로 한눈에 확인할 수 있습니다.

## `lineplot()`으로 평균 요금 추세 확인

line(선 그래프)은 x축 변수에 따라 y축 변수가 어떻게 변화하는지 선으로 연결하여 보여주는 그래프입니다. 주로 시간의 흐름에 따른 데이터 변화를 보여주는데 많이 사용되지만, 다른 연속적인 변수에 따른 변화를 보는데에도 활용할 수 있습니다.

“질문 10 : 나이에 따라 평균 요금은 어떻게 달라질까?”

```python
plt.figure(figsize=(10, 6))

# 나이에 따른 평균 요금의 추세를 선 그래프로 그립니다.
sns.lineplot(x='Age', y='Fare', data=df)
plt.title('나이에 따른 평균 요금 추세')
plt.xlabel('나이 (Age)')
plt.ylabel('평균 요금 (Average Fare)')
plt.show()
```

## `hue`로 그룹을 색상으로 구분

지금까지의 분석이 2차원 평면에서 이루어졌다면, hue 옵션은 우리에게 세 번째 차원을 선물합니다.
hue는 Seaborn의 거의 모든 함수에서 사용할 수 있는 매우 강력한 파라미터로, 기존의 x, y축에 더해 또 다른 범주형 변수를 색상으로 구분하여 보여줍니다.
이를 통해 변수들 간의 복합적인 관계를 입체적으로 분석할 수 있습니다.

“질문 11 : 3등실 여성과 1등실 남성 중 어느 집단의 생존율이 더 높았을까?”

```python
plt.figure(figsize=(10, 8))

# x='Pclass', y='Survived' 그래프에 hue='Sex' 옵션을 추가합니다.
sns.barplot(x='Pclass', y='Survived', hue='Sex', data=df)

plt.title('객실 등급과 성별에 따른 생존율')
plt.ylabel('생존율 (Survived Rate)')
plt.show()
```

이 그래프는 이전의 단편적인 분석에서는 확인하기 어려웠던 중요한 사실을 알려줍니다. 바로 모든 객실 등급에서 여성의 생존율이 남성보다 더 높게 나타났다는 점입니다. 심지어 3등실 여성의 생존율이 1등실 남성의 생존율보다도 높게 나타납니다. 이 결과는 객실 등급과 성별을 함께 나눠 볼 필요가 있음을 보여줍니다. 각 변수의 독립적인 영향은 이 그래프만으로 판단하기 어렵습니다.
