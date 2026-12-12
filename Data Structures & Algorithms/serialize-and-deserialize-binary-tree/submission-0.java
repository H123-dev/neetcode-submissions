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

public class Codec 
{
    int deserializeIndex = 0;
    StringBuilder sb = new StringBuilder();

    // Encodes a tree to a single string.
    public void serializeSB(TreeNode root) 
    {
        if(root == null)
        {
            sb.append("end");
            return;
        }
        String curr =  "{" + root.val + "}";
        sb.append(curr);
        serializeSB(root.left);
        serializeSB(root.right);
    }

    public String serialize(TreeNode root)
    {
        serializeSB(root);
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) 
    {
        if(data.startsWith("end",deserializeIndex))
        {
            deserializeIndex = data.indexOf('d',deserializeIndex)+1;
            return null;
        }
        int endOfNumberIndex = data.indexOf('}',deserializeIndex);
        String currNumString = data.substring(deserializeIndex+1,endOfNumberIndex);
        int currNum = Integer.parseInt(currNumString);
        deserializeIndex = endOfNumberIndex+1;
        TreeNode left = deserialize(data);
        TreeNode right = deserialize(data);
        return new TreeNode(currNum,left,right);
    }
}
