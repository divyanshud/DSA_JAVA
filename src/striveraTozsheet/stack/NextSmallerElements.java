package striveraTozsheet.stack;

import java.util.Arrays;
import java.util.Stack;

public class NextSmallerElements {
    public static int[] count_NSEs(int N, int[] arr) {
        int []nse = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=N-1;i>=0;i--){
                while(!st.isEmpty() && st.peek()>=arr[i]) st.pop();
                nse[i]=st.isEmpty()? -1: st.peek();
                st.push(arr[i]);
        }
        return nse;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(count_NSEs(8, new int[]{3, 4, 2, 7, 5, 8, 10, 6})));
    }
}
