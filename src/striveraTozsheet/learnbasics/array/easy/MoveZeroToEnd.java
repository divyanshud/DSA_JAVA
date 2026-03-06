package striveraTozsheet.learnbasics.array.easy;

public class MoveZeroToEnd {
    public static int[] moveZeros(int n, int []a) {
        if(n<=1) {
            return a;
        }

        int j=-1;
        for(int i=0;i<n;i++) {
            if (a[i]==0) {
                j=i;
                break;
            }
        }

        if (j==-1){
            return a;
        }

        for(int i=j+1;i<n;i++) {
            if (a[i]!=0) {
                a[j] = a[i];
                a[i] = 0;
                j++;
            }
        }

     return a;
    }

    public static void main(String[] args) {
//        int[] arr = new int[]{4 ,0, 3, 2, 5};
        int[] arr = new int[]{0 ,0, 0, 0, 1};
        int []result = moveZeros(arr.length,arr);
        for (int a: result){
            System.out.println(a);
        }

    }
}
