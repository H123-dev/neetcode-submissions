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
    Map<Integer, Integer> indexOf = new HashMap<>();
    int [] preOrder;
    int [] inOrder;
    int currPreOrder = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) 
    {
        preOrder = preorder;
        inOrder = inorder;
        for (int i = 0; i < inorder.length; i++)
            indexOf.put(inorder[i], i);
        return treeBuilder(0, inorder.length-1);
    }

    public TreeNode treeBuilder(int startOfSubTree, int endOfSubTree)
    {
        int indexOfCurr = indexOf.get(preOrder[currPreOrder]);
        currPreOrder++;
        TreeNode left = null;
        TreeNode right = null;
        if(startOfSubTree<=indexOfCurr-1) 
            left = treeBuilder(startOfSubTree, indexOfCurr-1);
        if(indexOfCurr+1<=endOfSubTree)
            right = treeBuilder(indexOfCurr+1, endOfSubTree);
        return new TreeNode(inOrder[indexOfCurr], left, right);
    }
}
