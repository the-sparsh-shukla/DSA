class Solution {
    public int pairSum(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        ListNode prev = null, cur = slow;
        while (cur != null) { ListNode nxt = cur.next; cur.next = prev; prev = cur; cur = nxt; }
        int mx = 0;
        ListNode a = head, b = prev;
        while (b != null) { mx = Math.max(mx, a.val + b.val); a = a.next; b = b.next; }
        return mx;
    }
}
