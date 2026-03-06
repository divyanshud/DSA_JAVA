package striveraTozsheet.graph;

import java.util.LinkedList;
import java.util.Queue;

// https://leetcode.com/problems/flood-fill/
public class FloodFill {
    private int [][]directions = {{-1,0},{0,1},{1,0},{0,-1}};


    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        Queue<Pair> queue = new LinkedList<>();
        int [][] newImage = new int[image.length][image[0].length];
        // copy the original image to newImage
        for (int i = 0; i < image.length; i++) {
            for (int j = 0; j < image[0].length; j++) {
                newImage[i][j] = image[i][j];
            }
        }

        queue.add(new Pair(sr, sc));
        newImage[sr][sc] = color;
        while (!queue.isEmpty()) {
            Pair p = queue.poll();
            newImage[p.first][p.second] = color;
            for (int[] d : directions) {
                int newX = d[0] + p.first;
                int newY = d[1] + p.second;
                if (newX >= 0 && newX < image.length && newY >= 0 && newY < image[0].length
                        && image[newX][newY] == image[sr][sc] && newImage[newX][newY] != color) {

                    queue.add(new Pair(newX, newY));
                }
            }
        }
        return newImage;
    }

    public static void main(String[] args) {
            int[][] image = {{1,1,1},{1,1,0},{1,0,1}};
            int sr = 1;
            int sc = 1;
            int color = 2;
            FloodFill floodFill = new FloodFill();
            int[][] result = floodFill.floodFill(image, sr, sc, color);
        for (int[] ints : result) {
            for (int j = 0; j < result[0].length; j++) {
                System.out.print(ints[j] + " ");
            }
            System.out.println();
        }
    }
}
