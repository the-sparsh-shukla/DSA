class Solution {
    public int goodNodes(TreeNode root) { return dfs(root, root.val); }
    private int dfs(TreeNode node, int mx) {
        if (node == null) return 0;
        int cnt = node.val >= mx ? 1 : 0;
        return cnt + dfs(node.left, Math.max(mx, node.val)) + dfs(node.right, Math.max(mx, node.val));
    }
}
