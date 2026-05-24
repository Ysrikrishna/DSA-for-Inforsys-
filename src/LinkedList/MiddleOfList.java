package LinkedList;

import java.util.Scanner;

class Node{
    int data ;
    Node next ;
    Node(int data , Node next){
        this.data=data;
        this.next =next;
    }
    Node(int data){
        this.data =data;
        this.next = null;
    }
}
public class MiddleOfList {
    static Node middlefun(Node head){
        Node slow = head;
        Node fast = head;

        while(fast !=null &&  fast.next !=null && slow != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static void main(String[] args) {
//        Node head = new Node(1);
//        head.next= new Node(2);
//        head.next.next = new Node(3);
//        head.next.next.next= new Node(4);
//        head.next.next.next.next = new  Node(5);
        Scanner sc  =new Scanner(System.in);

        int n = sc.nextInt();

        Node head = new Node(sc.nextInt());
        Node temp = head;

        for(int i=0 ;i<n-1;i++){
            Node newNode =new Node( sc.nextInt());
            temp.next =newNode;
            temp = newNode;

        }
        temp = head;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;

        }
        Node middle = middlefun(head);
        System.out.println( middle.data);

    }
}
