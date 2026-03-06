package striveraTozsheet.graph;

import java.util.HashSet;
import java.util.Stack;

//https://www.geeksforgeeks.org/problems/replace-os-with-xs0052/1
//https://leetcode.com/problems/surrounded-regions/description/
public class ReplaceOwithX {
    private final int[][]directions = {{-1,0},{0,1},{1,0},{0,-1}};


    public void fill(char[][] grid) {
        HashSet<Pair> set = new HashSet<>();

        int[] rowIndexes = {0, grid.length-1};
        int[] colIndexes = {0, grid[0].length-1};
        Stack<Pair> st = new Stack<>();
        for(int rowIdx : rowIndexes){
            for(int colIdx=0;colIdx<grid[0].length;colIdx++){
                if (grid[rowIdx][colIdx] == 'O'){
                    st.push(new Pair(rowIdx, colIdx));
                    set.add(new Pair(rowIdx, colIdx));
                    while(!st.isEmpty()){
                        Pair pair = st.pop();
                        int x = pair.first;
                        int y = pair.second;
                        for(int [] dir : directions){
                            int newX = x + dir[0];
                            int newY = y + dir[1];
                            if(newX >= 0 && newX < grid.length && newY >= 0 && newY < grid[0].length && grid[newX][newY] == 'O' && !set.contains(new Pair(newX, newY))){
                                st.push(new Pair(newX, newY));
                                set.add(new Pair(newX, newY));
                            }
                        }
                    }
                }
            }
        }

        for(int colIdx : colIndexes){
            for(int rowIdx=0;rowIdx<grid.length;rowIdx++){
                if (grid[rowIdx][colIdx] == 'O'){
                    st.push(new Pair(rowIdx, colIdx));
                    set.add(new Pair(rowIdx, colIdx));
                    while(!st.isEmpty()){
                        Pair pair = st.pop();
                        int x = pair.first;
                        int y = pair.second;
                        for(int [] dir : directions){
                            int newX = x + dir[0];
                            int newY = y + dir[1];
                            if(newX >= 0 && newX < grid.length && newY >= 0 && newY < grid[0].length && grid[newX][newY] == 'O' && !set.contains(new Pair(newX, newY))){
                                st.push(new Pair(newX, newY));
                                set.add(new Pair(newX, newY));
                            }
                        }
                    }
                }
            }
        }


        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if (grid[i][j] == 'O' && !set.contains(new Pair(i, j))){
                    grid[i][j] = 'X';
                }
            }
        }
    }

    public static void main(String[] args) {
        char [][] grid =  {
                {'X', 'X', 'X', 'X'},
                {'X', 'O', 'X', 'X'},
                {'X', 'O', 'O', 'X'},
                {'X', 'O', 'X', 'X'},
                {'X', 'X', 'O', 'O'},
        };
        char [][] grid2 =  {
                {'X','X','X', 'X'},
                {'X','O','X', 'X'},
                {'X','O','O', 'X'},
                {'X','O','X', 'X'},
                {'X','X','O', 'O'},
        };
        ReplaceOwithX replaceOwithX = new ReplaceOwithX();
        replaceOwithX.fill(grid2);
        System.out.println("Result for grid:");
        for (char [] row : grid) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
}
