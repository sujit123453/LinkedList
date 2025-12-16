import java.util.LinkedList;
public class SearchRecursive {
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
    public static void main(String[] args) {
        LinkedList ll = new LinkedList<>();
        addFirst(1);
        addFirst(2);
        addLast(3);
        addLast(4);
        
        printLL();
        System.out.println();
        System.out.println(size);
        System.out.println(searchRecursive(4));
    }
}
