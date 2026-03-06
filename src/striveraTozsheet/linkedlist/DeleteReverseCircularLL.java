package striveraTozsheet.linkedlist;


import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

public class DeleteReverseCircularLL {
    Node reverse(Node head) {
        if (head==null) return head;

        Node temp1=head,prev=null,next=null;
        while(temp1.next!=head) temp1=temp1.next;
        temp1.next=null;

        temp1=head;
        while(temp1 != null) {
            next = temp1.next;
            temp1.next = prev;
            prev = temp1;
            temp1 = next;
        }

        head= prev;
        temp1 = prev;
        while(temp1.next!=null) temp1=temp1.next;
        temp1.next=head;
        return head;
    }

    // Function to delete a node from the circular linked list
    Node deleteNode(Node head, int key) {
        if(head == null) return head;

        if (head.data==key) {
            Node nodeToDelete = head;
            head = head.next;
            nodeToDelete.next = null;
            Node t = head;
            while(t.next!=nodeToDelete) t=t.next;
            t.next=head;
            return head;
        }

        Node temp=head, prev=null;
        while(temp.next!=head) temp=temp.next;
        temp.next=null; // remove circular

        temp = head;
        while(temp != null) {
            if (temp.data==key) break;
            prev = temp;
            temp = temp.next;
        }
        if (temp!=null) {
            prev.next = temp.next;
            temp.next = null;
        }

        temp=head;
        while(temp.next!=null) temp=temp.next;
        temp.next=head;

        return head;

    }

    public static void main(String[] args) {
        Node head = new Node(13);
        head.next = new Node(5);
        head.next.next = new Node(2);
        head.next.next.next = new Node(13);
        head.next.next.next.next = new Node(13);
        head.next.next.next.next.next = head;
        DeleteReverseCircularLL dcl = new DeleteReverseCircularLL();
        head = dcl.deleteNode(head,13);
        Node.printCircularList(head);
        head = dcl.reverse(head);
        Node.printCircularList(head);
    }
}
