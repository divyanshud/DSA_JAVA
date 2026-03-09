package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

//https://www.geeksforgeeks.org/problems/shortest-path-in-undirected-graph/1
public class ShortestPathInDAG {

    private ArrayList<ArrayList<Pair>> createGraph(int V, int[][] edges) {
        ArrayList<ArrayList<Pair>> graph = new ArrayList<>(V);
        for(int i=0;i<V;i++) {
            graph.add(new ArrayList<>());
        }
        for(int [] edge : edges) {
            graph.get(edge[0]).add(new Pair(edge[1],edge[2]));
        }
        return graph;
    }

    private ArrayList<Integer> topoSort(int V, ArrayList<ArrayList<Pair>> graph) {
        ArrayList<Integer> result = new ArrayList<>(V);
        int[] inDegree = new int[V];
        for (int i = 0; i < V; i++) {
            for (Pair outV : graph.get(i)) {
                inDegree[outV.first]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (inDegree[i] == 0) {
                q.add(i);
            }
        }
        while (!q.isEmpty()) {
            int vertex = q.poll();
            result.add(vertex);
            for (Pair outV : graph.get(vertex)) {
                inDegree[outV.first]--;
                if (inDegree[outV.first] == 0) {
                    q.add(outV.first);
                }
            }
        }
        return result;
    }

    public int[] shortestPath(int V, int E, int[][] edges) {
        int[] cost = new int[V];
        Arrays.fill(cost, Integer.MAX_VALUE);
        cost[0] = 0;
        // Create graph representation using adjacency list
        ArrayList<ArrayList<Pair>> graph = this.createGraph(V,edges);
        // Get the topological order of the vertices
        ArrayList<Integer> topoOrder = this.topoSort(V, graph);

        // Traverse the vertices in topological order and update the cost of the adjacent vertices
        for(int i=0;i<V;i++) {
           int vertex0 = topoOrder.get(i);
           for (Pair outV : graph.get(vertex0)) {
               // If cost of vertex0 is not Integer.MAX_VALUE, then we can update the cost of outV.first vertex using the cost of vertex0 and the weight of the edge from vertex0 to outV.first
               // If cost of vertex0 is Integer.MAX_VALUE, it means that vertex0 is not reachable from source vertex 0, so we cannot update the cost of outV.first vertex using the cost of vertex0 and the weight of the edge from vertex0 to outV.first
               if (cost[vertex0] != Integer.MAX_VALUE) {
                   cost[outV.first] = Math.min(cost[outV.first], cost[vertex0] + outV.second);
               }
           }
        }
        // If cost is still Integer.MAX_VALUE, it means that vertex is not reachable from source vertex 0, so we can set it to -1
        for (int i=0;i<V;i++) {
            if (cost[i] == Integer.MAX_VALUE) {
                cost[i] = -1;
            }
        }
        return cost;
    }


    public static void main(String[] args) {
        int V = 4, E = 3;
        int[][] edges = {{0,1,2}, {0,2,1},{2,3,1}};


        ShortestPathInDAG shortestPathInDAG = new ShortestPathInDAG();
//        int[] result = shortestPathInDAG.shortestPath(V, E, edges);
//        for (int i : result) {
//            System.out.print(i + " ");
//        }

        int V2=10,E2= 24;
        int [][] edges2 = {
                {0,2,6},
                {0,3,7},
                {0,4,9},
                {0,6,8},
                {0,7,6},
                {1,2,6},
                {1,3,7},
                {1,5,10},
                {1,6,1},
                {1,7,4},
                {2,3,3},
                {2,6,10},
                {2,8,8},
                {2,9,10},
                {3,5,3},
                {3,6,10},
                {3,7,5},
                {5,6,9},
                {5,7,7},
                {6,7,7},
                {6,8,8},
                {6,9,8},
                {7,9,1},
                {8,9,6}
        };

        int []result2 = shortestPathInDAG.shortestPath(V2, E2, edges2);
        for (int i : result2) {
            System.out.print(i + " ");
        }

    }
}
