package striveraTozsheet.learnbasics.array.easy;

public class FindMissing {
    public static int missingNumber(int []a, int N) {
        if(N<=1){
            return 0;
        }

        int result = 0;
        for(int i=0;i<N-1;i++){
            result ^= a[i];
        }
        for(int i=1;i<=N;i++) {
            result ^= i;
        }
        return result ;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1,2,3,5};
        System.out.println(missingNumber(arr,arr.length));
    }
}
