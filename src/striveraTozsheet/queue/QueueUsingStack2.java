package striveraTozsheet.queue;

import java.util.Stack;

// The pop and top is expensive in this but push is inexpensive
public class QueueUsingStack2 {
    private Stack<Integer> s1,s2;

    public QueueUsingStack2() {
        this.s1 = new Stack<>();
        this.s2 = new Stack<>();
    }

    public void push(int data) {
        this.s1.add(data);
    }

    public int pop() {
        if(this.s2.isEmpty()) {
            while((this.s1.size())>0) {
                this.s2.add(this.s1.pop());
            }
        }
        return this.s2.pop();
    }

    public int top() {
        if (this.s2.isEmpty()) {
            while((this.s1.size())>0) {
                this.s2.add(this.s1.pop());
            }
        }
        return this.s2.peek();
    }

    public static void main(String[] args) {
        QueueUsingStack2 qs = new QueueUsingStack2();
        qs.push(1);
        qs.push(2);
        System.out.println("Top should be 1: "+qs.top());
        System.out.println(qs.pop());
        System.out.println("Top should be 2: "+qs.top());
        qs.push(3);
        qs.push(4);
        System.out.println(qs.pop());
        System.out.println("Top should be 3: "+qs.top());
        System.out.println(qs.pop());
        System.out.println("Top should be 4: "+qs.top());
        System.out.println(qs.pop());
    }
}