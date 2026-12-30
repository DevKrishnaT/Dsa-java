package Revision.LinkedListRevision;


import java.util.List;

public class ReorderList {
    static void main(String[] args) {
        ListNode head = new ListNode(0);
        head.next = new ListNode(10);
        head.next.next = new ListNode(20);
        head.next.next.next = new ListNode(30);
        head.next.next.next.next = new ListNode(40);
        head.next.next.next.next.next = new ListNode(50);
        head.next.next.next.next.next.next = new ListNode(60);
        head.next.next.next.next.next.next.next = new ListNode(70);
        reorderList(head);
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " -> ");
            curr = curr.next;
        }

        System.out.print("null");
    }

    private static void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode prev = null;
        ListNode curr = slow.next;
        slow.next = null;

        while (curr != null) {
            ListNode next = curr.next;

            curr.next = prev;

            prev = curr;
            curr = next;
        }

        ListNode first = head;
        ListNode sec = prev;

        while (sec != null) {
            ListNode firstNext = first.next;
            ListNode secNext = sec.next;

            first.next = sec;
            sec.next = firstNext;

            first = firstNext;
            sec = secNext;
        }


    }
}
