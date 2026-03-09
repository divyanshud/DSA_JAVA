package striveraTozsheet.graph;


//https://leetcode.com/problems/island-perimeter/description/
public class IslandPerimeter {
    public int islandPerimeter(int[][] grid) {
        int count =0;
        for(int i=0;i<grid.length;i++) {
            for(int j=0;j<grid[0].length;j++) {
                if (grid[i][j]== 1) {
                    count += 4;
                    if (i>0 && grid[i-1][j]==1) count-=2;
                    if (j>0 && grid[i][j-1]==1) count-=2;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int [][] grid = {{0,1,0,0},{1,1,1,0},{0,1,0,0},{1,1,0,0}};
        IslandPerimeter islandPerimeter = new IslandPerimeter();
        int result = islandPerimeter.islandPerimeter(grid);
        System.out.println(result);
    }
}
