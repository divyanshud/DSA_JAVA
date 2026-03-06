package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.Arrays;

public class AdjacencyListRepresentation {
    private int v;
    private int e;
    private ArrayList<Integer>[]adjList;
    private boolean isDirected;

    public int getTotalVertices() {
        return this.v;
    }
    public AdjacencyListRepresentation(int v, boolean isDirected) {
        this.v = v;
        this.e = 0;
        this.isDirected = isDirected;
        this.adjList = new ArrayList[v];
        for (int i = 0; i < v; i++) {
            adjList[i] = new ArrayList<>();
        }
    }

    public boolean addEdge(int u, int v) {
        if (u > this.v || v> this.v || u <= 0 || v <= 0) {
            System.out.println("Invalid vertex number");
            return false;
        }
        adjList[u-1].add(v);
        if(!isDirected) {
            adjList[v-1].add(u);
        }
        this.e++;
        return true;
    }

    public ArrayList<Integer> getNeighbors(int u) {
        if (u > this.v || u <= 0) {
            System.out.println("Invalid vertex number");
            return null;
        }
        return adjList[u-1];
    }

    public void printGraph() {
        for (int i = 0; i < v; i++) {
            System.out.print((i+1) + ": ");
            for (Integer neighbor : adjList[i]) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }


    public static void main(String []args) {
        int v = 5;
        int e = 2;
        boolean isDirected = false;
        ArrayList<Integer>[]edges = new ArrayList[e];
        edges[0] = new ArrayList<>(Arrays.asList(1, 2));
        edges[1] = new ArrayList<>(Arrays.asList(2, 3));
        AdjacencyListRepresentation graph = new AdjacencyListRepresentation(v, isDirected);
        for (ArrayList<Integer> edge : edges) {
            int v1 = edge.get(0);
            int v2 = edge.get(1);
            boolean isEdgeAdded = graph.addEdge(v1, v2);
            System.out.println("Edge added: " + isEdgeAdded + " between " + v1 + " and " + v2);
        }

        graph.printGraph();
        System.out.println(graph.e);
    }
}
