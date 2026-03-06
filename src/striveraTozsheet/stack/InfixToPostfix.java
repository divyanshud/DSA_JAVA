package striveraTozsheet.stack;

import java.util.Stack;

public class InfixToPostfix {

    public static int Priority(char c) {
        return switch (c) {
            case '+', '-' -> 1;
            case '*', '/' -> 2;
            case '^' -> 3;
            default -> -1;
        };
    }

    public static String infixToPostfix(String exp) {
        StringBuilder sb = new StringBuilder();
        Stack<Character> st= new Stack<>();
        int i=0,length = exp.length();
        while(i<length) {
            char c = exp.charAt(i);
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
                while(!st.isEmpty() && Priority(st.peek())>= Priority(c)) {
                    sb.append(st.pop());
                }
                st.push(c);
            }
            i++;
        }
        while(!st.isEmpty()) {
            if (st.peek()== '(') {
                return "Invalid expression";
            }
            sb.append(st.pop());
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        System.out.println(InfixToPostfix.infixToPostfix("a+b*(c^d-e)^(f+g*h)-i"));
    }
}
