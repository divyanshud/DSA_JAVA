package striveraTozsheet.linkedlist;
class Node{
    public int data;
    public Node next;

    Node(int x){
        data = x;
        next = null;
    }


    public Node reverse() {
        Node head = this;
        if (head.next == null) {
            return head;
        }
        Node temp = head,next,prev=null;
        while (temp !=null) {
            next = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next;
        }
        return prev;
    }

    public static void printList(Node head) {
        while(head!=null){
            System.out.print(head.data+ " ");
            head= head.next;
        }
        System.out.println();
    }

    public static void printCircularList(Node head) {
        Node temp = head;
        while(temp.next!=head){
            System.out.print(temp.data+ " ");
            temp= temp.next;
        }
        System.out.print(temp.data);
        System.out.println();
    }
}
public class Add1ToLL {

    public Node addOne(Node head) {
        head = head.reverse();
        Node temp = head,prev=null;
        int carryOver = 1;
        while(temp!=null && carryOver>0) {
            int sum = temp.data+carryOver;
            temp.data = sum%10;
            carryOver = sum / 10;
            prev = temp;
            temp = temp.next;
        }

        if (carryOver ==1) {
            prev.next = new Node(carryOver);
            prev.next.next = null;
        }
        return head.reverse();
    }

    public static void main(String[] args) {
        Node head = new Node(9);
        head.next = new Node(9);
        head.next.next = new Node(9);
        Node.printList(head);
        Add1ToLL in = new Add1ToLL();
        head = in.addOne(head);
        Node.printList(head);
    }
}
