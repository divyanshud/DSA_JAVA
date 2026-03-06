package striveraTozsheet.stack;

import java.util.Stack;

public class InfixToPrefix {

    public static int Priority(char c) {
        return switch (c) {
            case '+','-'-> 1;
            case '*','/'-> 2;
            case '^' -> 3;
            default -> -1;
        };
    }

    public static String Reverse(String exp, Boolean switchBracket) {
        StringBuilder sb = new StringBuilder();
        for(int i = exp.length()-1;i >=0; i--) {
            char c = exp.charAt(i);
                if(c=='(' && switchBracket) {
                    sb.append(')');
                } else if (c==')' && switchBracket) {
                    sb.append('(');
                } else sb.append(c);
            }
        return sb.toString();
    }

    public static String infixToPostfix(String exp) {
        String revExp = Reverse(exp,true);
        StringBuilder sb = new StringBuilder();
        Stack<Character> st= new Stack<>();
        int i=0,length = revExp.length();
        while(i<length) {
            char c = revExp.charAt(i);
            if ((c >= 'A' && c<='Z') || (c >= 'a' && c<='z') || (c >= '0' && c<='9')) {
                sb.append(c);
            } else if (c== '('){
                st.push(c);
            } else if (c== ')') {
                while(!st.isEmpty() && st.peek() !='(') {
                    sb.append(st.pop());
                }
                if (st.isEmpty())  return "Invalid Expression";
                st.pop();
            } else {
                if(c=='^') {
                    while(!st.isEmpty() && Priority(st.peek())>=Priority(c)) {
                        sb.append(st.pop());
                    }
                    st.push(c);
                } else {
                    while(!st.isEmpty() && Priority(st.peek())>Priority(c)) {
                        sb.append(st.pop());
                    }
                    st.push(c);
                }
            }
            i++;
        }
        while(!st.isEmpty()) {
            if (st.peek()== '(') {
                return "Invalid expression";
            }
            sb.append(st.pop());
        }
        return sb.reverse().toString();

    }

    public static void main(String[] args) {
        System.out.println(InfixToPrefix.infixToPostfix("x+y*z/w+u"));
    }
}
