package practice.algorithm.leetcode;

// https://leetcode.com/problems/n-th-tribonacci-number/
// T0 = 0, T1 = 1, T2 = 1, T(n+3) = T(n) + T(n+1) + T(n+2)
// 0 <= n <= 37
// 확정된 접근: bottom-up, 변수 3개 -> 시간 O(n), 공간 O(1)
public class LC1137 {

    public int tribonacci(int n) {
        int answer = 0;
        int first = 0;
        int second = 1;
        int third = 1;
        if (n == 0) {
            return 0;
        }

        if (n == 1 || n == 2) {
            return 1;
        }

        for (int i = 3; i <= n; i++) {
            answer = first + second + third;
            first = second;
            second = third;
            third = answer;
        }

        return answer;
    }
}
