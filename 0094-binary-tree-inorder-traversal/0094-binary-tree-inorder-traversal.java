class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        inorder(root, res);
        return res;
    }
    private void inorder(TreeNode r, List<Integer> res) {
        if (r == null) return;
        inorder(r.left, res);
        res.add(r.val);
        inorder(r.right, res);
    }
}
