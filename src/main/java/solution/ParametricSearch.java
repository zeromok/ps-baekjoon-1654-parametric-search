package solution;

/// 백준 1654 - 랜선 자르기
/// 최종 해결: 파라메트릭 서치 (Parametric Search)
/// ## 핵심 개념
///
///     - 파라메트릭 서치: 최적화 문제를 결정 문제로 변환
///     - 최적화 문제: "N개를 만들 수 있는 랜선의 최대 길이는?"
///     - 결정 문제: "길이 X일 때 N개 이상 만들 수 있는가?" (YES/NO)
///
/// ## 단조성 (Monotonicity)
/// <pre>
/// 길이 100cm → 50개 생산 (가능 ✓)
/// 길이 200cm → 25개 생산 (가능 ✓)
/// 길이 300cm → 11개 생산 (가능 ✓)
/// 길이 400cm → 10개 생산 (불가능 ✗)
/// 길이 500cm → 8개 생산  (불가능 ✗)
/// TRUE, TRUE, TRUE, FALSE, FALSE...
/// → 경계선을 이분 탐색으로 찾을 수 있음
/// </pre>
/// ## 시간복잡도
///
///     - O(K × log(max_length))
///     - K=10,000, max=2³¹-1 → 약 10,000 × 31 = 310,000번
///     - 완전탐색 21조 번 vs 파라메트릭 서치 31만 번
///
/// ## 해결한 문제들
/// <ol>
///     - 완전탐색 시간초과 → 이분 탐색 (O(N) → O(log N))
///     - int 오버플로우 → long 타입 사용
///     - 중간값 계산 오버플로우 → left + (right - left) / 2
///     - 최댓값 찾기 → answer 변수로 지속 갱신
/// </ol>
///
/// @see <a href="https://blog-link#최종-해결">블로그 포스트 - 최종 해결</a>
/// @author Daniel
public class ParametricSearch {
	/// 파라메트릭 서치로 문제 해결
	///
	/// @param cables K개의 랜선 길이 배열
	/// @param N 필요한 랜선 개수
	/// @return N개 이상 만들 수 있는 최대 랜선 길이
	public static long solve(int[] cables, int N) {
		long left = 1;                      // 최소 가능 길이
		long right = getMaxLength(cables);   // 최대 가능 길이
		long answer = 0;                     // 결과 저장 변수

		while (left <= right) {
			// 오버플로우 방지: (left + right) / 2 대신
			long mid = left + (right - left) / 2;

			if (canMake(cables, mid, N)) {
				// 조건 만족: 현재 길이로 N개 이상 만들 수 있음
				answer = mid;           // 일단 저장
				left = mid + 1;         // 더 큰 값도 가능한지 계속 탐색
			} else {
				// 조건 불만족: 이 길이로는 N개를 못 만듦
				right = mid - 1;        // 더 작은 값 시도
			}
		}

		return answer;  // 최종적으로 찾은 최댓값
	}

	/// 배열에서 최댓값 찾기
	///
	/// @param cables 랜선 길이 배열
	/// @return 가장 긴 랜선의 길이
	private static long getMaxLength(int[] cables) {
		long max = 0;
		for (int cable : cables) {
			max = Math.max(max, cable);
		}
		return max;
	}

	/// 결정 문제: 주어진 길이로 N개 이상 만들 수 있는가?
	///
	/// 이 함수가 파라메트릭 서치의 핵심입니다.
	/// 최적화 문제를 YES/NO로 답할 수 있는 결정 문제로 변환합니다.
	///
	/// @param cables 보유한 랜선들
	/// @param length 자를 길이
	/// @param N 필요한 개수
	/// @return N개 이상 만들 수 있으면 true
	private static boolean canMake(int[] cables, long length, int N) {
		long count = 0;
		for (int cable : cables) {
			count += cable / length;
		}
		return count >= N;
	}
}
