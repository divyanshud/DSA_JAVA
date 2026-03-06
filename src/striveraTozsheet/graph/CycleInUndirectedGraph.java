package striveraTozsheet.graph;

import java.util.*;

// https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1
public class CycleInUndirectedGraph {

    public boolean isCycle(int V, int[][] edges) {
        Boolean[] visited = new Boolean[V];
        Arrays.fill(visited, false);

        HashMap<Integer, TreeSet<Integer>> map = new HashMap<>();
        for(int i = 0; i < V; i++) {
            map.put(i, new TreeSet<>());
        }
        // create adjacency list
        for (int[] connection : edges) {
            int v1 = connection[0];
            int v2 = connection[1];
            map.get(v1).add(v2);
            map.get(v2).add(v1);
        }

        for (int vertex = 0; vertex < V; vertex++) {
            Queue<Pair> queue = new LinkedList<>();
            if (!visited[vertex]) {
                queue.add(new Pair(vertex, -1));
                visited[vertex] = true;
                while (!queue.isEmpty()) {
                    Pair el = queue.poll();
                    for (Integer neighbor : map.get(el.first)) {
                        if (!visited[neighbor]) {
                            queue.add(new Pair(neighbor, el.first));
                            visited[neighbor] = true;
                        } else if (neighbor != el.second) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int V = 4;
        int [][]edges =  {{0, 1}, {0, 2}, {1, 2}, {2, 3}};
        int [][]edges2 = {{0,1},{1,2}};
        int [][]edges3 = {{1,2},{2,3}};
        CycleInUndirectedGraph cycleInUndirectedGraph = new CycleInUndirectedGraph();
        System.out.println(cycleInUndirectedGraph.isCycle(V, edges));
        System.out.println(cycleInUndirectedGraph.isCycle(3, edges2));
        System.out.println(cycleInUndirectedGraph.isCycle(4, edges3));
    }
}
