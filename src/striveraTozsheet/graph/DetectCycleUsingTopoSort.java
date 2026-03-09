package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

// https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1
public class DetectCycleUsingTopoSort {

    private ArrayList<ArrayList<Integer>> createAdjacencyList(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> adjacencyList = new ArrayList<>(V);
        for (int i=0;i<V;i++) {
            adjacencyList.add(i,new ArrayList<>());
        }
        for (int [] edge : edges) {
            adjacencyList.get(edge[0]).add(edge[1]);
        }
        return adjacencyList;
    }

    public boolean isCyclic(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> graph = this.createAdjacencyList(V,edges);
        int [] indegree = new int[V];
        for (int [] edge : edges) {
            indegree[edge[1]]++;
        }

        Queue<Integer> q = new LinkedList<>();
        // Add all vertices with indegree 0 to the queue
        for (int i=0;i<V;i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        int count = 0;
        while (!q.isEmpty()) {
            int vertex = q.poll();
            count++;
            for (Integer neighbourVertex : graph.get(vertex)) {
                indegree[neighbourVertex]--;
                if (indegree[neighbourVertex] == 0) {
                    q.add(neighbourVertex);
                }
            }
        }

        return count != V;
    }
    public static void main(String[] args) {
        int V = 4;
        int[][] edges= {{0, 1}, {1, 2}, {2, 0}, {2, 3}};
        DetectCycleUsingTopoSort detectCycleUsingTopoSort = new DetectCycleUsingTopoSort();
        boolean result = detectCycleUsingTopoSort.isCyclic(V, edges);
        System.out.println(result);
    }
}
