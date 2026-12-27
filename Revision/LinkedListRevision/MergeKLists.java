package Revision.LinkedListRevision;

import java.util.List;

import static Revision.LinkedListRevision.BuildList.buildList;

public class MergeKLists {
    static void main(String[] args) {
        ListNode[] lists = new ListNode[]{
                buildList(new int[]{1, 4, 5}),
                buildList(new int[]{1, 3, 4}),
                buildList(new int[]{2, 6})
        };

        ListNode ans = mergeKLists(lists);
        while (ans != null) {
            System.out.print(ans.val + " -> ");
            ans = ans.next;
        }
    }

    private static ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        int n = lists.length;
        int interval = 1;

        while (interval < n) {
            for (int i = 0; i + interval < n; i += interval * 2) {

                lists[i] =
                        mergeTwoLists(
                                lists[i], lists[i + interval]
                        );

            }

            interval *= 2;
        }

        return lists[0];

    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                curr.next = list1;
                list1 = list1.next;
            } else {
                curr.next = list2;
                list2 = list2.next;

            }

            curr = curr.next;
        }

        if (list1 != null) {
            curr.next = list1;
        }

        if (list2 != null) {
            curr.next = list2;
        }

        return dummy.next;

    }
}
