package practice.algorithm.leetcode;

import java.util.Arrays;

// https://leetcode.com/problems/successful-pairs-of-spells-and-potions/
public class LC2300 {

    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        // 1. potions 를 오름차순으로 정렬한다
        Arrays.sort(potions);
        // 2. spells 와 길이가 같은 int 배열 answer 를 만든다
        int[] answer = new int[spells.length];
        // 3. spells 의 index i 를 0 부터 spells.length - 1 까지 반복한다
        for (int idx = 0; idx < spells.length; idx++) {
            //    3-1. answer[i] = potions.length - (firstSuccess 가 찾은 위치)
            answer[idx] = potions.length - firstSuccess(potions, spells[idx], success);
        }


        // 4. answer 를 반환한다
        return answer;
    }

    // 첫 번째 성공(✅) potion 의 index 를 반환한다. 없으면 potions.length
    private int firstSuccess(int[] potions, int spell, long success) {
        // 1. low = 0, high = potions.length
        int high = potions.length;
        int low = 0;
        // 2. low < high 인 동안 반복한다
        while (low < high) {
            //    2-1. mid = low 와 high 의 가운데
            int mid = (high + low) / 2;
            //    2-2. product = spell * potions[mid]  (long 으로 계산)
            long product = (long) spell * potions[mid];
            //    2-3. product 가 success 이상이면 high = mid
            if (product >= success) {
                high = mid;
                continue;
            }
            //    2-4. 아니면 low = mid + 1
            low = mid + 1;
        }

        // 3. low 를 반환한다
        return low;
    }
}
