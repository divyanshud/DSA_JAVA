package striveraTozsheet.learnbasics.array.easy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class UnionArray {
    public static List< Integer > sortedArray(int []a, int []b) {
        int i=0,j=0,size1=a.length,size2=b.length;
        List<Integer> result = new ArrayList<>();
        while(i<size1 && j<size2){
            if(i+1<size1 && a[i]==a[i+1]){
                i++;
                continue;
            }

            if(j+1<size2 && b[j]==b[j+1]){
                j++;
                continue;
            }


            if (a[i]==b[j]){
                result.add(a[i]);
                i++;
                j++;
            } else if (a[i]<b[j]) {
                result.add(a[i]);
                i++;
            } else if (b[j] < a[i]) {
                result.add(b[j]);
                j++;
            }
        }

        while(j<size2){
            if(j+1<size2 && b[j]==b[j+1]){
                j++;
                continue;
            }
            result.add(b[j]);
            j++;
        }

        while(i<size1){
            if(i+1<size1 && a[i]==a[i+1]){
                i++;
                continue;
            }
            result.add(a[i]);
            i++;
        }
        return  result;
    }

    public static void main(String[] args) {
//        int[] l1 = new int[]{1, 2, 3, 4, 6}, l2 = new int[]{2, 3, 5};
        int[] l1 = new int[]{1, 2, 3, 3}, l2 = new int[]{2, 2, 4};
        System.out.println(sortedArray(l1,l2));

    }
}
