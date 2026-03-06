package striveraTozsheet.stack;

import java.util.Stack;

public class LargestAreaInHistogram {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int maxArea = 0;
        for(int i=0;i<heights.length;i++) {
            while(!st.isEmpty()&& heights[st.peek()]> heights[i]) {
                int element = st.pop();
                int pse = st.isEmpty()? -1: st.peek();
                int area = (i-pse-1)*heights[element];
                maxArea = Math.max(maxArea,area);
            }
            st.push(i);
        }

        while(!st.isEmpty()) {
            int element = st.pop();
            int pse = st.isEmpty()? -1: st.peek();
            int area = (heights.length-pse-1)*heights[element];
            maxArea = Math.max(maxArea,area);
        }

        return maxArea;
    }

    public static void main(String[] args) {
        int []arr = new int[]{2,1,5,6,2,3};
        LargestAreaInHistogram ls = new LargestAreaInHistogram();
        System.out.println(ls.largestRectangleArea(arr));
    }

}
