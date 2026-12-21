package practice.algorithm.leetcode;

import java.util.Arrays;

// https://leetcode.com/problems/koko-eating-bananas/
public class LC875 {

    public int minEatingSpeed(int[] piles, int h) {
        int high = Arrays.stream(piles).max().getAsInt();
        int low = 1;

        while (low < high) {
            int mid = (high + low) / 2;
            long hours = totalHours(piles, mid);
            if (hours <= h) {
                high = mid;
                continue;
            }

            low = mid + 1;
        }

        return high;
    }

    private long totalHours(int[] piles, int k) {
        long total = 0;
        for (int pile : piles) {
            total += (pile + k - 1) / k;
        }

        return total;
    }
}
