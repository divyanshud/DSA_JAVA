package striveraTozsheet.learnbasics.array.easy;

public class RemoveDuplicate {
    public static int removeDuplicates(int[] arr,int n) {
        int i=0,current=Integer.MIN_VALUE,count=0;
        while(i<n) {
            if (arr[i] != current) {
                count++;
                current=arr[i];
            }
            i++;
        }
        return count;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1, 2, 2, 2, 3};
        System.out.println(removeDuplicates(arr,arr.length));
    }
}
