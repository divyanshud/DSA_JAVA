package striveraTozsheet.stack;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class NextGreaterElement1 {
    public static int[] nextGreaterElement(int[] nums1,int []nums2) {
        Map<Integer,Integer> mp = new HashMap<>();
        Stack<Integer> monotonicStack = new Stack<>();
        for(int i=nums2.length-1;i>=0;i--) {
            while (!monotonicStack.isEmpty() && (monotonicStack.peek()<= nums2[i] )) monotonicStack.pop(); // To remove smaller elements from stack;
            int greaterNo= monotonicStack.isEmpty()? -1 : monotonicStack.peek();
            mp.put(nums2[i],greaterNo);
            monotonicStack.push(nums2[i]);
        }
        int [] nge=new int[nums1.length];
        for(int x=0;x< nums1.length;x++) {
            nge[x]=mp.get(nums1[x]);
        }
        return nge;
    }

    public static void main(String[] args) {
        int[] nums1 = new int[]{2,4};
        int[] nums2 = new int[]{1,2,3,4};

        System.out.println(Arrays.toString(nextGreaterElement(nums1,nums2)));
    }
}
