import java.util.*;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        next = null;
    }
}

public class Zig_Zag_LL {
    static Node head = null;
    public static void ZigZag(){
        //find mid
        Node slow = head;
        Node fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        Node mid = slow;  

        //reverse
        Node pre = null;
        Node curr = mid.next;
        mid.next = null;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = pre;
            pre = curr;
            curr = next;
        }

        Node left = head;
        Node right = pre;
        Node nextL , nextR;

        //zig-zag merge
        while(left != null && right != null){
            // Zig Zag step
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            //Upadation
            left = nextL;
            right = nextR;
        }
    }

    public static void print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void insert(int data){
        Node nn = new Node(data);
        if(head == null){
            head = nn;
        }else{
            nn.next = head;
            head = nn;
        }
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter 0 for Exit");
        System.out.println("Enter 1 for Input");
        int choice;
        do{
            System.out.print("Enter Choice : ");
            choice = s.nextInt();
            if(choice == 1){
                System.out.print("Enter Data : ");
                int data = s.nextInt();
                insert(data);
            }
        }while(choice != 0);
        System.out.print("Original LL : ");
        print();
        System.out.println();
        ZigZag();
        System.out.print("Zig-Zag LL : ");
        print();
        s.close();
    }
}
