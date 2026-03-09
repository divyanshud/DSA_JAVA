package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class CourseSchedule2 {
    private ArrayList<ArrayList<Integer>> createGraph(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>(V);
        for(int i=0;i<V;i++) {
            graph.add(new ArrayList<>());
        }
        for(int [] edge : edges) {
            graph.get(edge[1]).add(edge[0]);
        }
        return graph;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> graph = this.createGraph(numCourses, prerequisites);
        int[] order = new int[numCourses];
        int []inorder = new int[numCourses];
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++) {
            for (int outV : graph.get(i)) {
                inorder[outV]++;
            }
        }

        for(int i=0;i<numCourses;i++) {
            if (inorder[i] == 0) {
                q.add(i);
            }
        }
        int count=0;
        while (!q.isEmpty()) {
            int vertex = q.poll();
            order[count++]=vertex;
            for (int outV : graph.get(vertex)) {
                inorder[outV]--;
                if (inorder[outV] == 0) {
                    q.add(outV);
                }
            }
        }
        if (count != numCourses){
            return new int[0];
        }
        return order;
    }
    public static void main(String[] args) {
        CourseSchedule2 courseSchedule2 = new CourseSchedule2();
        System.out.println(Arrays.toString(courseSchedule2.findOrder(2, new int[][]{{1, 0}})));
        System.out.println(Arrays.toString(courseSchedule2.findOrder(2, new int[][]{{1, 0}, {0, 1}})));
        System.out.println(Arrays.toString(courseSchedule2.findOrder(4, new int[][]{{1, 0}, {2, 1}, {3, 2}})));
    }
}
