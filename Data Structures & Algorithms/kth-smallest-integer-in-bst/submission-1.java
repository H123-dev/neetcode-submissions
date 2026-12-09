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

    int nodesVisited = 0;
    int answer = -1;

    public int kthSmallest(TreeNode root, int k)
    {
        moveKSteps(root,k);
        return answer;
    } 

    public void moveKSteps(TreeNode root, int k) 
    {
        if(root!=null&&answer==-1)
        {
            moveKSteps(root.left,k);
            if(nodesVisited==k-1)
                answer = root.val;
            nodesVisited++;
            moveKSteps(root.right,k);
        }
    }

}
