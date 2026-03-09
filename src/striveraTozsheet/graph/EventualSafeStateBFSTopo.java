package striveraTozsheet.graph;

import java.util.*;

public class EventualSafeStateBFSTopo {
    private int[][] reverseGraph(int [][] graph) {
        int [][] reverseGraph = new int[graph.length][];
        for (int i=0;i<graph.length;i++) {
            for (int adjacentVertex : graph[i]) {
                reverseGraph[adjacentVertex] = Arrays.copyOf(reverseGraph[adjacentVertex], reverseGraph[adjacentVertex].length + 1);
                reverseGraph[adjacentVertex][reverseGraph[adjacentVertex].length - 1] = i;
            }
        }
        return reverseGraph;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {
        int [][] reverseGraph = this.reverseGraph(graph);
        TreeSet<Integer> safeNodes = new TreeSet<>();
        int [] indOrder = new int[reverseGraph.length];
        Queue<Integer> q = new LinkedList<>();
        for (int[] ints : reverseGraph) {
            for (int adjacentVertex : ints) {
                indOrder[adjacentVertex]++;
            }
        }
        for (int i=0;i<reverseGraph.length;i++) {
            if (indOrder[i] == 0) {
                q.add(i);
            }
        }


        while (!q.isEmpty()) {
            int vertex = q.poll();
            safeNodes.add(vertex);
            for (int adjacentVertex : reverseGraph[vertex]) {
                indOrder[adjacentVertex]--;
                if (indOrder[adjacentVertex] == 0) {
                    q.add(adjacentVertex);
                }
            }
        }
        return new ArrayList<>(safeNodes);

    }

    public static void main(String[] args) {
        int[][] graph = {{1,2},{2,3},{5},{0},{5},{},{}};
        int[][] graph2 = {{1},{2},{3},{4,5},{6},{6},{7},{},{1,9},{10},{8},{9}};
        EventualSafeStateDFS eventualSafeState = new EventualSafeStateDFS();
        List<Integer> result = eventualSafeState.eventualSafeNodes(graph);
        for (int i : result) {
            System.out.print(i + " ");
        }
        System.out.println();
        List<Integer> result2 = eventualSafeState.eventualSafeNodes(graph2);
        for (int i : result2) {
            System.out.print(i + " ");
        }
    }
}
