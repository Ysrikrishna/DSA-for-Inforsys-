package LinkedList;

import java.util.Scanner;

public class SortLinkedList {
    static Node mergesort(Node head){
        if(head == null || head.next == null){
            return head;
        }
        Node  middle = findMind(head);
        Node righthead = middle.next;
        middle.next= null;
        Node left =mergesort(head);
        Node right = mergesort(righthead);

        return mergesortsol(left , right);

    }

    static Node mergesortsol(Node left , Node right){
        Node dummy =new Node(-1);
        Node temp =dummy;

        while(left !=null  && right !=null){
            if(left.data<=right.data){
                temp.next = left;
                left = left.next;
            }else {
                temp.next = right;
                right = right.next;
            }
            temp = temp.next;
        }
        if(left!=null){
            temp.next= left;
        }
        if(right !=null){
            temp.next=right;
        }
        return dummy.next;
    }
    static Node findMind(Node head){
        Node slow = head;
        Node fast = head.next;
        while(fast != null && fast.next !=null){
            slow=slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static void main(String[] args) {

        Scanner sc  =new Scanner(System.in);

        int n = sc.nextInt();

        Node [] nodes = new Node[n];

        for(int  i=0 ;i<n ;i++){
            nodes[i] = new Node(sc.nextInt());

        }

        for(int  i=0 ;i<n-1 ;i++){
            nodes[i].next = nodes[i+1];
        }


        Node head = nodes[0];
        head = mergesort(head);
        Node  temp = head;
//
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }


    }
}
