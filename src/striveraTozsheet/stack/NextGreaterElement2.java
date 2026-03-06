package striveraTozsheet.stack;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElement2 {
    // 0,1,2,3,4,5
    // 1,2,1,1,2,1
    public static int[] nextGreaterElements(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int n = nums.length;
        int []nge = new int[n];
        for(int i=2*n-1;i>=0;i--) {
            while(!st.isEmpty() && st.peek()<= nums[i%n]) st.pop();
            if (i<n) {
                nge[i]= st.isEmpty()? -1:st.peek();
            }
            st.push(nums[i%n]);
        }
        return nge;
    }

    public static void main(String[] args) {
        int[]arr =new int[]{1,2,1};
        System.out.println(Arrays.toString(nextGreaterElements(arr)));
    }
}
