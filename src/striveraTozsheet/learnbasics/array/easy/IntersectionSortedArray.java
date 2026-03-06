package striveraTozsheet.learnbasics.array.easy;

import java.util.ArrayList;
import java.util.Arrays;

public class IntersectionSortedArray {
    public static ArrayList<Integer> findArrayIntersection(ArrayList<Integer> arr1, int n, ArrayList<Integer> arr2, int m){
        if (m==0) { return arr1;}
        if (n==0) { return arr2  ;}

        int i=0,j=0;
        ArrayList<Integer> intersection = new ArrayList<>();
        while(i<n&&j<m) {
            if(arr1.get(i) == arr2.get(j)) {
                intersection.add(arr1.get(i));
                i++;
                j++;
            } else if (arr1.get(i)<arr2.get(j)) {
                i++;
            } else if (arr2.get(j)<arr1.get(i)) {
                j++;
            }
        }
        return intersection;
    }

    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList(Arrays.asList(1, 2,2, 3,3,4,5,6)), l2 = new ArrayList(Arrays.asList(2,3,3,5,6,6,7));
        System.out.println(findArrayIntersection(l1,l1.size(),l2,l2.size()));
    }
}
