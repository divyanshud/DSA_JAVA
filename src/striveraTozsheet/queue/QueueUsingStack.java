package striveraTozsheet.queue;

import java.util.Stack;

// Push is expensive in this so see 2nd approach
public class QueueUsingStack {
    Stack<Integer> s1,s2;

    public QueueUsingStack(){
        this.s1=new Stack<>();
        this.s2=new Stack<>();
    }

    public void push(int data) {
        while(this.s1.size() >0) {
            this.s2.push(this.s1.pop());
        }
        this.s1.push(data);
        while(this.s2.size()>0) {
            this.s1.push(this.s2.pop());
        }
    }

    public int pop() {
        return this.s1.pop();
    }

    public int top() {
        return this.s1.peek();
    }

    public static void main(String[] args) {
        QueueUsingStack qs = new QueueUsingStack();
        qs.push(1);
        qs.push(2);
        System.out.println(qs.pop());
        qs.push(3);
        qs.push(4);
        System.out.println(qs.pop());
        System.out.println(qs.pop());
        System.out.println(qs.pop());
    }

}
