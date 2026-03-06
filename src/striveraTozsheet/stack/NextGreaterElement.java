package striveraTozsheet.stack;

import java.util.Arrays;
import java.util.Stack;

public class NextGreaterElement {

    public static int[] nextGreaterElement(int[] nums) {
        int[] nge = new int[nums.length];
        Stack<Integer> monotonicStack = new Stack<>();
        for(int i=nums.length-1;i>=0;i--) {
            while (!monotonicStack.isEmpty() && (monotonicStack.peek()<= nums[i] )) monotonicStack.pop(); // To remove smaller elements from stack;
            nge[i] = monotonicStack.isEmpty()? -1 : monotonicStack.peek();
            monotonicStack.push(nums[i]);
        }
        return nge;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{4,12,5,3,1,2,5,3,1,2,4,6};
        System.out.println(Arrays.toString(nextGreaterElement(arr)));
    }
}
