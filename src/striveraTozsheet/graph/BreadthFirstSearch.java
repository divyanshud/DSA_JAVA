package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class BreadthFirstSearch {

    public static ArrayList<Integer> bfs(AdjacencyListRepresentation g, int start, ArrayList<Boolean> visited) {
        Queue<Integer> queue = new LinkedList<Integer>();
        ArrayList<Integer> bfsOrder = new ArrayList<Integer>();
        queue.add(start);
        visited.set(start-1, true);
        while(!queue.isEmpty()) {
            Integer el = queue.poll();
            bfsOrder.add(el);
            for (Integer neighbor : g.getNeighbors(el)) {
                if (!visited.get(neighbor-1)) {
                    queue.add(neighbor);
                    visited.set(neighbor-1, true);
                }
            }
        }
        return bfsOrder;
    }

    public static void main(String[] args) {
        int v = 6;
        int e = 5;
        boolean isDirected = false;
        ArrayList<Integer>[]edges = new ArrayList[e];
        edges[0] = new ArrayList<>(Arrays.asList(1, 2));
        edges[1] = new ArrayList<>(Arrays.asList(2, 3));
        edges[2] = new ArrayList<>(Arrays.asList(4, 5));
        edges[3] = new ArrayList<>(Arrays.asList(5, 6));
        edges[4] = new ArrayList<>(Arrays.asList(6,2));
        AdjacencyListRepresentation graph = new AdjacencyListRepresentation(v, isDirected);
        for (ArrayList<Integer> edge : edges) {
            int v1 = edge.get(0);
            int v2 = edge.get(1);
            boolean isEdgeAdded = graph.addEdge(v1, v2);
            System.out.println("Edge added: " + isEdgeAdded + " between " + v1 + " and " + v2);
        }
        ArrayList<Boolean> visited = new ArrayList<>();
        for(int i = 0; i < v; i++) {
            visited.add(false);
        }

        for (int i = 1; i <= v; i++) {
            if (!visited.get(i-1)) {
                ArrayList<Integer> bfsOrder = bfs(graph, i, visited);
                System.out.println("BFS starting from vertex " + i + ": " + bfsOrder);
            }
        }

        graph.printGraph();
    }
}
