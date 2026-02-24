class Solution {
    public int sumRootToLeaf(TreeNode root) {
        return dfs(root, 0);
    }

    int dfs(TreeNode root, int num) {
        if(root == null) {
            return 0;
        }
        if(root.left == null && root.right == null) {
            return (num << 1) + root.val;
        }
        int res = 0;
        res += dfs(root.left, (num << 1) + root.val);
        res += dfs(root.right, (num << 1) + root.val);
        return res;
    }
}