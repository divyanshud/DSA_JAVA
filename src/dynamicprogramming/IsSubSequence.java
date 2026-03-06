package dynamicprogramming;

public class IsSubSequence {
    public boolean isSubsequence(String s, String t) {
        int sLen = s.length(), tLen = t.length();
        if (s.isEmpty()) {
            return true;
        }

        if(t.isEmpty() || (sLen > tLen)) {
            return false;
        }

        int sIdx = 0, tIdx=0;
        while (tIdx < tLen) {
            if (s.charAt(sIdx)==t.charAt(tIdx)) {
                sIdx++;
            }
            if(sIdx==sLen) {
                return true;
            }
            tIdx++;
        }
        return false;
    }

    public static void main(String[] args) {
        IsSubSequence ss = new IsSubSequence();
        System.out.println(ss.isSubsequence("b","abc"));
    }
}
