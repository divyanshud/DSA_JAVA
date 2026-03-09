package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class TopologicalSortBFS {
    private ArrayList<ArrayList<Integer>> createGraph(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>(V);
        for(int i=0;i<V;i++) {
            graph.add(new ArrayList<>());
        }
        for(int [] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
        }
        return graph;
    }

    public ArrayList<Integer> topoSort(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> graph = this.createGraph(V,edges);
        ArrayList<Integer> result = new ArrayList<>(V);
        int[] inDegree = new int[V];
        for(int i=0;i<V;i++) {
            for(int outV: graph.get(i)) {
                inDegree[outV]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<V;i++) {
            if (inDegree[i] == 0) {
                q.add(i);
            }
        }
        while (!q.isEmpty()){
            int vertex = q.poll();
            result.add(vertex);
            for (int outV: graph.get(vertex)) {
                inDegree[outV]--;
                if (inDegree[outV] == 0) {
                    q.add(outV);
                }
            }
        }


        return result;
    }

    public static void main(String[] args) {
        int [][]graph = new int[][]{{5,0},{4,0},{5,2},{4,1},{2,3},{3,1}};
        int [][]graph2 = new int[][]{{3,0},{1,0},{2,0}};
        int [][]graph3 = new int[][]{{0,1},{1,2},{2,3}};
        TopologicalSortBFS topologicalSortBFS = new TopologicalSortBFS();
        ArrayList<Integer> result = topologicalSortBFS.topoSort(6,graph);
        for (int i : result) {
            System.out.print(i + " ");
        }

        System.out.println();
        ArrayList<Integer> result2 = topologicalSortBFS.topoSort(4,graph2);
        for (int i : result2) {
            System.out.print(i + " ");
        }

        System.out.println();
        ArrayList<Integer> result3 = topologicalSortBFS.topoSort(4,graph3);
        for (int i : result3) {
            System.out.print(i + " ");
        }
    }
}
