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

class Solution 
{
    public int goodNodes(TreeNode root) 
    {
        if(root==null)
            return 0;
        return goodNodes(root,root.val);
    }

    public int goodNodes(TreeNode curr , int max)
    {
        if(curr==null)
            return 0;
        int realMax = Math.max(max,curr.val);
        int left = goodNodes(curr.left,realMax);
        int right = goodNodes(curr.right,realMax);
        if(max<=curr.val)
            return 1 + left + right ;
        return left + right;
    }
}
