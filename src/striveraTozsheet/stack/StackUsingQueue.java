package striveraTozsheet.stack;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueue {
    Queue<Integer> queue;

    public StackUsingQueue(){
        this.queue = new LinkedList<>();
    }

    public void push(int i) {
        int size= this.queue.size();
        this.queue.add(i);
        while(size>0){
            this.queue.offer(this.queue.remove());
            size--;
        }
    }

    public int pop() {
        return this.queue.poll();
    }

    public int top() {
        Integer i = this.queue.peek();
        if (i==null) {
            return -1;
        }
        return i;
    }

    public boolean empty() {
        return this.queue.size()==0;

    }

    public static void main(String[] args) {
        StackUsingQueue sq = new StackUsingQueue();
        sq.push(1);
        System.out.println("Top should be 1: "+sq.top());
        sq.push(2);
        System.out.println("Top should be 2: "+sq.top());
        System.out.println("Pop element should be 2: "+sq.pop());
        sq.push(3);
        sq.push(4);
        sq.push(5);
        System.out.println("Top should be 5: "+sq.top());
        System.out.println("Pop element should be 5: "+sq.pop());
        System.out.println("Pop element should be 4: "+sq.pop());
    }
}
