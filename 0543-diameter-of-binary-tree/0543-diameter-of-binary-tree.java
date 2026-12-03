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
    static int max;
    public static int levels(TreeNode root){
        if(root == null) return 0;
        int lst = levels(root.left);
        int rst = levels(root.right);
        max = Math.max(max, lst+rst);
        return 1+Math.max(lst,rst);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        if(root==null) return 0;
        max = 0;
        levels(root);
        return max;
    }
}