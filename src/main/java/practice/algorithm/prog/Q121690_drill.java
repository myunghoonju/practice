package practice.algorithm.prog;

/**
 * [구현 전용 드릴] PCCP 모의고사 2회 4번 - 보물 지도 (121690)
 * https://school.programmers.co.kr/learn/courses/15009/lessons/121690
 *
 * 입력: n(가로), m(세로), hole(함정 좌표 [x, y]). 좌표는 1부터 시작, n·m 최대 1,000 (n ≠ m 가능)
 * 반환: (1,1) → (n,m) 최소 시간. 불가능하면 -1
 * 이동: 한 칸 걷기(시간 1), 두 칸 점프(시간 1, 전체에서 한 번만, 함정이 아닌 칸도 넘을 수 있음)
 *
 * 확정된 설계 (알고리즘 고민 X, 코드로 옮기기만):
 *
 * 1. isHole[x][y]: 함정 칸이면 true
 * 2. BFS 준비: 큐 원소 {x, y, dist, usedJump}, visited[x][y][usedJump], 시작 {1, 1, 0, 0}
 * 3. 꺼낸 칸이 (n,m)이면 dist 반환. 아니면 4방향으로 한 칸 걷기 (usedJump 유지)
 * 4. usedJump가 0이면 4방향으로 두 칸 점프도 시도 (usedJump = 1). 큐가 비면 -1
 *
 * 테스트:
 *  4, 4, {{2,3},{3,3}}                                                  → 5
 *  5, 4, {{1,4},{2,1},{2,2},{2,3},{2,4},{3,3},{4,1},{4,3},{5,3}}        → -1
 *  4, 4, {{4,1}}                                                        → 5
 */
public class Q121690_drill {

  public int solution(int n, int m, int[][] hole) {
    // 1-1. boolean 2차원 배열 isHole 을 만든다. 크기는 [n + 1][m + 1]
    // 1-2. hole 의 원소 h 를 하나씩 꺼내, isHole[h 의 x][h 의 y] 를 true 로 바꾼다

    return -1;
  }
}
