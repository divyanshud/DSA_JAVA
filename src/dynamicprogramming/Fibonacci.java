package dynamicprogramming;

import java.util.Arrays;

public class Fibonacci {

    private int[] fib;
    private int n;

    public Fibonacci(int n) {
        this.n=n;
        this.fib= new int[n];
        Arrays.fill(this.fib,0);
    }

    public  int fibHelper(int k) {
        if (this.fib[k]!=0) {
            return this.fib[k];
        }

        if (k <2) {
           this.fib[k]=1;
           return this.fib[k];
       }

        this.fib[k]= this.fibHelper(k-1)+this.fibHelper(k-2);
        return this.fib[k];
    }

    public int generateNthFibonacciNumber() {
        for(int i=0;i<this.n;i++) {
            this.fibHelper(i);
        }

        return this.fib[n-1];
    }

    public static void main(String[] args) {
        Fibonacci fb = new Fibonacci(5);
        System.out.println(fb.generateNthFibonacciNumber());
    }
}
