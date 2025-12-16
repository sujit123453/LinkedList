
public class NodeClass{
    public static class Node{
        int data;
        Node next;
        
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static int size=1;
    public static Node head;
    public static Node tail;

    public static void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail= newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
        size++;
    }
    public static void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail= newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
        size++;
    }
    public static void addMidd(int idx,int data){
        Node newNode = new Node(data);
        int i = 0;
        if(idx == 0){
            addFirst(data);
            return ;
        }
        Node temp = head;
        while(i<idx-1){
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        size++;

    }
    public static void printLL(){
        Node temp = head;
        if(temp == null){
            System.out.println("LL is empty"); 
            return;
        }
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null");
    }
    public static int removeFirst(){
        int val;
        if(size == 0){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        }else if(size==1){
             val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
       val = head.data;
       head =head.next;
       size--;
       return val;
    }
    public static int removeLast(){
        int val;
        if(size == 0){
            System.out.println("LL is empty");
            return Integer.MIN_VALUE;
        }else if(size ==1){
            val = head.data;
            head = tail=null;
            size=0;
            return val;
        }
        Node prev = head;
        for(int i = 0;i<size-2;i++){
            prev = prev.next;
        }
        val = prev.next.data; //tail's data
        prev.next = null;
        tail = prev;
        size--;
        return val;
    }
    public static int searchIterative(int key){
        int i =0;
        Node temp = head;
        while(temp!= null){
            if(temp.data == key){
                return i ;
            }else{
                temp = temp.next;
                i++;
            }
            
        }
        return -1;
    }
    public static void main(String[] args) {
      
        addFirst(2);
        addFirst(4);
        addLast(5);
        addLast(6);
        addMidd(0,1);
        // removeFirst();
        // removeLast();
        System.out.println(searchIterative(5));
        printLL();
        System.out.println();
        System.out.println(size);
    }
}