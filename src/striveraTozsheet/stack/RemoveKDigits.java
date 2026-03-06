package striveraTozsheet.stack;

import java.util.Stack;

public class RemoveKDigits {
    public String removeKdigits(String num, int k) {
        if (k==num.length()) {
            return "0";
        }
        Stack<Character> st = new Stack<>();
        for(char c: num.toCharArray()) {
            while(k>0 && !st.isEmpty() && (st.peek()-'0') > (c-'0')) {
                st.pop();
                k--;
            }
            st.push(c);
        }
        while (k>0) {
            st.pop();
            k--;
        }

        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()) {
            sb.append(st.pop());
        }
        // Removing leading zeros
        while(!sb.isEmpty() && sb.length()>1 && sb.charAt(sb.length()-1)=='0') {
            sb.deleteCharAt(sb.length()-1);
        }

        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        RemoveKDigits rk = new RemoveKDigits();
        System.out.println(rk.removeKdigits("10",1));
    }
}
