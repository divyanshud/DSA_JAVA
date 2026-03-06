package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class DepthFirstSearchIterative {



    public static void dfs(AdjacencyListRepresentation g,  ArrayList<Boolean> visited) {

        for (int i=1; i<= g.getTotalVertices();i++) {
            if (!visited.get(i-1)) {
                Stack stack = new Stack<Integer>();
                ArrayList<Integer> dfsOrder = new ArrayList<>();
                stack.push(i);
                while(!stack.isEmpty()){
                    Integer el = (Integer) stack.pop();
                    visited.set(el-1, true);
                    dfsOrder.add(el);
                    for (Integer neighbor : g.getNeighbors(el)) {
                        if (!visited.get(neighbor - 1)) {
                            stack.push(neighbor);
                        }
                    }
                }
                System.out.println("DFS order starting vertex "+ i+ "is "+ dfsOrder);
            }
        }
    }

    public static void main(String[] args) {
        int v = 8;
        int e = 6;
        boolean isDirected = false;
        ArrayList<Integer>[]edges = new ArrayList[e];
        edges[0] = new ArrayList<>(Arrays.asList(1, 2));
        edges[1] = new ArrayList<>(Arrays.asList(2, 3));
        edges[2] = new ArrayList<>(Arrays.asList(4, 5));
        edges[3] = new ArrayList<>(Arrays.asList(5, 6));
        edges[4] = new ArrayList<>(Arrays.asList(6,2));
        edges[5] = new ArrayList<>(Arrays.asList(7,8));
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

       dfs(graph,visited);

        graph.printGraph();
    }
}
