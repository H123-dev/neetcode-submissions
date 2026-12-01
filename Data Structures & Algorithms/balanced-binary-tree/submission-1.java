/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    boolean f = true;
    public boolean isBalanced(TreeNode root) {
        maxDepth(root);
        return f;
    }
    public int maxDepth(TreeNode root) {
        if(root==null)
            return 0;
        int left = 1 + maxDepth(root.left);
        int right = 1 + maxDepth(root.right);
        if(this.f)
            this.f = Math.abs(left-right) == 1 || Math.abs(left-right) == 0;
        return Math.max(left,right);
    }
}
