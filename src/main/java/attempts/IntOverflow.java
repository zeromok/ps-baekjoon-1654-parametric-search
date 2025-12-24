package attempts;

/**
 * 백준 1654 - 랜선 자르기
 * 시도 3: 파라메트릭 서치 구현 (int 타입 사용)
 *
 * <h2>접근 방법</h2>
 * <ul>
 *   <li>완전탐색 → 이분 탐색으로 시간복잡도 개선</li>
 *   <li>즉시 return → answer 변수로 계속 갱신</li>
 *   <li>최적화 문제 → 결정 문제 변환</li>
 * </ul>
 *
 * <h2>실패 이유</h2>
 * <ul>
 *   <li>int 타입 사용으로 인한 오버플로우</li>
 *   <li>랜선 최대 길이: 2³¹-1 (약 21억)</li>
 *   <li>mid = (left + right) / 2에서 left + right가 int 범위 초과</li>
 *   <li>결과: 음수가 되어 ArithmeticException 발생</li>
 * </ul>
 *
 * <h2>발생한 에러</h2>
 * <pre>
 * Exception in thread "main" java.lang.ArithmeticException: / by zero
 *   at canMake (음수 length로 나눗셈 시도)
 * </pre>
 *
 * <h2>학습 포인트</h2>
 * <ul>
 *   <li>문제 범위 확인 필수: 2³¹-1이면 int 불가, long 필요</li>
 *   <li>중간값 계산도 오버플로우 주의</li>
 * </ul>
 *
 * @see <a href="https://blog-link#구현-시도-2차">블로그 포스트 - 구현 시도 2차: 제출했더니 틀렸습니다</a>
 * @author Daniel
 */
class IntOverflow {
	public static int solve(int[] cables, int N) {
		int left = 1;
		int right = getMaxLength(cables);
		int answer = 0;

		while (left <= right) {
			// 문제: left + right 가 int 범위 초과 가능!
			// 예: left=1,000,000,000, right=2,147,483,647
			// → left + right = 음수 (오버플로우)
			int mid = (left + right) / 2;

			if (canMake(cables, mid, N)) {
				answer = mid;
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}

		return answer;
	}

	private static int getMaxLength(int[] cables) {
		int max = 0;
		for (int cable : cables) {
			max = Math.max(max, cable);
		}
		return max;
	}

	private static boolean canMake(int[] cables, int length, int N) {
		long count = 0;
		for (int cable : cables) {
			count += cable / length;  // length 가 음수면 에러!
		}
		return count >= N;
	}
}
