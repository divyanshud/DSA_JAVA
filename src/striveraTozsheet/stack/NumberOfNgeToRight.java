package striveraTozsheet.stack;

import java.util.Arrays;
import java.util.Stack;

public class NumberOfNgeToRight {
    public static int[] count_NGEs(int N, int arr[], int queries, int[] indices) {

        int []nge = new int[indices.length];
        for(int i=0;i<queries;i++) {
            Stack<Integer> st = new Stack<>();
            for(int j=N-1;j>indices[i];j--){
               if(arr[j]>arr[indices[i]]) st.push(arr[j]);
            }
            nge[i]=st.size();
        }
        return nge;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(count_NGEs(8, new int[]{3, 4, 2, 7, 5, 8, 10, 6}, 2,new int[]{0,5})));
    }
}
