package striveraTozsheet.graph;

import java.util.LinkedList;
import java.util.Queue;

//https://leetcode.com/problems/shortest-path-in-binary-matrix/
public class ShortestPathInBinaryMatrix {

    final private int [][] directions = {{-1,0},{-1,1},{0,1},{1,1},{1,0},{1,-1},{0,-1},{-1,-1}};

    private boolean isValid(int n, int x, int y) {
        return x>=0 && x<n && y>=0 && y<n;
    }
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n= grid.length;
        int m = grid[0].length;
        if (grid[0][0] == 1 || grid[n-1][m-1] == 1) return -1;
        Queue<PairWithTime> q = new LinkedList<>();
        q.add(new PairWithTime(0,0,0));
        int cost = Integer.MAX_VALUE;
        while(!q.isEmpty()) {
            PairWithTime pair = q.poll();
            int x = pair.first;
            int y = pair.second;
            if (x == n-1 && y == m-1) {
                cost = Math.min(cost, pair.time);
            }
            for(int [] dir : directions) {
                int newX = x + dir[0];
                int newY = y + dir[1];
                if (isValid(grid.length, newX, newY) && grid[newX][newY] == 0) {
                    q.add(new PairWithTime(newX, newY,pair.time+1));
                    grid[newX][newY] = grid[x][y] + 1;
                }
            }
        }
        if (cost == Integer.MAX_VALUE) return -1;
        return cost+1;
    }

    public static void main(String[] args) {
        int [][]grid2 = {{0,1},{1,0}};
        int [][] grid = {{0,0,0},{1,1,0},{1,1,0}};
        ShortestPathInBinaryMatrix shortestPathInBinaryMatrix = new ShortestPathInBinaryMatrix();
        int result = shortestPathInBinaryMatrix.shortestPathBinaryMatrix(grid);
        System.out.println(result);
        System.out.println(shortestPathInBinaryMatrix.shortestPathBinaryMatrix(grid2));
    }
}
