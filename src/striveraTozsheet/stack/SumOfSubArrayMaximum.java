package striveraTozsheet.stack;

import java.util.Stack;

public class SumOfSubArrayMaximum {
    public static int[] nge(int[] arr) {
        int []nse = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]<=arr[i]) st.pop();
            nse[i]=st.isEmpty()? arr.length: st.peek();
            st.push(i);
        }
        return nse;
    }

    public static int[] previousGreaterOrEqualElement(int[] arr) {
        int []pgee = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[st.peek()]<arr[i]) st.pop();
            pgee[i]= st.isEmpty()? -1: st.peek();
            st.push(i);
        }
        return pgee;
    }


    public static Long sumOfMinSubArr(int[] arr) {
        long total = 0;
        int modulo = (int) 1e9 +7;
        int [] pge = previousGreaterOrEqualElement(arr);
        int [] nge = nge(arr);
        for(int i=0;i<arr.length;i++){
            long currentCount = (long)((
                    (((i - pge[i])*(nge[i]-i)) % modulo) *arr[i])%modulo);
            total = (((total%modulo)+currentCount)%modulo);
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println((sumOfMinSubArr(new int[]{1, 4,3,2})));
    }
}
