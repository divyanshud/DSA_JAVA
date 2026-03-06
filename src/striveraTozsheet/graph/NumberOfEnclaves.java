package striveraTozsheet.graph;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class NumberOfEnclaves {
    private final int[][]directions = {{-1,0},{0,1},{1,0},{0,-1}};
    public int numEnclaves(int[][] grid) {
        HashSet<String> set = new HashSet<>();
        Queue<Pair> q = new LinkedList<>();
        int [] rowIndexes = {0, grid.length-1};
        int [] colIndexes = {0, grid[0].length-1};
        for(int rowIdx : rowIndexes) {
            for (int colIdx = 0; colIdx < grid[0].length; colIdx++) {
                if (grid[rowIdx][colIdx] == 1) {
                    q.add(new Pair(rowIdx, colIdx));
                    set.add(rowIdx + "," + colIdx);
                    while (!q.isEmpty()) {
                        Pair pair = q.poll();
                        int x = pair.first;
                        int y = pair.second;
                        for (int[] dir : directions) {
                            int newX = x + dir[0];
                            int newY = y + dir[1];
                            if (newX >= 0 && newX < grid.length && newY >= 0 && newY < grid[0].length && grid[newX][newY] == 1 && !set.contains(newX + "," + newY)) {
                                q.add(new Pair(newX, newY));
                                set.add(newX + "," + newY);
                            }
                        }
                    }
                }
            }
        }

            for(int colIdx : colIndexes){
                for(int rowIdx=0;rowIdx<grid.length;rowIdx++){
                    if (grid[rowIdx][colIdx] == 1){
                        q.add(new Pair(rowIdx, colIdx));
                        set.add(rowIdx + "," + colIdx);
                        while(!q.isEmpty()){
                            Pair pair = q.poll();
                            int x = pair.first;
                            int y = pair.second;
                            for(int [] dir : directions){
                                int newX = x + dir[0];
                                int newY = y + dir[1];
                                if(newX >= 0 && newX < grid.length && newY >= 0 && newY < grid[0].length && grid[newX][newY] == 1 && !set.contains(newX + "," + newY)){
                                    q.add(new Pair(newX, newY));
                                    set.add(newX + "," + newY);
                                }
                            }
                        }
                    }
                }
            }
        int count = 0;
        for(int i=0;i<grid.length;i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1 && !set.contains(i + "," + j)) {
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        NumberOfEnclaves numberOfEnclaves = new NumberOfEnclaves();
        int [][] grid = {{0,0,0,0},{1 ,0 ,1 ,0},{0 ,1 ,1 ,0},{0 ,0 ,0 ,0}};
        System.out.println(numberOfEnclaves.numEnclaves(grid));
    }
}
