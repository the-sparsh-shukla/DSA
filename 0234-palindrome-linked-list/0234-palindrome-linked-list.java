class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        ListNode rev = reverse(slow), cur = head;
        while (rev != null) {
            if (cur.val != rev.val) return false;
            cur = cur.next; rev = rev.next;
        }
        return true;
    }
    private ListNode reverse(ListNode h) {
        ListNode prev = null;
        while (h != null) { ListNode n = h.next; h.next = prev; prev = h; h = n; }
        return prev;
    }
}
