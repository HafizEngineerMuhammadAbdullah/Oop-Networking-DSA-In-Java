/**
 * Program to Implement
 * the linked list Algorithm:
 */

public class LinkedListFunction {
    // properties/attributes:
    Node head;
    private int size;

    LinkedListFunction() {
        this.size = 0;
    }

    public class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    // add - first:
    public void addFirst(String data) {
        Node newNode = new Node(data);// create a newNode.
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // add-last:
    public void addLast(String data) {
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

    // delete-first:
    public void deleteFirst() {
        if (head == null) {
            System.out.println("LinkedList is empty:");
            return;
        }
        size--;
        if (head.next == null) {
            head = null;
            return;
        }
        head = head.next;
    }

    // delete-last:
    public void deleteLast() {
        if (head == null) {
            System.out.println("LinkedList is empty:");
            return;
        }
        size--;
        if (head.next == null) {// condition for one node.
            head = null;
            return;
        }
        Node secNode = head;
        Node lastNode = head.next;
        while (lastNode.next != null) {///head.next = null -> lastNode = null
            lastNode = lastNode.next;
            secNode = secNode.next;
        }
        secNode.next = null;
    }

    // print Linkedlist:
    public void printLL() {
        if (head == null) {
            System.out.println("Linked List is empty");
            return;
        }
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + "->");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    public int getSize() {
        return size;
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.addFirst("list");
        list.addFirst("a");
        list.addFirst("is");
        list.addFirst("this");
        list.printLL();
        list.deleteFirst();
        list.printLL();
        list.deleteLast();
        list.printLL();
        System.out.println(list.getSize());
        list.addFirst("this");
        System.out.println(list.getSize());

    }

}
