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

    private int firstSuccess(int[] potions, int spell, long success) {

        return -1;
    }
}
