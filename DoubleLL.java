package Practice_Algo;

public class DoubleLL {
    private Node head;
    private Node tail;
    private int size;

    class Node {
        int val;
        Node next;
        Node prev;
        Node(int v) {
            val = v;
        }

        Node(int v, Node n, Node p) {
            val = v;
            next = n;
            prev = p;
        }
    }

    public DoubleLL() {
        this.size = 0;
    }

    public void insertFirst(int val){

        Node node = new Node(val, head, null);
        if(head != null) {
            head.prev = node;
        }
        head = node;
        if(tail == null){
            tail = head;
        }
        size++;
    }

    public void insertLast(int val){

        if(tail == null){
            insertFirst(val);
            return;
        }
        Node node = new Node(val, null, tail);
        tail.next = node;
        tail = node;
        size++;
    }

    public void insert(int val, int index){
        Node temp = head;
        for (int i = 1; i < index ; i++) {
            temp = temp.next;
        }

        Node node = new Node(val, temp.next, temp);
        temp.next = node;
        if(node.next.prev != null) {
            node.next.prev = node;
        }
    }

    public void displayList(){
        Node node = head;
        while(node != null){
            System.out.print(node.val + "->");
            node = node.next;
        }
        System.out.println("null\n");
    }
    public void displayListRev(){
        Node node = tail;
        while(node != null){
            System.out.print(node.val + "->");
            node = node.prev;
        }
        System.out.println("null\n");
    }
}