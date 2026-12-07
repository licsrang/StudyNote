# Day05 — 데이터 시각화 · 단일 변수와 이변수 탐색

> **진행 중** · 2026-12-07까지 정리한 내용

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
