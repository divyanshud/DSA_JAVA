package striveraTozsheet.stack;

import java.util.Stack;

public class ValidParanthesis {
    private Stack<Character> st;
    public ValidParanthesis(){
        this.st=new Stack<>();
    }

    public boolean isValid(String s) {
        if (s.length()%2==1) {
            return false;
        }
        for (int i=0;i<s.length();i++){
            Character c = s.charAt(i);
            if (c == '(' || c== '[' || c== '{') {
                this.st.push(c);
            } else if (st.isEmpty()){
                return false;
            } else {
                switch(c) {
                    case ')': if (this.st.peek()!= '(') return false;
                                this.st.pop();
                                break;
                    case ']': if (this.st.peek()!= '[') return false;
                                this.st.pop();
                                break;
                    case '}': if (this.st.peek()!= '{') return false;
                                this.st.pop();
                                break;
                }
            }
        }
        return this.st.isEmpty();
    }

    public static void main(String[] args) {
        ValidParanthesis vp = new ValidParanthesis();
//        System.out.println(vp.isValid("()"));
//        System.out.println(vp.isValid("()[]{}"));
//        System.out.println(vp.isValid("(]"));
        System.out.println(vp.isValid("([])"));
    }
}
