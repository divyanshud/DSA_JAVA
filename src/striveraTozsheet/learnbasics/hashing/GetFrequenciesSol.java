package striveraTozsheet.learnbasics.hashing;

import java.util.Map;
import java.util.TreeMap;

//https://www.naukri.com/code360/problems/k-most-occurrent-numbers_625382?utm_source=striver&utm_medium=website&utm_campaign=a_zcoursetuf&leftPanelTabValue=PROBLEM
public class GetFrequenciesSol {
    public static int[] getFrequencies(int []v) {
        TreeMap<Integer,Integer> map = new TreeMap<>();

        for (int i : v) {
            int value = map.getOrDefault(i,0);
            map.put(i,++value);
        }

       System.out.println(map);
       int lowestElement = Integer.MAX_VALUE, lowestFreq= v.length, highestElement = 0, highestFreq=0;
       for (Map.Entry<Integer,Integer> entry: map.entrySet()) {
           if (entry.getValue()>= highestFreq) {
               if (highestFreq == entry.getValue()) {
                   highestElement = Math.min(highestElement,entry.getKey());
               } else {
                   highestElement=entry.getKey();
               }
               highestFreq = entry.getValue();

           }

           if (lowestFreq >= entry.getValue()) {
               if (lowestFreq == entry.getValue()) {
                   lowestElement = Math.min(lowestElement,entry.getKey());
               } else {
                   lowestElement = entry.getKey();
               }
               lowestFreq = entry.getValue();
           }
       }

       return new int[]{highestElement,lowestElement};
    }

    public static void main(String[] args) {
//        int[] result = getFrequencies(new int[]{11, 13, 3, 14, 17, 3, 7, 9, 1, 11, 9, 15, 5, 2, 2, 3});
        int[] result = getFrequencies(new int[]{1,2,3,1,1,4});
        for (int i : result) {
            System.out.println(i);
        }
    }
}
