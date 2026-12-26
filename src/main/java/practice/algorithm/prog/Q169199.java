package practice.algorithm.prog;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

// https://school.programmers.co.kr/learn/courses/30/lessons/169199
public class Q169199 {

  private static final int[] dRow = {0, -1, 0, 1};
  private static final int[] dCol = {1, 0, -1, 0};

  public int solution(String[] board) {
    int[] begin = start(board);
    boolean[][] visited = new boolean[board.length][board[0].length()];
    Queue<int[]> queue = new LinkedList<>();
    queue.add(new int[] {begin[0], begin[1], 0}); // {행, 열, 이동 횟수}
    visited[begin[0]][begin[1]] = true;
    while (!queue.isEmpty()) {
      int[] current = queue.poll();
      int row = current[0];
      int col = current[1];
      if (board[row].charAt(col) == 'G') {
        return current[2];
      }

      for (int dir = 0; dir < 4; dir++) {
        int[] at = slide(board, row, col, dir);
        if (visited[at[0]][at[1]]) {
          continue;
        }

        visited[at[0]][at[1]] = true;
        queue.add(new int[] {at[0], at[1], current[2] + 1});
      }
    }

    return -1;
  }

  // R의 위치 {행, 열}을 반환
  private int[] start(String[] board) {
    for (int row = 0; row < board.length; row++) {
      for (int col = 0; col < board[0].length(); col++) {
        if (board[row].charAt(col) == 'R') {
          return new int[] {row, col};
        }
      }
    }

    return new int[2];
  }

  // (row, col)에서 d 방향으로 미끄러져 멈춘 위치 {행, 열}을 반환
  private int[] slide(String[] board, int row, int col, int d) {
    while (true) {
      int nextRow = row + dRow[d];
      int nextCol = col + dCol[d];
      if (nextRow < 0 || nextRow >= board.length ||
          nextCol < 0 || nextCol >= board[0].length()) {
        break;
      }

      String value = board[nextRow].split("")[nextCol];
      if (value.equals("D")) {
        break;
      }

      row = nextRow;
      col = nextCol;
    }

    return new int[] {row, col};
  }

  public static void main(String[] args) {
    Q169199 q = new Q169199();
    // 1단계 확인용
    System.out.println(Arrays.toString(q.slide(new String[]{"...D..R", ".D.G...", "....D.D", "D....D.", "..D...."}, 1, 6, 2))); // [1, 2]
    System.out.println(Arrays.toString(q.slide(new String[]{"...D..R", ".D.G...", "....D.D", "D....D.", "..D...."}, 0, 6, 0))); // [0, 6]
    System.out.println(q.solution(new String[]{"...D..R", ".D.G...", "....D.D", "D....D.", "..D...."})); // 7
    System.out.println(q.solution(new String[]{".D.R", "....", ".G..", "...D"})); // -1
  }
}
