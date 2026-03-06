import java.util.*;
import java.util.stream.IntStream;

public class MonotonicStack {

    public int[] previousSmaller(int[] arr){
        int[] result = new int[arr.length];
        Deque<Integer> stack = new LinkedList<>();
        for(int i =0;i<arr.length;i++){
            while(!stack.isEmpty() && (stack.peek()> arr[i])){
                stack.pop();
            }
            if(stack.isEmpty()){
                result[i]=-1;
            } else {
                result[i]=stack.peek();
            }
            stack.push(arr[i]);
        }
        return result;
    }

    public int[] previousGreater(int[] arr){
        int[] result = new int[arr.length];
        Deque<Integer> stack = new LinkedList<>();
        for(int i =0;i<arr.length;i++){
            while(!stack.isEmpty() && (stack.peek()< arr[i])){
                stack.pop();
            }
            if(stack.isEmpty()){
                result[i]=-1;
            } else {
                result[i]=stack.peek();
            }
            stack.push(arr[i]);
        }
        return result;
    }

    public int[] nextSmaller(int[] arr){
        int[] result = new int[arr.length];
        Deque<Integer> stack = new LinkedList<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!stack.isEmpty() && (stack.peek()> arr[i])){
                stack.pop();
            }
            if(stack.isEmpty()){
                result[i]=-1;
            } else {
                result[i]=stack.peek();
            }
            stack.push(arr[i]);
        }
        return result;
    }

    public int[] nextGreater(int[] arr){
        int[] result = new int[arr.length];
        Deque<Integer> stack = new LinkedList<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!stack.isEmpty() && (stack.peek()< arr[i])){
                stack.pop();
            }
            if(stack.isEmpty()){
                result[i]=-1;
            } else {
                result[i]=stack.peek();
            }
            stack.push(arr[i]);
        }
        return result;
    }

    public int[] nextSmaller1(int[] arr){
        Deque<Integer> st = new LinkedList<>();
        int[] result = new int[arr.length];
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && st.peek() < arr[i]) st.pop();
            result[i] = st.peek();
            st.push(arr[i]);
        }
        return result;
    }

    public static void main(String[] args){
        int[] arr = {3,4,1,10,20};
        MonotonicStack ms = new MonotonicStack();
        System.out.println(Arrays.toString(ms.previousSmaller(arr)));
        System.out.println(Arrays.toString(ms.previousGreater(arr)));
        System.out.println(Arrays.toString(ms.nextSmaller(arr)));
        System.out.println(Arrays.toString(ms.nextSmaller1(arr)));
        System.out.println(Arrays.toString(ms.nextGreater(arr)));

    }
}
