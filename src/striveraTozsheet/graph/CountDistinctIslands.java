package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

// https://leetcode.com/problems/number-of-distinct-islands/
// https://www.geeksforgeeks.org/problems/number-of-distinct-islands/0
public class CountDistinctIslands {

    int [][]directions = {{-1,0}, {1,0}, {0,-1}, {0,1}};


    public int countDistinctIslands(int[][] grid) {
        int  count = 0, rows = grid.length, columns = grid[0].length;
        boolean[][] visited = new boolean[rows][columns];
        HashSet<ArrayList<Pair>> islandCells = new HashSet<>();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                visited[i][j] = false;
            }
        }

        Queue<Pair> queue = new LinkedList<>();
        // Iterate through the grid and perform BFS for each unvisited land cell
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                ArrayList<Pair> currentIslandCells = new ArrayList<>();
                if (grid[i][j] == 1 && !visited[i][j]) {
                    queue.add(new Pair(i,j));
                    visited[i][j] = true;
                    currentIslandCells.add(new Pair(0,0));

                    while(!queue.isEmpty()) {
                        Pair p = queue.poll();
                        // Check all 4 directions
                        for( int []d: directions) {
                            int newX = d[0] + p.first;
                            int newY = d[1] + p.second;
                            if (newX >= 0 && newX < rows && newY >= 0 && newY < columns
                                    && grid[newX][newY] == 1 && !visited[newX][newY]) {
                                visited[newX][newY] = true;
                                queue.add(new Pair(newX, newY));
                                currentIslandCells.add(new Pair(newX-i, newY-j));
                            }
                        }
                    }
                    islandCells.add(currentIslandCells);
                }
            }
        }

        return islandCells.size();
    }
    public static void main(String[] args) {
        int [][] grid = {
                {1,1,0,0,0},
                {1,1,0,0,0},
                {0,0,0,1,1},
                {0,0,0,1,1}};

        int [][] grid2 = {
                {1,1,0,1,1},
                {1,0,0,0,0},
                {0,0,0,0,1},
                {1,1,0,1,1}};

        CountDistinctIslands countDistinctIslands = new CountDistinctIslands();
        int result = countDistinctIslands.countDistinctIslands(grid);
        System.out.println(result);
        int result2 = countDistinctIslands.countDistinctIslands(grid2);
        System.out.println(result2);

    }
}
