package striveraTozsheet.learnbasics.array.easy;

public class MaxConsecutiveOnes {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxCount = 0,tempCount=0,i=0;
        if (nums.length == 0 || (nums.length==1 && nums[0]==0)){
            return maxCount;
        }
        while(i<nums.length) {
            if (nums[i]==0) {
                maxCount= Math.max(maxCount,tempCount);
                tempCount=0;
            } else {
                tempCount++;
            }
            i++;
        }
        maxCount= Math.max(maxCount,tempCount);
        return maxCount;
    }

    public static void main(String []args) {
        int []arr = new int[]{1,1,0,1,1,1};
        MaxConsecutiveOnes instance = new MaxConsecutiveOnes();
        System.out.println(instance.findMaxConsecutiveOnes(arr));
    }
}
