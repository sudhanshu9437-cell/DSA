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
    public int levels(TreeNode root){
        if(root==null) return 0;
        return 1+Math.max(levels(root.left), levels(root.right));
    }
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        if(root.left == null && root.right == null) return root;
        int lsl = levels(root.left);
        int rsl = levels(root.right);
        if(lsl==rsl) return root;
        else if(lsl>rsl) return lcaDeepestLeaves(root.left);
        else return lcaDeepestLeaves(root.right);
    }
}