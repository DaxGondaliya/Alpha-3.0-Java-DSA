import java.util.*;

class Node{
    int data;
    Node next;
    Node pre;

    Node(int data){
        this.data = data;
        next = null;
        pre = null;
    }
}

public class Doubly_LL {
    static Node head = null;
    static Node tail = null;
    static int size = 0;

    public static void insertfromfront(int data){
        Node nn = new Node(data);
        size++;
        if(head == null){
            head = nn;
            tail = nn;
        }else{
            nn.next = head;
            head.pre = nn;
            head = nn;
        }
    }

    public static void insertfromend(int data){
        Node nn = new Node(data);
        size++;
        if(head == null){
            head = nn;
            tail = nn;
        }else{
            nn.pre = tail;
            tail.next = nn;
            tail = nn;
        }
    }

    public static void printll(){
        Node temp = head;

        while(temp != null){
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void removefromfirst(){
        size--;
        if(head == null){
            System.out.println("LL is Empty Nothing to Delete");
        }else if(head.next == null){
            head = tail = null;
        }else{
            head = head.next;
            head.pre = null;
        }
    }

    public static void removefromlast(){
        size--;
        if(head == null){
            System.out.println("LL is Empty Nothing to Delete");
        }else if(head.next == null){
            head = tail = null;
        }else{
            tail = tail.pre;
            tail.next = null;
        }
    }

    public static void reverse(){
        if(head == null){
            System.out.println("Nothing to Reverse");
        }else if(head.next == null){
            return;
        }else{
            Node next;
            Node curr = head;
            Node pre = null;
            
            while(curr != null){
                next = curr.next;
                curr.next = pre;
                curr.pre = next;

                pre = curr;
                curr = next;
            }
            head = pre;
        }
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter 1 for insert from front");
        System.out.println("Enter 2 for insert from last");
        System.out.println("Enter 3 for remove from first");
        System.out.println("Enter 4 for remove from last");
        System.out.println("Enter 5 for print");
        System.out.println("Enter 6 for reverse");
        int choice;
        do{
            System.out.print("Enter Choice : ");
            choice = s.nextInt();
            switch(choice){
                case 1:
                    {
                        System.out.print("Enter Data : ");
                        int data = s.nextInt();
                        insertfromfront(data);
                    }
                break;
                case 2:
                    {
                        System.out.print("Enter Data : ");
                        int data = s.nextInt();
                        insertfromend(data);
                    }
                break;
                case 3:
                    {
                        removefromfirst();
                    }
                break;
                case 4:
                    {
                        removefromlast();
                    }
                break;
                case 5:
                    {
                        printll();
                    }
                break;
                case 6:
                    {
                        reverse();
                    }
                break;
            }
        }while(choice != 0);
        s.close();
    }
}
