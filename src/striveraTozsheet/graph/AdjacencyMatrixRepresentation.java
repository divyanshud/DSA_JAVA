package striveraTozsheet.graph;


import java.util.Scanner;

public class AdjacencyMatrixRepresentation {
    private int[][] adjMatrix;
    private boolean isDirected;
    private int e;
    private int v;
    public AdjacencyMatrixRepresentation(int v, boolean isDirected) {
        this.v = v;
        this.adjMatrix = new int[v][v];
        this.isDirected = isDirected;
        this.e=0;
    }

    public boolean addEdge(int u, int v) {
        if (u > this.v || v> this.v) {
            System.out.println("Invalid vertex number");
            return false;
        }
        adjMatrix[u-1][v-1] = 1;
        if(!isDirected) {
            adjMatrix[v-1][u-1] = 1;
        }
        this.e++;
        return true;
    }

    public void printGraph() {
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(adjMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String []args) {
        Scanner sc = new Scanner(System.in);
        int v = 5;
        int e = 2;
        boolean isDirected = true;
        AdjacencyMatrixRepresentation graph = new AdjacencyMatrixRepresentation(v, isDirected);

        while (e-- >0){
            int v1 = sc.nextInt();
            int v2 = sc.nextInt();
            boolean isEdgeAdded = graph.addEdge(v1, v2);
            System.out.println("Edge added: " + isEdgeAdded + " between " + v1 + " and " + v2);
        }

        graph.printGraph();
        System.out.println(graph.e);
    }


}
