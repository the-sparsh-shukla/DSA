class Solution {
    public boolean isBalanced(TreeNode root) {
        return height(root) >= 0;
    }
    private int height(TreeNode r) {
        if (r == null) return 0;
        int l = height(r.left), rr = height(r.right);
        if (l < 0 || rr < 0 || Math.abs(l - rr) > 1) return -1;
        return 1 + Math.max(l, rr);
    }
}
