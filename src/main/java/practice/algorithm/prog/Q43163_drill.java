package practice.algorithm.prog;

import java.util.*;

import static java.util.Arrays.asList;

/**
 * [구현 전용 드릴] 단어 변환 (43163)
 * https://school.programmers.co.kr/learn/courses/30/lessons/43163
 *
 * 입력: begin, target, words (모든 단어 길이 같음, 3~10글자, words 최대 50개)
 * 반환: begin → target 최소 변환 횟수 (한 번에 한 글자만 바꿀 수 있고, words 안의 단어로만 이동). 불가능하면 0
 *
 * 확정된 설계 (이미 맞다고 검증됨 — 알고리즘 고민 X, 코드로 옮기기만):
 *
 * 1. 헬퍼 oneDiff(a, b): 같은 위치의 글자가 다른 개수를 세서, 정확히 1이면 true
 * 2. target이 words에 없으면 return 0
 * 3. BFS: 큐에 begin을 넣고, Map<String, Integer> depth에 begin=0을 기록 (depth에 있으면 = 방문함)
 * 4. 큐가 빌 때까지:
 *    a. cur를 꺼낸다. cur가 target이면 depth[cur]를 반환
 *    b. words의 각 word에 대해: 방문하지 않았고 oneDiff(cur, word)이면
 *       depth[word] = depth[cur] + 1, 큐에 넣는다
 * 5. 큐가 비었으면 return 0
 *
 * 테스트:
 *  "hit", "cog", {"hot","dot","dog","lot","log","cog"} → 4
 *  "hit", "cog", {"hot","dot","dog","lot","log"}       → 0
 */
public class Q43163_drill {

  public int solution(String begin, String target, String[] words) {
    if (!asList(words).contains(target)) {
      return 0;
    }

    Queue<String> queue = new ArrayDeque<>();
    Map<String, Integer> depth = new HashMap<>();
    queue.add(begin);
    depth.put(begin, 0);

    while (!queue.isEmpty()) {
      String current = queue.poll();
      if (current.equals(target)) {
        return depth.get(current);
      }

      // 4-b 워밍업: 여기에 작성
      for (String word : words) {
        if (!depth.containsKey(word)) {
          if (oneDiff(word, current)) {
            depth.put(word, depth.getOrDefault(current, 0) + 1);
            queue.add(word);
          }
        }
      }
    }

    return 0;
  }

  private boolean oneDiff(String a, String b) {
    int diff = 0;
    for (int i = 0; i < a.length(); i++) {
      if (a.charAt(i) != b.charAt(i)) {
        diff++;
      }
    }

    return diff == 1;
  }
}
