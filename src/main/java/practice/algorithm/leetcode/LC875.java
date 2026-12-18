package practice.algorithm.leetcode;

import java.util.Arrays;

// https://leetcode.com/problems/koko-eating-bananas/
public class LC875 {

    public int minEatingSpeed(int[] piles, int h) {
        int hi = Arrays.stream(piles).max().getAsInt();
        int lo = 1;
        int mid = 0;
        long total = 0;
        while (lo < hi) {
            mid = (hi + lo) / 2;
            total = totalHours(piles, mid);
            if (total <= h) {
                hi = mid;
                continue;
            }

            lo = mid + 1;
        }

        return hi;
    }

    private long totalHours(int[] piles, int k) {
        long total = 0;
        int length = piles.length;
        for (int i = 0; i < length; i++) {
            total += (piles[i] + k - 1) / k;
        }

        return total;
    }
}
