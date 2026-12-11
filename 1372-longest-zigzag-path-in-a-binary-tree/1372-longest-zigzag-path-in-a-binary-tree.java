class Solution {
    public int longestZigZag(TreeNode root) {
        int[] ans = new int[1];
        dfs(root, ans);
        return ans[0];
    }
    private int[] dfs(TreeNode node, int[] ans) {
        if (node == null) return new int[]{0, 0};
        int[] left = dfs(node.left, ans);
        int[] right = dfs(node.right, ans);
        int downLeft = node.left == null ? 0 : 1 + left[1];
        int downRight = node.right == null ? 0 : 1 + right[0];
        ans[0] = Math.max(ans[0], Math.max(downLeft, downRight));
        return new int[]{downLeft, downRight};
    }
}
