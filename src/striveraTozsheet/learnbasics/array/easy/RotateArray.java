package striveraTozsheet.learnbasics.array.easy;

public class RotateArray {
    // Left shift array
    static int[] leftRotateArray(int[] arr, int n) {
        if (n==0 || n==1) {
            return arr;
        }

        int i=0,previous=arr[n-1],temp;
        while(i<n){
            temp=arr[i];
            arr[i]=previous;
            previous=temp;
            i++;
        }
        return arr;
    }

    static int[] rotateArray(int[]arr,int n){
        if (n==0 || n==1) {
            return arr;
        }
        int i=n-1,previous=arr[0],temp;
        while(i>=0){
            temp=arr[i];
            arr[i]=previous;
            previous=temp;
            i--;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{3,1,6,5,10,7,6,6,1,7};

        int []result = rotateArray(arr, arr.length);
        for (int i : result) {
            System.out.println(i);
        }
    }
}
