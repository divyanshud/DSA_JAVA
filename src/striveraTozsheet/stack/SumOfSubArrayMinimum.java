package striveraTozsheet.stack;

import java.util.Stack;

public class SumOfSubArrayMinimum {

    public static int[] nse(int[] arr) {
        int []nse = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]) st.pop();
            nse[i]=st.isEmpty()? arr.length: st.peek();
            st.push(i);
        }
        return nse;
    }

    public static int[] previousSmallerOrEqualElement(int[] arr) {
        int []psee = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]) st.pop();
            psee[i]= st.isEmpty()? -1: st.peek();
            st.push(i);
        }
        return psee;
    }


    public static Long sumOfMinSubArr(int[] arr) {
        long total = 0;
        int modulo = (int) 1e9 +7;
        int [] pse = previousSmallerOrEqualElement(arr);
        int [] nse = nse(arr);
        for(int i=0;i<arr.length;i++){
            long currentCount = (long)((
                    (((i - pse[i])*(nse[i]-i)) % modulo) *arr[i])%modulo);
            total = (((total%modulo)+currentCount)%modulo);
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println((sumOfMinSubArr(new int[]{3, 1,2,4})));
    }
}
