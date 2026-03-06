package striveraTozsheet.graph;

import java.util.Queue;

//https://leetcode.com/problems/01-matrix/description/
// Here we need to find the distance of nearest 0 for each cell. We can use multi source bfs to solve this problem. We will start from all the 0 cells and then we will visit all the 1 cells and update their distance as we visit them. The distance of a 1 cell will be the distance of the 0 cell + 1. We will continue this process until we have visited all the 1 cells. Finally, we will return the visited array which will contain the distance of each cell from the nearest 0 cell.
public class ZeroOneMatrix {
    final int[][]directions = {{-1,0},{0,1},{1,0},{0,-1}};
    public int[][] updateMatrix(int[][] mat) {
        int[][] visited = new int[mat.length][mat[0].length];
        Queue<PairWithTime> q = new java.util.LinkedList<>();
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] == 0) {
                    visited[i][j] = 0;
                    q.add(new PairWithTime(i, j, 0));
                } else {
                    visited[i][j] = -1;
                }
            }
        }
            for(PairWithTime p : q) {
                System.out.println("Initial cell ("+p.first+","+p.second+") with distance "+p.time);
            }
            while(!q.isEmpty()){
                PairWithTime pair = q.poll();
                System.out.println(pair.first+","+pair.second+","+pair.time);
                int x = pair.first;
                int y = pair.second;
                int t = pair.time;
                for(int [] dir : directions){
                    int newX = x + dir[0];
                    int newY = y + dir[1];
                    if(newX >= 0 && newX < mat.length && newY >= 0 && newY < mat[0].length && mat[newX][newY] == 1 && visited[newX][newY] == -1){
                        visited[newX][newY] = t + 1;
                        System.out.println("Updating cell ("+newX+","+newY+") to distance "+(t+1));
                        q.add(new PairWithTime(newX,newY,t+1));
                    }
                }
            }
        return visited;
    }

    public static void main(String[] args) {
        int[][] grid1 = {{0,0,0},{0,1,0},{0,0,0}};
        int[][] grid2 = {{0, 0, 0},{0 ,1 ,0},{1, 1, 1}};
        ZeroOneMatrix zeroOneMatrix = new ZeroOneMatrix();
        int [][] result2 = zeroOneMatrix.updateMatrix(grid2);
        System.out.println("Result for grid 2:");
        for (int [] row : result2) {
            for (int cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
}
