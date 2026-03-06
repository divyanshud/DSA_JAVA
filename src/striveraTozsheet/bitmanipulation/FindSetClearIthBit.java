package striveraTozsheet.bitmanipulation;

public class FindSetClearIthBit {
    static void bitManipulation(int num, int i) {
        int iBit = num & (1<<(i-1));
        if ((iBit > 0)) {
            System.out.print("1 ");
        } else {
            System.out.print("0 ");
        }

        int numToSet = (1<<(i-1));
        System.out.print((num | numToSet) + " ");
        int x = num & ~(1<<(i-1));
        System.out.print(num &x);
    }

    public static void main(String[] args) {
//        bitManipulation(129909780,17);
        bitManipulation(14,3);
//        bitManipulation(70,3);
        // 64,32,16,8,4,2,1
        // 1,0,0,0,1,1,0
        // 0,0,0,0,1,0,0
    }
}
