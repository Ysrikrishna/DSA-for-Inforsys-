package LinkedList;
import java.util.Scanner;



public class DetectLoop {
    static boolean LoopDetection(Node head){
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast =fast.next.next;
            if(fast == slow ){
                return true ;
            }
        }
        return false;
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

        //postion loop element
        int pos = sc.nextInt();

        if(pos !=-1){
            nodes[n-1].next=nodes[pos];
        }

        Node head = nodes[0];
        Node  temp = head;
//
        for(int i = 0; i < Math.min(n,10); i++){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
      if(   LoopDetection(head)){
          System.out.println("loop exits ");
      }else {
          System.out.println("loop not exit");
      }

    }
}


