package striveraTozsheet.stack;

import java.util.Arrays;
import java.util.Stack;

public class MaximalRectangles {

    private int[][] prefixSum(char[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int [][]prefixSum = new int[rows][cols];

        for(int i = 0; i<cols;i++) {
            int sum=0;
            for(int j=0;j<rows;j++){
                if(matrix[j][i]=='1') {
                    sum+=1;
                } else {
                    sum = 0;
                }
                prefixSum[j][i]=sum;
            }
        }
        return prefixSum;
    }

    private int largestRectangleArea(int[] heights,Stack<Integer> st) {
        st.removeAllElements();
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

    public int maximalRectangle(char[][] matrix) {
        int[][] prefixSum = this.prefixSum(matrix);
        int maxArea = 0;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<matrix.length;i++) {
            maxArea = Math.max(maxArea,this.largestRectangleArea(prefixSum[i],st));
        }
        return maxArea;
    }

    public static void main(String[] args) {
        char [][]arr = new char[][]{
                {'1','0','1','0','0'},
                {'1','0','1','1','1'},
                {'1','1','1','1','1'},
                {'1','0','0','1','0'}
        };
        MaximalRectangles mr = new MaximalRectangles();
        System.out.println(mr.maximalRectangle(arr));
    }
}
