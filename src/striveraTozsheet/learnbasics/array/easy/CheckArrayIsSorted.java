package striveraTozsheet.learnbasics.array.easy;

//https://www.naukri.com/code360/problems/ninja-and-the-sorted-check_6581957?utm_source=striver&utm_medium=website&utm_campaign=a_zcoursetuf
public class CheckArrayIsSorted {
    public static int isSorted(int n, int []a) {
        for (int i=0;i<n-1;i++) {
            if (a[i+1]<a[i]) {
                return 0;
            }
        }
        return 1;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,4,5};
        System.out.println(isSorted(arr.length,arr));
    }
}
