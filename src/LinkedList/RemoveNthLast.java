package LinkedList;

import java.util.Scanner;

public class RemoveNthLast {
    static Node removeNthlastfun( Node head , int k){
        Node fast=head;
        for(int i=0;i<k;i++){
            fast = fast.next;
        }
        Node slow =head;
        while (fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }
        Node DelNode=slow.next;
        slow.next = slow.next.next;
        return head;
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
        removeNthlastfun(head,2);
        Node  temp = head;
//
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }


    }
}
