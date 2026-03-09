package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;

//https://www.geeksforgeeks.org/problems/eventual-safe-states/0
//https://leetcode.com/problems/find-eventual-safe-states/description/
public class EventualSafeStateDFS {
    public boolean dfs(int[][] graph, boolean [] visited, boolean [] pathVisited, int vertex) {
        visited[vertex] = true;
        pathVisited[vertex] = true;
        for (int adjacentVertex : graph[vertex]) {
            if (!visited[adjacentVertex]) {
                if (this.dfs(graph, visited, pathVisited, adjacentVertex)) {
                    return true;
                }
            } else if (pathVisited[adjacentVertex]) {
                return true;
            }
        }
        pathVisited[vertex] = false;
        return false;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {
        TreeSet<Integer> safeNodes = new TreeSet<>();

        for (int i=0;i<graph.length;i++) {
            boolean []visited = new boolean[graph.length];
            boolean []pathVisited = new boolean[graph.length];
            Arrays.fill(visited, false);
            Arrays.fill(pathVisited, false);
            if (!visited[i]) {
                boolean result = this.dfs(graph,visited,pathVisited,i);
                if (!result) {
                    safeNodes.add(i);
                }
            }
        }
        return new ArrayList<>(safeNodes);

    }
    public static void main(String[] args) {
        int[][] graph = {{1,2},{2,3},{5},{0},{5},{},{}};
        EventualSafeStateDFS eventualSafeState = new EventualSafeStateDFS();
        List<Integer> result = eventualSafeState.eventualSafeNodes(graph);
        for (int i : result) {
            System.out.print(i + " ");
        }
    }
}
