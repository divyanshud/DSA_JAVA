package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

//https://www.geeksforgeeks.org/problems/distance-of-nearest-cell-having-1-1587115620/1
public class NearestCellHaving1 {
    final int[][]directions = {{-1,0},{0,1},{1,0},{0,-1}};
    public ArrayList<ArrayList<Integer>> nearest(int[][] grid) {
        ArrayList<ArrayList<Integer>> visited = new ArrayList<>();
        Queue<PairWithTime> q = new LinkedList<>();
        for(int i=0;i<grid.length;i++){
            ArrayList<Integer> row = new ArrayList<>();
            for(int j=0;j<grid[0].length;j++){
                row.add((grid[i][j] == 1)?0 : -1);
                if (grid[i][j] == 1){
                    q.add(new PairWithTime(i,j,0));
                }
            }
            visited.add(row);
        }

        while(!q.isEmpty()){
            PairWithTime pair = q.poll();
            int x = pair.first;
            int y = pair.second;
            int t = pair.time;
            for(int [] dir : directions){
                int newX = x + dir[0];
                int newY = y + dir[1];
                if(newX >= 0 && newX < grid.length && newY >= 0 && newY < grid[0].length && grid[newX][newY] == 0 && visited.get(newX).get(newY) == -1){
                    visited.get(newX).set(newY, t + 1);
                    q.add(new PairWithTime(newX,newY,t+1));
                }
            }
        }
        return visited;

    }

    public static void main(String[] args) {
        int [][] grid = {{0,0,0},{0,1,0},{1,0,1}};
        int [][] grid2 = {{0, 1, 1, 0},{1 ,1 ,0 ,0},{0, 0, 1, 1}};
        NearestCellHaving1 nearestCellHaving1 = new NearestCellHaving1();
         ArrayList<ArrayList<Integer>> result = nearestCellHaving1.nearest(grid);
         ArrayList<ArrayList<Integer>> result2 = nearestCellHaving1.nearest(grid2);
         System.out.println("Result for grid 1:");
         for (ArrayList<Integer> row : result) {
             for (Integer cell : row) {
                 System.out.print(cell + " ");
             }
             System.out.println();
         }
            System.out.println("Result for grid 2:");
            for (ArrayList<Integer> row : result2) {
                for (Integer cell : row) {
                    System.out.print(cell + " ");
                }
                System.out.println();
            }
    }
}
