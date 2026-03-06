package dynamicprogramming;

import java.util.ArrayList;
import java.util.List;

public class PascalTriangle {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ls = new ArrayList<>();
        for(int i=1;i<=numRows;i++) {
            List<Integer> localList = new ArrayList<Integer>();
            for (int j=1;j<=i;j++) {
                if(j==1 || j==i) {
                    localList.add(1);
                } else {
                    ArrayList<Integer> prevLs = (ArrayList<Integer>) ls.get((i-2));
                    localList.add(prevLs.get(j-1)+prevLs.get(j-2));
                }
            }
            ls.add(localList);
        }
        return ls;
    }

    public static void main(String[] args) {
        PascalTriangle pt = new PascalTriangle();
        System.out.println(pt.generate(5));
    }
}
