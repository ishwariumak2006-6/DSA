package Practice_Algo;

public class LinkedList {
    private Node head;
    private Node tail;
    private int size;

    class Node{
        int val;
        Node next;

        Node(int v){
         val = v;
        }
        Node(int v, Node n){
            val = v;
            next = n;
        }
    }

    public LinkedList(){
        this.size = 0;
    }

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;

        if(tail == null){
            tail = head;
        }

        size += 1;
    }

    public void insertLast(int val){

        if(tail == null){
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node;
        size++;
    }

    public void insert(int val, int index){

        if(index == 0){
            insertFirst(val);
            return;
        }
        if(index == size){
            insertLast(val);
        }

        Node temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }

        Node node = new Node(val, temp.next);
        temp.next = node;
        size++;
    }

    //insert using recursion
    public void insertRec(int val, int index){
        head = insertRec(val, index, head);
    }

    public Node insertRec(int val, int index, Node node){
        if(index == 0){
            Node temp = new Node(val, node);
            size++;
            return temp;
        }

        node.next = insertRec(val, index-1, node.next);
        return node;
    }
    public int deleteFirst(){
        int val = head.val;
        head = head.next;
        if(head == null){
           tail = null;
        }
        size--;
        return val;
    }

    public int deleteLast(){
        Node temp = head;

        for (int i = 1; i <size - 1; i++) {
            temp = temp.next;
        }
        int val = temp.next.val;
        temp.next = null;
        tail = temp;
        size--;
        return val;
    }

    public int delete(int index){

        if(index == 0){
            deleteFirst();
        }
        if(index == size){
            deleteLast();
        }
        Node temp = head;
        for(int i = 1; i < index; i++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
        int val = temp.next.val;
        return val;
    }

    public Node find(int value){
        Node temp = head;
        while(temp != null){
           if(temp.val == value){
               return temp;
           }
           temp = temp.next;
        }

        return null;
    }

    public void displayList(){
        Node temp = head;

        while(temp != null){
            System.out.print(temp.val + "->");
            temp = temp.next;
        }

        System.out.print("null\n");
    }

//    public ListNode getMid(ListNode head){
//        ListNode slow = head;
//        ListNode fast = head.next;
//
//        while(fast != null || fast.next != null){
//            fast = fast.next.next;
//            slow = slow.next;
//        }
//
//        return slow;
//    }
//
//    public ListNode rev(ListNode head){
//        ListNode prev = null;
//        ListNode current head;
//        ListNode next = curr.next;
//
//        while (curr != null){
//            next = curr.next;
//            curr.next = prev;
//            prev = curr;
//            curr = next;
//        }
//
//        return prev;
//    }

}
