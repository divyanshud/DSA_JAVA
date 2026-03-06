package striveraTozsheet.stack;

// Can be done using Stack but better approach is 2 pointer
// https://www.geeksforgeeks.org/trapping-rain-water/#using-stack-on-time-and-on-space
public class TrappingTotalRainWater {
    public static int trap(int[] height) {
        int left=0,right=height.length-1,area = 0,lMax = 0,rMax=0;
        while(left<right) {
            if(height[left]<= height[right]){
                if (lMax <= height[left]) {
                    lMax = Math.max(lMax,height[left]);
                } else {
                    area += (lMax-height[left]);
                }
                left++;
            } else {
                if(rMax <= height[right]) {
                    rMax = Math.max(rMax, height[right]);
                } else {
                    area += (rMax-height[right]);
                }
                right--;
            }
        }
        return area;
    }

    public static void main(String[] args) {
        System.out.println(trap(new int[]{0,1,0,2,1,0,1,3,2,1,2,1}));
    }
}
