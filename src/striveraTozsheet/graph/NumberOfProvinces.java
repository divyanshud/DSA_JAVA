package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

//https://leetcode.com/problems/number-of-provinces/description/
public class NumberOfProvinces {
    public void bfs(int [][] isConnected, int start, ArrayList<Boolean> visited) {
        Queue<Integer> queue = new LinkedList<>();
        visited.set(start, true);
        queue.add(start-1);
        while (!queue.isEmpty()) {
            Integer el = queue.poll();
            for (int column = 0; column < isConnected.length; column++) {
                // skip for same vertex
                if (el == column) continue;

                Boolean isConnection = isConnected[el][column] == 1;
                if ( isConnection && !visited.get(column+1)) {
                    queue.add(column);
                    visited.set(column+1, true);
                }
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        ArrayList<Boolean> visited = new ArrayList<>(isConnected.length+1);
        // Set visited to false for all vertices
        for (int i = 0; i <= isConnected.length; i++) {
            visited.add(i,false);
        }

        int count = 0;
        for (int i = 1; i <= isConnected.length; i++) {
            if (!visited.get(i)) {
                this.bfs(isConnected, i, visited);
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] isConnected = {{1,1,0},{1,1,0},{0,0,1}};
        int [][] isConnected2 = {{1,0,0,1},{0,1,1,0},{0,1,1,1},{1,0,1,1}};
        NumberOfProvinces numberOfProvinces = new NumberOfProvinces();
        System.out.println(numberOfProvinces.findCircleNum(isConnected2));
    }

}
