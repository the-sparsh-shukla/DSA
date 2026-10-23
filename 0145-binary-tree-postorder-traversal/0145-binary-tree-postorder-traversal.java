class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        post(root, res);
        return res;
    }
    private void post(TreeNode r, List<Integer> res) {
        if (r == null) return;
        post(r.left, res);
        post(r.right, res);
        res.add(r.val);
    }
}
