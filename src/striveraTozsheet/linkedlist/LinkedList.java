package striveraTozsheet.linkedlist;


public class LinkedList {
    int data;
    LinkedList next;

    public LinkedList(int data) {
        this.data = data;
        this.next = null;
    }
    public LinkedList(int data, LinkedList next) {
        this.data = data;
        this.next = next;
    }

    public static LinkedList convertArrToLL(int []arr) {
        LinkedList dummy = new LinkedList(Integer.MIN_VALUE),currNode;
        currNode = dummy;
        for(int el: arr ){
            LinkedList newNode = new LinkedList(el,null);
            currNode.next = newNode;
            currNode = newNode;
        }
        return dummy.next;
    }

    public static LinkedList middleOfLL(LinkedList head) {
        if (head == null) {
            return null;
        }
        LinkedList slow = head,fast=head;
        while(fast.next !=null && fast.next.next !=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static void print(LinkedList head) {
        LinkedList temp = head;
        while (temp!=null){
            System.out.print(temp.data+", ");
            temp = temp.next;
        }
        System.out.println("");
    }

    public static LinkedList reverseIterative(LinkedList head) {
        if (head == null || head.next == null) {
            return head;
        }
        LinkedList temp = head,next,prev=null;
        while (temp !=null) {
            next = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next;
        }
        return prev;
    }

    public static LinkedList reverseRecursive(LinkedList head) {
        if (head == null || head.next==null) {
            return head;
        }

        LinkedList newHead = reverseRecursive(head.next);
        LinkedList front = head.next;
        front.next = head;
        head.next = null;
        return newHead;
    }

    public static boolean hasCycle(LinkedList head) {
        if (head == null || head.next==null) return false;

        LinkedList slow=head,fast=head;
        while(fast.next !=null && fast.next.next != null) {
            slow = slow.next;
            fast= fast.next.next;
            if (slow==fast) {
                return true;
            }
        }
        return false;
    }

    public static LinkedList detectCycle(LinkedList head) {
        if (head == null || head.next==null) return null;

        LinkedList slow=head,fast=head;
        while(fast.next !=null && fast.next.next != null) {
            slow = slow.next;
            fast= fast.next.next;
            if (slow==fast) {
                slow = head;
                while(slow!=fast){
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }

    public static int countNodesInLoop(LinkedList head) {
        if (head == null || head.next==null) return 0;

        LinkedList slow=head,fast=head;
        while(fast.next !=null && fast.next.next != null) {
            slow = slow.next;
            fast= fast.next.next;
            if (slow==fast) {
                int count=1;
                fast=fast.next;
                while(slow!=fast){
                    fast = fast.next;
                    count++;
                }
                return count;
            }
        }
        return 0;
    }

    public static boolean isPalindrome(LinkedList head) {
        if(head==null || head.next==null) {
            return true;
        }

        // find mid
        LinkedList fast=head,slow=head;
        while(fast.next !=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        // reverse second half
        LinkedList secondHalfHead = LinkedList.reverseIterative(slow.next);
        LinkedList first = head, second = secondHalfHead;
        // check both halve to be equal
        while(second != null){
            if (second.data != first.data){
                return false;
            }
            second = second.next;
            first = first.next;
        }
        // re reverse 2nd half
        LinkedList.reverseIterative(secondHalfHead);
        return true;
    }

    public static LinkedList oddEvenList(LinkedList head) {
        if (head == null || head.next == null) {
            return head;
        }

        LinkedList oddListHead=null,oddListTail=null, evenListHead=null, evenListTail = null,temp=head;
        int idx=1;
        while(temp!=null) {
            if ((idx%2) == 0) {
                if (evenListHead == null) {
                    evenListHead = evenListTail = temp;
                } else {
                    evenListTail.next = temp;
                    evenListTail = temp;
                }
            } else {
                if (oddListHead == null) {
                    oddListHead = oddListTail = temp;
                } else {
                    oddListTail.next = temp;
                    oddListTail = temp;
                }
            }
            idx++;
            temp = temp.next;
        }


        oddListTail.next = evenListHead;
        evenListTail.next=null;
        return oddListHead;
    }

    public static LinkedList removeNthFromEnd(LinkedList head, int n) {
        if (n<=0 || head==null) {
            return head;
        }
        LinkedList slow = head, fast = head;
        for(int i=0;i<n;i++) {
            fast = fast.next;
        }

        if (fast==null) {
            return slow.next;
        }


        while(fast.next!=null){
            fast = fast.next;
            slow = slow.next;
        }

        LinkedList nodeToDelete = slow.next;
        slow.next = nodeToDelete.next;
        nodeToDelete.next=null;
        return head;
    }

    public static LinkedList deleteMiddle(LinkedList head) {
        if (head == null) {
            return null;
        }
        LinkedList slow = head,prev=null, fast = head;
        if (slow.next==null) {
            return null;
        }
        if (slow.next.next==null) {
            slow.next=null;
            return slow;
        }

        while(fast.next!=null && fast.next.next!=null){
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        if (fast.next==null) { // odd hopping
            prev.next=slow.next;
            slow.next=null;
        }else { // even hopping
            prev = prev.next;
            slow = slow.next;
            prev.next = slow.next;
            slow.next=null;
        }
        return head;
    }

    public static LinkedList merge(LinkedList list1, LinkedList list2) {
        LinkedList head = null,last=null,l1=list1,l2=list2;
        if (l2==null) {
            return l1;
        }
        if (l1==null){
            return l2;
        }

        while(l1 != null && l2 != null) {
            if (l1.data <= l2.data) {
                if(head==null) {
                    head = last = l1;
                } else {
                    last.next = l1;
                    last = last.next;
                }
                l1 = l1.next;
            } else {
                if(head==null) {
                    head = last = l2;
                } else {
                    last.next = l2;
                    last = last.next;
                }
                l2=l2.next;
            }
        }

        if(l1!=null) {
            while(l1!=null) {
                last.next = l1;
                l1=l1.next;
                last=last.next;
            }
        }

        if(l2!=null) {
            while(l2!=null) {
                last.next = l2;
                l2=l2.next;
                last=last.next;
            }
        }
        return head;
    }

    public static LinkedList sort(LinkedList head) {
        if(head == null || head.next == null) {
            return head;
        }

        LinkedList middle = middleOfLL(head);
        LinkedList leftList = head;
        LinkedList rightList = middle.next;
        middle.next=null;

        leftList = sort(leftList);
        rightList = sort(rightList);

        return merge(leftList,rightList);
    }

    public static LinkedList findKthNode(LinkedList head, int k) {
        LinkedList temp=head;
        int i=1;
        while(i<k && temp!=null){
            i++;
            temp=temp.next;
        }
        return temp;
    }

    public static LinkedList reverseKGroup(LinkedList head, int k) {
        LinkedList temp=head,next,previous=null;
        while(temp!=null) {
            LinkedList kthNode = LinkedList.findKthNode(temp,k);
            if (kthNode==null) {
                break;
            }
            next = kthNode.next;
            kthNode.next=null;
            kthNode = LinkedList.reverseIterative(temp);
            if (temp==head) {
                head=kthNode;
            } else {
                previous.next=kthNode;
            }
            temp.next=next;
            previous = temp;
            temp=temp.next;
        }
        return head;
    }


    public static void main(String[] args) {
//        int[] arr = new int[]{1,2,3,4,5};
//        LinkedList head = LinkedList.convertArrToLL(arr);
//        LinkedList.print(head);
//        System.out.println("\nMiddle of LL:"+ LinkedList.middleOfLL(head).data);
//        System.out.println("\n Reverse of LL(iterative):");
//        head = LinkedList.reverseIterative(head);
//        print(head);
//        System.out.println("\n Reverse of LL(recursive):");
//        head = LinkedList.reverseRecursive(head);
//        print(head);

//        LinkedList n6 = new LinkedList(6);
//        LinkedList n5 = new LinkedList(5,n6);
//        LinkedList n4 = new LinkedList(4, n5);
//        LinkedList n3 = new LinkedList(3, n4);
//        LinkedList n2 = new LinkedList(2, n3);
//        LinkedList head1 = new LinkedList(1,n2);
//        n6.next=n3;
//        System.out.println(LinkedList.detectCycle(head1).data);
//        System.out.println(LinkedList.countNodesInLoop(head1));


        // Palindrome
//        int[] arr = new int[]{1,2,3,4,5};
//        LinkedList palindromeHead = LinkedList.convertArrToLL(arr);
//        System.out.println(LinkedList.isPalindrome(palindromeHead));
//        LinkedList.print(palindromeHead);
//        LinkedList.print(LinkedList.oddEvenList(palindromeHead));

        int[] middleArr = new int[]{1,2,3,4,5,6,7,8};
        LinkedList deleteMiddleOfLL = LinkedList.convertArrToLL(middleArr);
//        print(deleteMiddleOfLL);
//        print(LinkedList.sort(deleteMiddleOfLL));
      deleteMiddleOfLL = LinkedList.reverseKGroup(deleteMiddleOfLL,3);
      LinkedList.print(deleteMiddleOfLL);

    }
}
