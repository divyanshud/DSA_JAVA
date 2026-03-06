package striveraTozsheet.stack;

import java.util.Stack;

class MinStack {
    private Stack<Long> st;
    private Long min;

    public MinStack() {
        this.st = new Stack<Long>();
    }

    public void push(int val) {
        if (st.isEmpty()) {
            st.push(Long.valueOf(val));
            min = Long.valueOf(val);
        } else {
            if( val < min) {
                st.push(Long.valueOf((2*val)-min));
                min = Long.valueOf(val);
            } else {
                st.push(Long.valueOf(val));
            }
        }
    }

    // -2           0               -3
    // -2  -    -2,0        -    -2,0,-4
    // -2  -    -2          -       -3
    public void pop() {
        if (st.isEmpty()) return;
        Long el = st.pop();
        if (el<min) {
            min = (2*min - st.pop());
        }
    }

    public int top() {
        return (st.peek()<min)? min.intValue(): st.peek().intValue();
    }

    public int getMin() {
        return this.min.intValue();
    }

    public static void main(String[] args) {
        MinStack ms = new MinStack();
        ms.push(-2);
//        System.out.println(ms.st);
//        System.out.println(ms.getMin());
//        System.out.println(ms.top());
        ms.push(0);
//        System.out.println(ms.st);
//        System.out.println(ms.getMin());
//        System.out.println(ms.top());
        ms.push(-1);
        System.out.println(ms.st);
        System.out.println(ms.getMin());
        System.out.println(ms.top());
        ms.pop();
        System.out.println(ms.getMin());

    }
}
