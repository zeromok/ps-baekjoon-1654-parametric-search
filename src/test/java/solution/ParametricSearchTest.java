package solution;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ParametricSearchTest {

	@Test
	void 예제1_기본케이스() {
		// G
		int[] cables = {802, 743, 457, 539};
		int N = 11;

		// W
		long result = ParametricSearch.solve(cables, N);

		// T
		assertEquals(200, result);
	}

	@Test
	void 랜선1개로_많은개수() {
		// G
		int[] cables = {100};
		int N = 10;

		// W
		long result = ParametricSearch.solve(cables, N);

		// T
		assertEquals(10, result);
	}

	@Test
	void int범위_최대값_처리() {
		// G
		int[] cables = {Integer.MAX_VALUE};
		int N = 1;

		// W
		long result = ParametricSearch.solve(cables, N);

		// T
		assertEquals(Integer.MAX_VALUE, result);
	}
}