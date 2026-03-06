package dynamicprogramming;

import java.util.Arrays;

public class Tribonacci {
    private int tribonacciHelper(int []fib, int k) {
        if (fib[k] != -1) {
            return fib[k];
        }

        if (k == 0) {
            fib[k]=0;
            return fib[k];
        }

        if (k <3) {
            fib[k]=1;
            return fib[k];
        }

        fib[k]= this.tribonacciHelper(fib,k-1)+this.tribonacciHelper(fib,k-2)+ this.tribonacciHelper(fib,k-3);
        return fib[k];
    }

    public int tribonacci(int n) {
        int []fib = new int[n+1];
        Arrays.fill(fib,-1);
        int num = 0;
        for (int i=0;i<=n;i++) {
            num = this.tribonacciHelper(fib,i);
        }
        return num;
    }

    public static void main(String[] args) {
        Tribonacci tc = new Tribonacci();
        System.out.println(tc.tribonacci(25));
    }
}
