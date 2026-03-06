package striveraTozsheet.learnbasics.array.easy;

import java.util.ArrayList;
import java.util.Arrays;

public class RotateLeftByDegree {
    public ArrayList<Integer> reverseArray(ArrayList<Integer> arr, int start , int end ) {
        if (start==end) {
            return arr;
        }

        int mid = start+ ((end-start+1)/2), i = 0;
        while((start+i)<mid) {
            int temp = arr.get(end-(i)); // front
            arr.set(end-(i),arr.get(i+start)); // back
            arr.set(i+start, temp); // front
            i++;
        }
        return arr;
    }

    public ArrayList<Integer> rotateArrayByDegree(ArrayList<Integer> arr, int d) {
        int size = arr.size();
        d %= size;
        if(d>0) {
            arr = reverseArray(arr,0,d-1); // reverseFirstHalf
            System.out.println("After first half reverse");
            System.out.println(arr.toString());
            System.out.println("After second half reverse");
            arr = reverseArray(arr,d,size-1); // reverseSecondHalf
            System.out.println(arr.toString());
            arr = reverseArray(arr,0,size-1); // reverse whole array
            System.out.println("After full reverse");
            System.out.println(arr.toString());
        }
        return arr;
    }

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList(Arrays.asList(1 ,3, 6, 11, 12, 17));
        System.out.println(arr);
        RotateLeftByDegree rotate = new RotateLeftByDegree();
        ArrayList<Integer> result = rotate.rotateArrayByDegree(arr, 4);
    }
}
