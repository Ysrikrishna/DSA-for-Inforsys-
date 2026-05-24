package LinkedList;

import java.util.Scanner;

public class oddAndeven {
    static Node storingoddEven(Node head){

        if(head ==null || head.next ==null){
            return head ;
        }
        Node odd = head;
        Node even = head.next;
        // Store starting even node
        Node evenHead = even;

        while(even != null && even.next != null){
            odd.next =odd.next.next;
            even.next = even.next.next;

            odd = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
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
        storingoddEven(head);
        Node  temp = head;
//
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }


    }
}
