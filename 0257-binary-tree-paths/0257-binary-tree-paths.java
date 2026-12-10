class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> res = new ArrayList<>();
        dfs(root, "", res);
        return res;
    }
    private void dfs(TreeNode r, String path, List<String> res) {
        if (r == null) return;
        String cur = path.isEmpty() ? String.valueOf(r.val) : path + "->" + r.val;
        if (r.left == null && r.right == null) { res.add(cur); return; }
        dfs(r.left, cur, res);
        dfs(r.right, cur, res);
    }
}
