package striveraTozsheet.linkedlist;

import java.util.ArrayList;

public class DoublyLinkedList {
    int data;
    DoublyLinkedList previous;
    DoublyLinkedList next;

    public DoublyLinkedList(int d) {
        this.data = d;
        this.previous = null;
        this.next = null;
    }

    public DoublyLinkedList(int d, DoublyLinkedList prev) {
        this.data = d;
        this.previous = prev;
        this.next = null;
    }

    public DoublyLinkedList(int d, DoublyLinkedList prev,DoublyLinkedList next) {
        this.data = d;
        this.previous = prev;
        this.next = next;
    }

    public static void print(DoublyLinkedList head) {
        DoublyLinkedList temp = head;
        while (temp!=null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static DoublyLinkedList deleteAllOccurOfX(DoublyLinkedList head, int x) {
        ArrayList<ArrayList<Integer>> al = new ArrayList<ArrayList<Integer>>();

        DoublyLinkedList temp = head;
        while(temp!=null) {
            if(temp.data==x) {
                if (temp.previous==null) {
                    temp.next.previous = null;
                    head=temp.next;
                } else {
                    temp.previous.next = temp.next;
                    temp.next.previous = temp.previous;
                }
            }
            temp=temp.next;
        }
        return head;
    }

    public static DoublyLinkedList deleteHead(DoublyLinkedList head) {
        DoublyLinkedList temp = head;
        if (temp == null || temp.next==null) {
            head = null;
            return head;
        }
        head = head.next;
        temp.next = null;
        head.previous = null;
        return head;
    }

    public static DoublyLinkedList deleteTail(DoublyLinkedList head) {
        DoublyLinkedList temp = head;
        if (temp == null || temp.next==null) {
            head = null;
            return head;
        }
        while(temp.next !=null) {
            temp = temp.next;
        }
        temp.previous.next = null;
        temp.previous = null;
        return head;
    }


    public static DoublyLinkedList insertAtEnd(DoublyLinkedList head,  int element) {

        if (head == null) {
            DoublyLinkedList newElement = new DoublyLinkedList(element);
            head = newElement;
        } else {
            DoublyLinkedList temp = head;
            while(temp.next!=null){
                temp = temp.next;
            }
            DoublyLinkedList newElement = new DoublyLinkedList(element,temp);
            temp.next = newElement;
        }
        return head;
    }

    public static DoublyLinkedList deleteKNode(DoublyLinkedList head, int k) {
        if (k<1) {
            return head;
        }

        DoublyLinkedList temp = head,prev,next;
        int count = 1;
        while (count<k) {
            temp = temp.next;
            count++;
        }
        prev = temp.previous;
        next = temp.next;
        if(prev==null) {
            head=next;
            temp.next=null;
            return head;
        }
        if (next == null) {
            prev.next = null;
            temp.previous = null;
            return head;
        }

        prev.next = temp.next;
        next.previous = temp.previous;
        temp.next = temp.previous = null;
        return head;
    }

    public static void deleteNode(DoublyLinkedList temp) {
        DoublyLinkedList prev= temp.previous, next=temp.next;
        prev.next=temp.next;
        if (next!=null) {
            next.previous = temp.previous;
        }
        temp.previous=temp.next=null;
    }

    public static DoublyLinkedList insertBeforeHead(DoublyLinkedList head, int newVal) {
        DoublyLinkedList newNode = new DoublyLinkedList(newVal,null, head);
        head.previous = newNode;
        return newNode;
    }

    public static DoublyLinkedList insertBeforeTail(DoublyLinkedList head, int newVal) {
        DoublyLinkedList temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        DoublyLinkedList newNode = new DoublyLinkedList(newVal, temp.previous,temp);
        temp.previous.next= newNode;
        temp.previous=newNode;
        return head;
    }

    public static DoublyLinkedList insertBeforeKth(DoublyLinkedList head, int newVal, int k) {
        DoublyLinkedList temp = head;
        int count=0;
        while(temp.next!=null){
            count++;
            if (count==k) break;
            temp = temp.next;
        }
        DoublyLinkedList newNode = new DoublyLinkedList(newVal,temp.previous,temp);
        if (temp.previous ==null) {
            temp.previous = newNode;
            head = newNode;
        } else {
            temp.previous.next = newNode;
            temp.previous= newNode;
        }
        return head;
    }

    public static DoublyLinkedList reverse(DoublyLinkedList head) {
        if (head==null || head.next==null) {
            return head;
        }
        DoublyLinkedList temp=head, nxt;
        while(temp!=null) {
            nxt = temp.next;
            DoublyLinkedList newNext = temp.previous;
            DoublyLinkedList newPrev = temp.next;
            temp.previous = newPrev;
            temp.next = newNext;
            if (nxt == null) {
                head = temp;
                break;
            } else {
                temp = nxt;
            }
        }
        return head;
    }

    public static DoublyLinkedList middleOfDLL(DoublyLinkedList head) {
        if (head == null) {
            return null;
        }
        DoublyLinkedList slow = head,fast=head;
        while(fast.next !=null && fast.next.next !=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static void insertBeforeNode(DoublyLinkedList node, int val) {
        DoublyLinkedList newNode = new DoublyLinkedList(val, node.previous,node);
        node.previous.next = newNode;
        node.previous = newNode;
    }

    public static ArrayList<ArrayList<Integer>> findPairsWithGivenSum(int target, DoublyLinkedList head) {
        ArrayList<ArrayList<Integer>> al = new ArrayList<ArrayList<Integer>>();

        if (head ==null || head.next==null) {
        return al;
        }

        DoublyLinkedList start=head,end=head;

        int length =0,front=0,back=0;
        while(end.next !=null) {
            length++;
            end = end.next;
        }
        back=length;

        while(start!=end && front< back) {
            int currentSum = start.data + end.data;
            if (currentSum == target) {
                ArrayList<Integer> localAl = new ArrayList<Integer>();
                localAl.add(start.data);
                localAl.add(end.data);
                al.add(localAl);
                start = start.next;
                end = end.previous;
                front++;
                back--;
            } else if (currentSum < target) {
                start = start.next;
                front++;
            } else {
                end = end.previous;
                back--;
            }
        }
        return al;
    }



    public static void main(String[] args) {
        int []a = new int[]{1,2,3,4,5,6,7,8};
//        int []a = new int[]{1,2,3,4};
        DoublyLinkedList head = null;
        for(int el: a) {
            head = DoublyLinkedList.insertAtEnd(head, el);
        }
//        head = DoublyLinkedList.deleteTail(head);
//        head = DoublyLinkedList.deleteKNode(head,3);
//        DoublyLinkedList.deleteNode(head.next.next);
//        head = DoublyLinkedList.insertBeforeHead(head,0);
//        head = DoublyLinkedList.insertBeforeTail(head,6);
//        head = DoublyLinkedList.insertBeforeKth(head,0,1);
//        DoublyLinkedList.insertBeforeNode(head.next.next, 2);
//        head = DoublyLinkedList.reverse(head);
//        DoublyLinkedList middle = DoublyLinkedList.middleOfDLL(head);
//        System.out.println("Middle Data " + middle.data);
//        DoublyLinkedList.print(head);
//        System.out.println(DoublyLinkedList.findPairsWithGivenSum(5,head));
        DoublyLinkedList.print(head);
    }
}
