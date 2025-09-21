package DSAPrograms;

public class LinkedListUsingDataStructure {
    Node head;
    private int size;

    LinkedListUsingDataStructure(){
        this.size = 0;
    }
    class Node{
        String data;
        Node next;

        Node(String data){
            this.data = data;
            this.next = null;
            size++;
        }
    }

    //add - first, last
     public void addFirst(String data){
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;

     }

     public void addLast(String data){
         Node newNode = new Node(data);
         if (head == null) {
             head = newNode;
             return;
            }
            Node currNode = head;
            while (currNode.next != null) {
                currNode = currNode.next;
            }
            currNode.next = newNode;
        }

        //print
        public void printList(){
            if (head == null) {
                System.out.println("List is Empty");
                return;
            }
            Node currNode = head;
            while (currNode != null) {
                System.out.println(currNode.data + "->");
                currNode = currNode.next;
            }
            System.out.println("null");
        }

        //delete first
        public void deleteFirst(){
            if (head == null) {
                System.out.println("The List is empty");
                return;
            }
            size--;
            head = head.next;
        }

        //delete last
        public void deleteLast(){
            if (head == null) {
                System.out.println("The List is empty");
                return;
            }
            size--;
            if (head.next == null) {
                head = null;
            }

            Node secondLastNode = head;
            Node lastNode = head.next;
            while (lastNode.next != null) {
                lastNode = lastNode.next;
                secondLastNode = secondLastNode.next;
            }
            secondLastNode.next = null;
        }

        public int getSize(){
            return size;
        }

        public void reverseIterate(){

            if (head == null || head.next== null) {
                return;
            }
            Node prevNode = head;
            Node currNode = head.next;
            while (currNode != null) {
                Node nextNode = currNode.next;
                currNode.next = prevNode;

                //update
                prevNode = currNode;
                currNode = nextNode;
            }
            head.next = null;
            head = prevNode;
        }

        public Node reverseRecursive(Node head){

            if (head == null || head.next == null) {
                return head;
            }
            Node newHead = reverseRecursive(head.next);
            head.next.next = head;
            head.next = null;

            return newHead;
        }

    public static void main(String[] args) {

        LinkedListUsingDataStructure list = new LinkedListUsingDataStructure();
        list.addFirst("a");
        list.addFirst("is");
        list.printList();

        list.addLast("list");
        list.printList();

        list.addFirst("this");
        list.printList();

        list.deleteFirst();
        list.printList();

        list.deleteLast();
        list.printList();
        System.out.println(list.getSize());

        list.reverseIterate();
        list.printList();

        list.head = list.reverseRecursive(list.head);

    }
}
