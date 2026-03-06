package striveraTozsheet.graph;

import java.util.LinkedList;
import java.util.Queue;

//https://leetcode.com/problems/number-of-islands/
public class NumberOfIslands {
    int [][]directions = {{-1,0}, {1,0}, {0,-1}, {0,1}};


    public int numIslands(char[][] grid) {
        int count = 0,  rows = grid.length, columns = grid[0].length;
        boolean[][] visited = new boolean[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                visited[i][j] = false;
            }
        }

        Queue<Pair> queue = new LinkedList<>();
        // Iterate through the grid and perform BFS for each unvisited land cell
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    queue.add(new Pair(i,j));
                    visited[i][j] = true;
                    while(!queue.isEmpty()) {
                        Pair p = queue.poll();
                        // Check all 4 directions
                        for( int []d: directions) {
                            int newX = d[0] + p.first;
                            int newY = d[1] + p.second;
                            if (newX >= 0 && newX < rows && newY >= 0 && newY < columns
                                    && grid[newX][newY] == '1' && !visited[newX][newY]) {
                                visited[newX][newY] = true;
                                queue.add(new Pair(newX, newY));
                            }
                        }
                    }
                    count++;
                }
            }
        }

    return count;
    }

    public static void main(String[] args) {
        char[][] grid ={
                {'1','1','1','1','0'},
                {'1','1','0','1','0'},
                {'1','1','0','0','0'},
                {'0','0','0','0','0'}
        };

        char [][] grid2 = {
                {'1','1','0','0','0'},
                {'1','1','0','0','0'},
                {'0','0','1','0','0'},
                {'0','0','0','1','1'}
        };
        NumberOfIslands n = new NumberOfIslands();
        System.out.println(n.numIslands(grid));
        System.out.println(n.numIslands(grid2));
    }
}
