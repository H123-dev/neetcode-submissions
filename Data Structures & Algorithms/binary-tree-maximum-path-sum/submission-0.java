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

    int maxSum;    
    public int maxPathSum(TreeNode root) 
    {
        maxSum = root.val;
        calcSums(root);
        return maxSum;
    }

    public int calcSums(TreeNode node)
    {
        if(node==null)
            return 0;
        int leftSum = calcSums(node.left);
        int rightSum = calcSums(node.right);
        int treeSum = leftSum+rightSum+node.val;
        maxSum = Math.max(maxSum,treeSum);
        //since the left+right+curr path can only be counted as max ON ITS OWN and not apart of another node above we check it seperatly
        int maxTreeSum = Math.max(Math.max(leftSum+node.val,rightSum+node.val),node.val);
        maxSum = Math.max(maxSum,maxTreeSum);
        return maxTreeSum;
    }
}
