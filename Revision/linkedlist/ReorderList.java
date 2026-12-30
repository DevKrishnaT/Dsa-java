package Revision.linkedlist;

public class ReorderList {
    static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(15);
        head.next.next = new Node(20);
        head.next.next.next = new Node(30);
        head.next.next.next.next = new Node(40);
        head.next.next.next.next.next = new Node(50);
        head.next.next.next.next.next.next = new Node(60);
        head.next.next.next.next.next.next.next = new Node(70);
        reorderList(head);
    }

    private static void reorderList(Node head) {
        if (head == null || head.next == null) {
            return;
        }

    }
}
