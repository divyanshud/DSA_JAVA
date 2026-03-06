package striveraTozsheet.graph;

import java.util.LinkedList;
import java.util.Queue;

// https://leetcode.com/problems/map-of-highest-peak/
// Similar to NearestCellHaving1, we can use multi source bfs to solve this problem. We will start from all the water cells and then we will visit all the land cells and update their height as we visit them. The height of a land cell will be the height of the water cell + 1. We will continue this process until we have visited all the land cells. Finally, we will return the visited array which will contain the height of each cell.
// Similar to ZeroOneMatrix, we can also use a single source bfs to solve this problem. We will start from any land cell and then we will visit all the water cells and update their height as we visit them. The height of a water cell will be the height of the land cell + 1. We will continue this process until we have visited all the water cells. Finally, we will return the visited array which will contain the height of each cell.
public class HighestPeak {
    final int[][]directions = {{-1,0},{0,1},{1,0},{0,-1}};
    public int[][] highestPeak(int[][] isWater) {
        int m = isWater.length;
        int n = isWater[0].length;
        int [][] visited = new int[m][n];
        Queue<PairWithTime> q = new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if (isWater[i][j] == 1){
                    visited[i][j] = 0;
                    q.add(new PairWithTime(i,j,0));
                } else {
                    visited[i][j] = -1;
                }
            }
        }

        while(!q.isEmpty()){
            PairWithTime pair = q.poll();
            int x = pair.first;
            int y = pair.second;
            int t = pair.time;
            for(int [] dir : directions){
                int newX = x + dir[0];
                int newY = y + dir[1];
                if(newX >= 0 && newX < m && newY >= 0 && newY < n && isWater[newX][newY] == 0 && visited[newX][newY] == -1){
                    visited[newX][newY] = t + 1;
                    q.add(new PairWithTime(newX,newY,t+1));
                }
            }
        }
        return visited;
    }

        public static void main(String[] args) {
            int [][] grid = {{0,0,1},{1,0,0},{0,0,0}};
            HighestPeak highestPeak = new HighestPeak();
            int [][] result = highestPeak.highestPeak(grid);
            System.out.println("Result for grid:");
            for (int [] row : result) {
                for (int cell : row) {
                    System.out.print(cell + " ");
                }
                System.out.println();
            }
        }
}
