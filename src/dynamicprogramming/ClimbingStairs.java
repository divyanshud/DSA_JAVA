package dynamicprogramming;

import java.util.Arrays;

public class ClimbingStairs {

    private int climbStairHelper(int[] ways,int step) {
        int idx = step;
        if (ways[idx]!=-1) {
            return ways[idx];
        }

        if (step<0) {
            return 0;
        }

        if (step < 3) {
            ways[idx]=step;
            return ways[idx];
        }

        ways[idx]= this.climbStairHelper(ways,step-1)+this.climbStairHelper(ways,step-2);
        return ways[idx];

    }

    public int climbStairs(int n) {
        int []steps = new int[n+1];
        Arrays.fill(steps,-1);
        for(int i=0;i<=n;i++) {
            this.climbStairHelper(steps,i);
        }

        return steps[n];
    }

    public static void main(String[] args) {
        ClimbingStairs cs = new ClimbingStairs();
        System.out.println(cs.climbStairs(4));
    }
}
