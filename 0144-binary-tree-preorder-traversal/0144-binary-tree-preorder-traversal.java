class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        pre(root, res);
        return res;
    }
    private void pre(TreeNode r, List<Integer> res) {
        if (r == null) return;
        res.add(r.val);
        pre(r.left, res);
        pre(r.right, res);
    }
}
