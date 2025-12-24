# 백준 1654 - 랜선 자르기: 완전탐색의 함정에서 파라메트릭 서치로

[![문제 링크](https://img.shields.io/badge/Baekjoon-1654-blue)](https://www.acmicpc.net/problem/1654)
[![블로그 포스트](https://img.shields.io/badge/Blog-Read%20Full%20Story-green)](https://b-mokk.tistory.com/84)

## 📊 성능 개선

| 접근법 | 시간복잡도 | 예상 실행 시간 | 결과 |
|--------|-----------|---------------|------|
| 완전탐색 | O(2³¹ × K) | ~58시간 | ❌ 시간초과 |
| 파라메트릭 서치 | O(K × log N) | ~0.001초 | ✅ 통과 |

**21조 번 연산 → 30번 이내 연산으로 최적화**

## 🎯 핵심 개념

- **Parametric Search (매개변수 탐색)**
    - 최적화 문제를 결정 문제로 변환
    - 단조성을 활용한 이분 탐색

## 📂 코드 구조

### 시행착오 과정
1. **[BruteForce.java](src/attempts/BruteForce.java)**
    - 완전탐색 시도
    - 실패 이유: O(21조) 시간복잡도

2. **[NaiveBinarySearch.java](src/attempts/NaiveBinarySearch.java)**
    - 이분 탐색 첫 시도
    - 실패 이유: "즉시 return" 로직 (최댓값을 못 찾음)

3. **[IntOverflow.java](src/attempts/IntOverflow.java)**
    - 파라메트릭 서치 구현
    - 실패 이유: int 오버플로우 발생

### 최종 해결
- **[ParametricSearch.java](src/solution/ParametricSearch.java)**
    - long 타입 사용
    - `left + (right - left) / 2` 오버플로우 방지
    - answer 변수로 최댓값 지속 갱신

## 💡 배운 것들

### 1. 질문을 바꾸기
```
Before: "N개를 만들 수 있는 최대 길이는?"
After:  "길이 X일 때 N개 이상 만들 수 있는가?"
```

### 2. 단조성의 중요성
```
길이 ↑ → 개수 ↓
TRUE, TRUE, TRUE, FALSE, FALSE...
→ 경계선을 이분 탐색으로 찾을 수 있음
```

### 3. 구현 디테일
- **타입 선택**: 범위가 크면 long 필수
- **중간값 계산**: 오버플로우 방지
- **최적값 탐색**: 찾아도 계속 갱신

## 📝 전체 해결 과정

전체 문제 해결 과정은 블로그 포스트에서 확인할 수 있습니다:
👉 **[완전탐색의 함정에서 파라메트릭 서치로](https://b-mokk.tistory.com/84)**

## 🔗 관련 링크

- [백준 1654번 문제](https://www.acmicpc.net/problem/1654)
- [블로그 포스트](https://b-mokk.tistory.com/84)

---

**Keywords**: `Parametric Search`, `Binary Search`, `Optimization Problem`, `Decision Problem`, `Time Complexity Optimization`