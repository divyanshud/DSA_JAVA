package striveraTozsheet.graph;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

// Any graph that can be colored with two colors such that no two adjacent vertices share the same color is called a bipartite graph.
// In other words, a bipartite graph is a graph whose vertices can be divided into two disjoint sets such that every edge connects a vertex from one set to a vertex from the other set.
// Bipartite graphs are also known as bigraphs or bicolored graphs. They have various applications in computer science, including in scheduling problems, matching problems, and network flow problems.

// https://leetcode.com/problems/is-graph-bipartite/
public class BipartiteGraphDFS {
    // [][] graph is an adjacency list representation of the graph, where graph[i] contains a list of all vertices adjacent to vertex i.
    public boolean isBipartite(int[][] graph) {
        Stack<Integer> s = new Stack<>();
        int [] colors = new int[graph.length];
        Arrays.fill(colors,-1);
        for(int i=0;i<graph.length;i++) {
            if (colors[i] == -1) {
                s.push(i);
                colors[i] = 0;
                while (!s.isEmpty()) {
                    int vertex = s.pop();
                    for (int adjacentVertex : graph[vertex]) {
                        if (colors[adjacentVertex] == -1) {
                            colors[adjacentVertex] = 1 - colors[vertex];
                            s.add(adjacentVertex);
                        } else if (colors[adjacentVertex] == colors[vertex]) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int [][]graph = {{1,2,3},{0,2},{0,1,3},{0,2}};
        int [][]graph2 = {{1,3},{0,2},{1,3},{0,2}};
        BipartiteGraphDFS bipartiteGraph = new BipartiteGraphDFS();
        boolean result = bipartiteGraph.isBipartite(graph);
        System.out.println(result);
        System.out.println(bipartiteGraph.isBipartite(graph2));
    }
}
