package dynamicprogramming;

import java.util.ArrayList;
import java.util.List;

public class PascalTriangle2 {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> ls = new ArrayList<>();
        long ans = 1;
        if (rowIndex < 0) {
            return ls;
        }
        ls.add((int)ans);
        for(int i=1;i<=rowIndex;i++) {
            ans = ans * ((rowIndex+1) - i);
            ans = ans / i;
            ls.add((int)ans);
        }
        return ls;
    }

    public static void main(String[] args) {
        PascalTriangle2 pc = new PascalTriangle2();
        System.out.println(pc.getRow(0));
    }
}
