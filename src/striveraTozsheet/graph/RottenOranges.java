package striveraTozsheet.graph;

import java.util.LinkedList;
import java.util.Queue;

public class RottenOranges {
    private final int[][] directions = new int[][]{{-1,0}, {1,0}, {0,-1}, {0,1}};
    public int orangesRotting(int[][] grid) {
        int [][]visited = new int[grid.length][grid[0].length];
        Queue<PairWithTime> queue = new LinkedList<>();
        int time = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    queue.add(new PairWithTime(i, j, time));
                    visited[i][j] = 2;
                } else {
                    visited[i][j] = 0;
                }
            }
        }

        while(!queue.isEmpty()) {
            PairWithTime el = queue.poll();
            for (int[] d : directions) {
                int newX = d[0] + el.first;
                int newY = d[1] + el.second;
                if (newX >= 0 && newX < grid.length && newY >= 0 && newY < grid[0].length
                        && grid[newX][newY] == 1 && visited[newX][newY] != 2) {
                    visited[newX][newY] = 2;
                    queue.add(new PairWithTime(newX, newY, el.time+1));
                }
            }
            time = Math.max(time, el.time);
        }

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1 && visited[i][j] != 2) {
                    return -1;
                }
            }
        }
        return time;
    }

    public static void main(String[] args) {
        int [][] grid = {{2,1,1},{0,1,1},{1,0,1}};
        int [][] grid2 = {{2,1,1},{1,1,0},{0,1,1}};
        int [][] grid3 = {{0,2}};
        RottenOranges rottenOranges = new RottenOranges();
        int result = rottenOranges.orangesRotting(grid);
        System.out.println(result);
        int result1 = rottenOranges.orangesRotting(grid2);
        System.out.println(result1);
        int result2 = rottenOranges.orangesRotting(grid3);
        System.out.println(result2);
    }
}
