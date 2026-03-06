package striveraTozsheet.learnbasics.array.easy;

//https://www.naukri.com/code360/problems/largest-element-in-the-array-largest-element-in-the-array_5026279?utm_source=striver&utm_medium=website&utm_campaign=a_zcoursetuf
public class LargestElement {
    static int largestElement(int[] arr, int n) {
        int largest = 0;
        for (int i:arr) {
            if (i>largest) {
                largest = i;
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,4,5};
        System.out.println(largestElement(arr,arr.length));
    }
}
