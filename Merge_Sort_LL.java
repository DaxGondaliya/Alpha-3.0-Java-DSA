import java.util.*;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        next = null;
    }
}

public class Merge_Sort_LL {
    static Node head = null;
    public static void print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    private static Node merge(Node head1 , Node head2){
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while(head1 != null && head2 != null){
            if(head1.data <= head2.data){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            }else{
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }

        while(head1 != null){
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while(head2 != null){
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }

        return mergedLL.next;
    }

    private static Node getMid(Node head){
        Node slow = head;
        Node fast = head.next;
        
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; // mid node
    }
    
    public static Node mergeSort(Node head){
        if(head == null || head.next == null){
            return head;
        }

        //find mid
        Node mid = getMid(head);

        //left & right MS
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        //Merge
        return merge(newLeft , newRight);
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
        head = mergeSort(head);
        System.out.print("Merged LL : ");
        print();
        s.close();
    }
}
