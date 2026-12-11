class Solution {
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefix = new HashMap<>();
        prefix.put(0L, 1);
        return dfs(root, 0L, targetSum, prefix);
    }
    private int dfs(TreeNode node, long cur, int target, Map<Long, Integer> prefix) {
        if (node == null) return 0;
        cur += node.val;
        int cnt = prefix.getOrDefault(cur - target, 0);
        prefix.put(cur, prefix.getOrDefault(cur, 0) + 1);
        cnt += dfs(node.left, cur, target, prefix) + dfs(node.right, cur, target, prefix);
        prefix.put(cur, prefix.get(cur) - 1);
        return cnt;
    }
}
