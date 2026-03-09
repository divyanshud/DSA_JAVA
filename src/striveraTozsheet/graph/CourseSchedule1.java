package striveraTozsheet.graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

//https://www.geeksforgeeks.org/problems/course-schedule-i/0
//https://www.geeksforgeeks.org/problems/prerequisite-tasks/1
//https://leetcode.com/problems/course-schedule/
public class CourseSchedule1 {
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
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> graph = this.createGraph(numCourses, prerequisites);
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
            count++;
            for (int outV : graph.get(vertex)) {
                inorder[outV]--;
                if (inorder[outV] == 0) {
                    q.add(outV);
                }
            }
        }
        return count == numCourses;
    }

    public static void main(String[] args) {
        CourseSchedule1 courseSchedule1 = new CourseSchedule1();
        System.out.println(courseSchedule1.canFinish(2, new int[][]{{1,0}}));
        System.out.println(courseSchedule1.canFinish(2, new int[][]{{1,0},{0,1}}));
        System.out.println(courseSchedule1.canFinish(4, new int[][]{{1,0},{2,1},{3,2}}));
    }
}
