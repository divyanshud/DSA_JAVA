package striveraTozsheet.learnbasics.array.easy;

public class FindSingleNumber {
    public int singleNumber(int[] nums) {
        int result=0,i=0;
        while(i<nums.length) {
            result ^= nums[i++];
        }
        return result;
    }

    public static void main(String[] args) {
        int []arr = new int[]{4,1,2,1,2};
        FindSingleNumber instance = new FindSingleNumber();
        System.out.println(instance.singleNumber(arr));
    }
}
