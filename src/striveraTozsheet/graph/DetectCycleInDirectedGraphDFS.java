package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.Arrays;

//https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph
public class DetectCycleInDirectedGraphDFS {

    private boolean dfs(ArrayList<ArrayList<Integer>> graph, boolean [] visited, boolean [] pathVisited, int vertex) {
        visited[vertex] = true;
        pathVisited[vertex] = true;
        for(int adjacentVertex : graph.get(vertex)) {
            if(!visited[adjacentVertex]) {
                if(this.dfs(graph, visited, pathVisited, adjacentVertex)) {
                    return true;
                }
            } else if(pathVisited[adjacentVertex]) {
                return true;
            }
        }
        pathVisited[vertex] = false;
        return false;
    }

    private ArrayList<ArrayList<Integer>> createAdjList(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>(V+1);
        for(int i=0;i<V+1;i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
        }
        return graph;
    }

    public boolean isCyclic(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> g = this.createAdjList(V, edges);
        boolean [] visited = new boolean[V+1];
        boolean [] pathVisited = new boolean[V+1];
        Arrays.fill(visited,false);
        Arrays.fill(pathVisited,false);
        for(int i=0;i<V;i++) {
            // If the vertex is already visited, it means it has been processed and there is no need to check for cycles starting from this vertex again.
            if(visited[i]) continue;
            if(this.dfs(g, visited, pathVisited, i)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        DetectCycleInDirectedGraphDFS detectCycleInDirectedGraphDFS = new DetectCycleInDirectedGraphDFS();
        int V = 10;
        int [][]edges = {{1,2}, {2,3}, {3,4}, {4,5}, {5,6}, {3,7},{7,5},{8,2},{8,9},{9,10},{10,8}};
        boolean result = detectCycleInDirectedGraphDFS.isCyclic(V, edges);
        System.out.println(result);
    }
}
