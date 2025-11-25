package list;

import java.util.LinkedList;

class Node {
    public int value;
    public Node next;
}

public class LinekdListClass {
    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(1);
        linkedList.add(3);
        linkedList.add(2);
        linkedList.add(5);
        linkedList.add(4);

        System.out.println(linkedList.getFirst());
        System.out.println(linkedList.getLast());
        System.out.println(linkedList);
        linkedList.remove(3);
        System.out.println(linkedList);
    }
}
