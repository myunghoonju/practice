package practice.algorithm.leetcode;

// https://leetcode.com/problems/n-th-tribonacci-number/
// T0 = 0, T1 = 1, T2 = 1, T(n+3) = T(n) + T(n+1) + T(n+2)
// 0 <= n <= 37
// 확정된 접근: bottom-up, 변수 3개 -> 시간 O(n), 공간 O(1)
public class LC1137 {

    public int tribonacci(int n) {
        // 여기에 pseudocode 주석 작성
        // T0 = 0
        // T1 = 1
        // T2 = 1
        // n = 3 일때 T3 = T0 + T1 + T2 = 0 + 1 + 1
        // n == 0 이면 0 반환, n == 1 또는 2 이면 1 반환
        // a = T0, b = T1, c = T2 로 시작 (a=0, b=1, c=1)
        // i = 3 부터 n 까지 반복:
        //     next = a + b + c
        //     a = b
        //     b = c
        //     c = next
        // c 반환
        if (n == 0) {
            return 0;
        }

        if (n == 1 || n == 2) {
            return 1;
        }

        int a = 0, b = 1, c = 1, next = 0;
        for (int i = 3; i <= n; i++) {
            next = a + b + c;
            a = b;
            b = c;
            c = next;
        }

        return c;
    }
}
