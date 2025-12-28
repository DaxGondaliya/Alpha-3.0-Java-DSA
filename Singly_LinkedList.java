public class Singly_LinkedList {
    public static Node head;
    public static Node tail;
    public static int size;
    
    public static class Node {
        int data;
        Node next;

        Node(int data){
            this.data = data;
            next = null;
        }
    }

    //Add from Front
    public void addfront(int data){
        //create new Node
        Node nn = new Node(data);
        size++;

        if(head == null){
            head = tail = nn;
            return; 
        }

        //nn next = head;
        nn.next = head;

        //head = nn
        head = nn;
    }

    //Add from Last
    public void addlast(int data){
        Node nn = new Node(data);
        size++;

        if(head == null){
            head = tail = nn;
            return;
        }

        tail.next = nn;
        tail = nn;
    }

    //Print LL
    public void printll(){
        if(head == null){
            System.out.println("Linked List is Empty");
            return;
        }
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    //Add in Middle Index;
    public void addmiddle(int idx , int data){
        if(idx == 0){
            addfront(data);
            return;
        }

        Node nn = new Node(data);
        size++;
        Node temp = head;
        int i=0;
        while(i<idx-1){
            temp = temp.next;
            i++;
        }
        nn.next = temp.next;
        temp.next = nn;
    }

    //Remove first
    public int removefirst(){
        if(size == 0){
            System.out.println("Nothing to Delete");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    //Remove Last
    public int removelast(){
        if(size == 0){
            System.out.println("Nothing to Delete");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = tail.data;
            head = tail = null;
            size = 0;
            return val;
        }
        // prev = i=size-2
        Node prev = head;
        for(int i=0 ; i<size-2 ; i++){
            prev = prev.next;
        }

        int val = tail.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }

    //Search Iterative
    public int itrSearch(int key){
        Node temp = head;
        int i = 0;

        while(temp != null){
            if(temp.data == key){
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    //Search Recursive
    public int helper(Node head , int key){
        if(head == null){
            return -1;
        }

        if(head.data == key){
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx == -1){
            return -1;
        }

        return idx+1;
    }

    public int recSearch(int key){
        return helper(head, key);
    }

    //Reverse
    public void reverse(){
        Node pre = null;
        Node curr = tail = head;
        Node next;

        while(curr != null){
            next = curr.next;
            curr.next = pre;
            pre = curr;
            curr = next;
        }
        head = pre;
    }

    //Delete N th node from end
    public void removeNthfromEnd(int n){
        //size
        int sz = 0;
        Node temp = head;
        while(temp != null){
            temp = temp.next;
            sz++;
        }

        if(sz == n){
            head = head.next;  //Remove first
            return;
        }

        int i=1;
        int itofind = sz - n;
        Node pre = head;
        while(i<itofind){
            pre = pre.next;
            i++;
        }

        pre.next = pre.next.next;
        return;
    }

    //Function to find mid of any LL
    //Slow - Fast Approch
    public Node findMid(Node head){
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next; //+1
            fast = fast.next.next; //+2
        }
        return slow; // Slow is my Mid Node
    } 

    public boolean checkPalindrome(){
        if(head == null || head.next==null){
            return true;
        }
        
        //find mid
        Node midNode = findMid(head);

        //reverse 2nd hlf
        Node pre = null;
        Node curr = midNode;
        Node next; 

        while(curr != null){
            next = curr.next;
            curr.next = pre;
            pre = curr;
            curr = next;
        }

        Node right = pre; //Head of Right Half
        Node left = head; //Head of Left Half

        //check left half and right half
        while(right != null){
            if(left.data != right.data){
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }
    public static void main(String[] args) {
        Singly_LinkedList ll = new Singly_LinkedList();
        ll.addfront(2);
        ll.addfront(1);
        ll.addlast(4);
        ll.addlast(5);
        ll.addmiddle(2, 3);
        ll.printll();
        
        // System.out.println(size);

        // ll.removefirst();
        // ll.printll();

        // ll.removelast();
        // ll.printll();
        // System.out.println(size);

        // System.out.println(ll.itrSearch(1));

        // System.out.println(ll.recSearch(9));

        // ll.reverse();
        // ll.printll();

        // ll.removeNthfromEnd(3);
        // ll.printll();

        // System.out.println(ll.checkPalindrome());
    }
}
