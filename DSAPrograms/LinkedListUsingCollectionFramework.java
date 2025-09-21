package DSAPrograms;

import java.util.*;

public class LinkedListUsingCollectionFramework {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<String>();
        // ! Elements Add at first position
        list.addFirst("is");
        list.addFirst("This");
        System.out.println(list);
        // ! Elements add at last position
        list.addLast("a");
        list.add("List");// !By defalut add method add new node at list position
        System.out.println(list);

        System.out.println(list.size());
        // ! Print the all elements of linkedlist
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + "->");
        }
        System.out.println("null");

        list.removeFirst();
        System.out.println(list);

        list.removeLast();
        System.out.println(list);

        list.remove(1);
        System.out.println(list);
    }
}
