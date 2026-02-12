package Practice_Algo;

public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);

        list.displayList();

        list.insertLast(12);
        list.displayList();

        list.insert(10, 2);
        list.displayList();

        list.deleteFirst();
        list.displayList();

        list.deleteLast();
        list.displayList();

        list.delete(2);
        list.displayList();

//        DoubleLL doublellist =  new DoubleLL();
//        doublellist.insertFirst(10);
//        doublellist.insertFirst(9);
//        doublellist.insertFirst(5);
//        doublellist.insertFirst(8);
//        doublellist.insertFirst(4);
//
//        doublellist.displayList();
//        doublellist.displayListRev();
//
//        doublellist.insertLast(2);
//        doublellist.displayList();
//
//        doublellist.insert(1, 2);
//        doublellist.displayList();

//        CircularLL cll = new CircularLL();
//        cll.insert(5);
//        cll.insert(7);
//        cll.insert(3);
//        cll.insert(4);
//        cll.insert(10);
//        cll.display();
//
//        cll.delete(3);
//        cll.display();

        list.insertRec(88, 2);
        list.displayList();
    }
}
