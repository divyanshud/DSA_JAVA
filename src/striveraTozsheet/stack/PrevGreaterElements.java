package striveraTozsheet.stack;

import java.util.Arrays;
import java.util.Stack;

public class PrevGreaterElements {
    public static int[] count_NSEs(int N, int[] arr) {
        int []pge = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<N;i++){
            while(!st.isEmpty() && st.peek()<=arr[i]) st.pop();
            pge[i]=st.isEmpty()? -1: st.peek();
            st.push(arr[i]);
        }
        return pge;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(count_NSEs(8, new int[]{3, 4, 2, 7, 5, 8, 10, 6})));
    }
}
