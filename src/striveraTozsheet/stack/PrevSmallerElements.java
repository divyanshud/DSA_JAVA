package striveraTozsheet.stack;

import java.util.Arrays;
import java.util.Stack;

public class PrevSmallerElements {
    public static int[] count_PSEs(int N, int[] arr) {
        int []pse = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<N;i++){
            while(!st.isEmpty() && st.peek()>=arr[i]) st.pop();
            pse[i]=st.isEmpty()? -1: st.peek();
            st.push(arr[i]);
        }
        return pse;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(count_PSEs(8, new int[]{3, 4, 2, 7, 5, 8, 10, 6})));
    }
}
