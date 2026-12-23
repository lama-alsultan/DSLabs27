package CircularlyLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularlyLinkedList<Integer> clist= new CircularlyLinkedList<Integer>();
        clist.addFirst(10);
        clist.addFirst(20);
        clist.addLast(30);
        clist.addLast(70);
        clist.addLast(40);
        clist.removeFirst();
        clist.removeLast();
        System.out.println(clist.getFirst());
        System.out.println(clist.getLast());
        clist.display();
        clist.rotate();
        clist.display();





    }
}