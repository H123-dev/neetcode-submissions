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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> allLevels = new ArrayList<>();
        if(root==null)
            return allLevels;
        List<Integer> crrLevel = new ArrayList<>();
        Queue<TreeNode> q =  new LinkedList<>();
        q.offer(root);
        q.offer(null);
        while(!q.isEmpty()){
            TreeNode crr = q.poll();
            if(crr==null){
                allLevels.add(crrLevel);
                crrLevel =  new ArrayList<>(); 
                if(!q.isEmpty())
                    q.offer(null);
            }
            else{
                crrLevel.add(crr.val);
                if(crr.left!=null)
                    q.offer(crr.left);
                if(crr.right!=null)
                    q.offer(crr.right);
            }
        }
        return allLevels;
    }
}
