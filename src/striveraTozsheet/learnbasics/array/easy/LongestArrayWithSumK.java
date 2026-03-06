package striveraTozsheet.learnbasics.array.easy;

//https://www.geeksforgeeks.org/problems/longest-sub-array-with-sum-k0809/1?utm_source=youtube&utm_medium=collab_striver_ytdescription&utm_campaign=longest-sub-array-with-sum-k
public class LongestArrayWithSumK {

    public static int lenOfLongSubarr (int arr[], int n, int k) {
        if (n==0) {
            return 0;
        }

        int currSum=0, i=0,firstIndex=0,longestSubArr = 0;
        while(i<n){
            currSum += arr[i];
//            if (currSum<k&& currSum>0){
//                firstIndex=i;
//            }
            if (currSum>k){
                currSum= currSum - arr[firstIndex--];
            }
            if (k==currSum) {
                longestSubArr= Math.max (longestSubArr,i-firstIndex+1);
                firstIndex++;
            }
            i++;
        }

        return longestSubArr;
    }

    public static void main(String[] args) {
        int []arr = new int[]{10,5,2,7,1,9};
        System.out.println(LongestArrayWithSumK.lenOfLongSubarr(arr, arr.length,15));
    }
}
