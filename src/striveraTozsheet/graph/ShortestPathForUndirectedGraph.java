package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

//https://www.geeksforgeeks.org/problems/shortest-path-in-undirected-graph-having-unit-distance/1
public class ShortestPathForUndirectedGraph {
    private ArrayList<ArrayList<Integer>> createGraph(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i=0;i<V;i++) {
            graph.add(new ArrayList<>());
        }
        for(int [] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        return graph;
    }

    public int[] shortestPath(int V, int[][] edges, int src) {
     int [] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        ArrayList<ArrayList<Integer>> graph = createGraph(V, edges);
        Queue<Integer> q = new LinkedList<>();
        dist[src] = 0;
        q.add(src);
        while (!q.isEmpty()) {
            int node = q.poll();
            for(int neighbour : graph.get(node)) {
                if (dist[node] + 1 < dist[neighbour]) {
                    dist[neighbour] = dist[node] + 1;
                    q.add(neighbour);
                }
            }
        }
        for (int i=0;i<V;i++) {
            if (dist[i] == Integer.MAX_VALUE) dist[i] = -1;
        }
        return dist;
    }
    public static void main(String[] args) {
        int V=9,E=10,src = 0;
        int [][] edges =  {{0, 1}, {0, 3}, {1, 2}, {3, 4}, {4, 5}, {2, 6}, {5, 6}, {6, 7}, {6, 8}, {7, 8}};
        ShortestPathForUndirectedGraph shortestPathForUndirectedGraph = new ShortestPathForUndirectedGraph();
        int [] result = shortestPathForUndirectedGraph.shortestPath(V, edges, src);
        System.out.println(Arrays.toString(result));

    }
}
