package attempts;

/// 백준 1654 - 랜선 자르기
/// 시도 2: 기본 이분 탐색 적용
/// ## 접근 방법
/// 완전탐색 대신 이분 탐색을 적용하여 시간복잡도 개선 시도.
/// 정렬된 배열이 아닌 "답의 범위"에 이분 탐색 적용.
/// ## 실패 이유
///
///     - 조건을 만족하는 값을 찾으면 즉시 return
///     - 문제: "조건을 만족하는 최댓값"을 찾아야 하는데, 첫 번째로 찾은 값만 반환
///     - 예: 길이 200으로 11개 가능 → 바로 200 반환
///     - 하지만 길이 300으로도 11개 가능할 수 있음 (놓침!)
///
/// ## 학습 포인트
///
///     - 일반 이분 탐색: 값을 찾으면 즉시 종료
///     - 파라메트릭 서치: 값을 찾아도 더 나은 답을 위해 계속 탐색
///
///
/// @see <a href="https://blog-link#구현-시도-1차">블로그 포스트 - 구현 시도 1차</a>
/// @author Daniel
public class NaiveBinarySearch {

	public static long solve(int[] cables, int N) {
		long left = 1;
		long right = getMaxLength(cables);

		while (left <= right) {
			long mid = left + (right - left) / 2;

			if (canMake(cables, mid, N)) {
				// 문제: 조건 만족하면 바로 반환
				// 더 큰 값도 가능한지 확인 안 함!
				return mid;
			} else {
				right = mid - 1;
			}
		}

		return 0;
	}

	private static boolean canMake(int[] cables, long length, int N) {
		long count = 0;
		for (int cable : cables) {
			count += cable / length;
		}
		return count >= N;
	}

	private static long getMaxLength(int[] cables) {
		long max = 0;
		for (int cable : cables) {
			max = Math.max(max, cable);
		}
		return max;
	}
}
