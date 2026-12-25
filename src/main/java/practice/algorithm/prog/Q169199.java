package practice.algorithm.prog;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

// https://school.programmers.co.kr/learn/courses/30/lessons/169199
public class Q169199 {

  private static final int[] dx = {1, 0, -1, 0};
  private static final int[] dy = {0, -1, 0, 1};

  //장애물을 만나거나 끝지점에 도달해야 도착
  //도착한 경우의 수 중에서 가장 작은 값
  //없으면 -1
  public int solution(String[] board) {
    // 2단계: BFS
    // int[] s = start(board)                          // {x, y}
    // boolean[][] visited = new boolean[board.length][board[0].length()]   // visited[y][x] 순서
    // ArrayDeque<int[]> queue = new ArrayDeque<>()
    // queue.add(new int[]{s[0], s[1], 0})              // {x, y, 이동 횟수}
    // visited[s[1]][s[0]] = true
    // while (!queue.isEmpty())
    //   int[] cur = queue.poll()
    //   cur 칸이 'G'이면 return cur[2]
    //   for (int d = 0; d < 4; d++)
    //     int[] next = slide(board, cur[0], cur[1], d)
    //     next가 이미 방문했으면 continue             // visited[next[1]][next[0]]
    //     next 방문 표시
    //     queue.add(new int[]{next[0], next[1], cur[2] + 1})
    // return -1

    return -1;
  }

  private int[] start(String[] board) {
    int y = 0;
    int[] start = new int[2];
    for (int i = 0; i < board.length; i++) {
      String row = board[i];
      int x = 0;
      for (String el : row.split("")) {
        if ("R".equals(el)) {
          start = new int[] {x, y};
        }
        x++;
      }
      y++;
    }

    return start;
  }

  // 1단계: (x, y)에서 d 방향으로 미끄러져 멈춘 위치 {x, y}를 반환
  private int[] slide(String[] board, int x, int y, int d) {
    while (true) {
      int nx = x + dx[d];
      int ny = y + dy[d];
      if (nx < 0 || nx >= board[0].length() ||
          ny < 0 || ny >= board.length) {
        break;
      }

      if (board[ny].charAt(nx) == 'D') {
        break;
      }

      x = nx;
      y = ny;
    }

    return new int[] {x, y};
  }

  public static void main(String[] args) {
    Q169199 q = new Q169199();
    // 1단계 확인용
    System.out.println(Arrays.toString(q.slide(new String[]{"...D..R", ".D.G...", "....D.D", "D....D.", "..D...."}, 6, 1, 2))); // [2, 1]
    System.out.println(Arrays.toString(q.slide(new String[]{"...D..R", ".D.G...", "....D.D", "D....D.", "..D...."}, 6, 0, 0))); // [6, 0]
    System.out.println(q.solution(new String[]{"...D..R", ".D.G...", "....D.D", "D....D.", "..D...."})); // 7
    System.out.println(q.solution(new String[]{".D.R", "....", ".G..", "...D"})); // -1
  }
}
