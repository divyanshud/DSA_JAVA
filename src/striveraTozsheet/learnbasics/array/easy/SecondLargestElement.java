package striveraTozsheet.learnbasics.array.easy;

//https://www.naukri.com/code360/problems/ninja-and-the-second-order-elements_6581960?utm_source=striver&utm_medium=website&utm_campaign=a_zcoursetuf
public class SecondLargestElement {
    public static int[] getSecondOrderElements(int n, int []a) {
        int lFirst = 0,lSecond=0;
        int sFirst = Integer.MAX_VALUE, sSecond = Integer.MAX_VALUE;

        for (int i: a){
            if (i>lFirst) {
                lSecond = lFirst;
                lFirst = i;
            } else if (i < lFirst && i> lSecond) {
                lSecond = i;
            }

            if(i< sFirst) {
                sSecond = sFirst;
                sFirst = i;
            } else if (i> sFirst && i< sSecond) {
                sSecond=i;
            }
        }
        return new int[]{lSecond,sSecond};
    }

    public static void main(String[] args) {
        int[] arr = new int[]{3,4,5,2};

        int []result = getSecondOrderElements(arr.length, arr);
        for (int i : result) {
            System.out.println(i);
        }
    }
}
