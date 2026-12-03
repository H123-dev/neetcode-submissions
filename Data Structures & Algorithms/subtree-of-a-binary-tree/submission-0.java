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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(isSameTree(root,subRoot))
            return true;
        if(root==null)
            return false;
        boolean crr = isSameTree (root.left,subRoot) || isSameTree(root.right,subRoot);
        if(crr)
            return true;
        boolean right = isSubtree(root.right,subRoot);
        if(right)
            return true;
        return isSubtree(root.left,subRoot);
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p==null&&q==null)
            return true;
        boolean root = p!=null && q!=null && p.val == q.val ;
        if(!root)
            return false;
        boolean left = isSameTree(p.left,q.left);
        if(!left)
            return false;
        return isSameTree(p.right,q.right);
    }
}
