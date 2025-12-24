package attempts;

/// 백준 1654 - 랜선 자르기
/// 시도 1: 완전탐색
/// ## 접근 방법
/// "가장 짧은 랜선 길이부터 시작해서 1씩 줄여가며 확인하면 되지 않을까?"
///
/// 생각의 흐름:
///
///     - 최소 랜선 길이로 자르면 → 최대 개수 생산 가능
///     - 1씩 줄여가며 확인하면 → 처음으로 조건 만족하는 길이 = 최댓값
///     - 직관적이고 확실한 방법!
///
/// ## 실패 이유
///
///     - 시간복잡도: O(min_cable × K)
///     - 최악의 경우: O(2³¹ × 10,000) ≈ 21조
///     - 예상 실행 시간: 약 58시간
///     - 결과: 시간 초과
///
/// ## 학습 포인트
/// 직관적인 접근법도 반드시 시간복잡도 분석이 필요.
/// 선형 탐색 O(N)이 불가능할 때 로그 탐색 O(log N)을 고려.
///
/// @see <a href="https://blog-link#첫-접근:-완전-탐색">블로그 포스트 - 첫 접근: 완전 탐색</a>
/// @author Daniel
public class BruteForce {

	/// 완전탐색으로 문제 해결 시도
	/// @param cables 보유한 K개의 랜선 길이
	/// @param N 필요한 랜선 개수
	/// @return N개를 만들 수 있는 최대 랜선 길이 (시간초과로 실제론 불가능)
	public static long solve(int[] cables, int N) {
		// 가장 긴 랜선 찾기 (최대 가능 길이)
		long maxLength = 0;
		for (int cable : cables) {
			maxLength = Math.max(maxLength, cable);
		}

		// 최소 랜선 길이부터 1까지 하니씩 시도
		// "가장 짧은 랜선을 기준으로 최소길이 까지 잘라보면 되지 않을까?
		for (long length = maxLength; length >= 1; length--) {
			if (canMake(cables, length, N)) {
				return length; // 첫 번째로 가능한 길이 = 최댓값
			}
		}
		return 0;
	}

	/// 주어진 길이로 N개 이상의 랜선을 만들 수 있는지 확인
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
