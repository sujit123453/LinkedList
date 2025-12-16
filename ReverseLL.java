import java.util.LinkedList;
public class  ReverseLL{
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    } 
    public static Node head;
    public static Node tail;
    public static int size = 1;
    public static void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
        size++;

    }
    public static void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
        size++;
    }
    public static void printLL(){
        Node temp = head;
        if(temp == null){
            System.out.println("Ll is empty");
            return ;
        }
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null");
    }
    public static  int helper(Node head,int key){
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
    public static int searchRecursive(int key){
        return helper(head, key);
    }
    public static void reverseLinkedList(){
        Node curr = tail = head;
        Node prev = null;
        Node next ;

        while(curr!= null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    //Find & Remove Nth node from end
    public static int deletNthFromEnd(int n){
        //calculate size
        int size = 0;
        Node temp = head;
        while(temp!= null){
            temp = temp.next;
            size++;
        }
        if(n == size){
            head = head.next;
            return head.data;
        }
        
        int i = 1;
        int iToFind = size-n;
        Node prev = head;
        while(i<iToFind){
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return prev.next.data;
    }
    public static void main(String[] args) {
        LinkedList ll = new LinkedList<>();
        addFirst(1);
        addFirst(2);
        addLast(3);
        addLast(4);
        
        printLL();
        System.out.println();
        System.out.println(size);
        // System.out.println(searchRecursiv e(4));
        // reverseLinkedList();
        deletNthFromEnd(4);
        printLL();
    }
}

