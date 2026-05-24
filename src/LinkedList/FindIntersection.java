package LinkedList;
import  java.util.Scanner;
public class FindIntersection {
    static Node findIntersection(Node head1, Node head2 ){
        if(head2 == null ||head1 ==null ){
            return null;
        }
        Node temp1 = head1;
        Node temp2 =head2;
        while(temp1 != temp2){

            temp1 = (temp1 == null) ? head2 : temp1.next;

            temp2 = (temp2 == null) ? head1 : temp2.next;
        }
        return temp1;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // First linked list size
        int n1 = sc.nextInt();

        Node[] list1 = new Node[n1];

        for(int i = 0; i < n1; i++){
            list1[i] = new Node(sc.nextInt());
        }

        for(int i = 0; i < n1 - 1; i++){
            list1[i].next = list1[i + 1];
        }

        // Second linked list size
        int n2 = sc.nextInt();

        Node[] list2 = new Node[n2];

        for(int i = 0; i < n2; i++){
            list2[i] = new Node(sc.nextInt());
        }

        for(int i = 0; i < n2 - 1; i++){
            list2[i].next = list2[i + 1];
        }

        /*
            Intersection position in list1
            -1 means no intersection
        */

        int pos = sc.nextInt();

        // Create intersection
        if(pos >= 0 && pos < n1){
            list2[n2 - 1].next = list1[pos];
        }

        Node head1 = list1[0];
        Node head2 = list2[0];

        Node ans = findIntersection(head1, head2);

        if(ans != null){
            System.out.println("Intersection at node: " + ans.data);
        }
        else{
            System.out.println("No intersection");
        }
    }

}
