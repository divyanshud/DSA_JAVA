package striveraTozsheet.learnbasics.hashing;

//https://www.naukri.com/code360/problems/count-frequency-in-a-range_8365446?utm_source=striver&utm_medium=website&utm_campaign=a_zcoursetuf
public class CountFrequencySol {
    public static int[] countFrequency(int n, int x, int []nums){
        int[] freq = new int[n];
        for (int no: nums) {
            if (no<=n) {
                freq[no-1]++;
            }
        }
        return freq;
    }

    public static void main(String[] args) {
        int[] result = countFrequency(7,20,new int[]{10 ,7 ,9 ,8 ,14 ,20 ,6 });
        for (int i : result) {
            System.out.println(i);
        }
    }
}
