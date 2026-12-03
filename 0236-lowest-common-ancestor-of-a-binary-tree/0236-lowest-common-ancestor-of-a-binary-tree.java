/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public static boolean exits(TreeNode root, TreeNode value){
        if(root == null) return false;
        if(root.val == value.val) return true;
        return exits(root.left, value) || exits(root.right, value);
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;
        if(root.val == p.val || root.val == q.val) return root;
        boolean pLeft = exits(root.left, p);
        boolean qLeft = exits(root.left, q);
        if(pLeft && qLeft) return lowestCommonAncestor(root.left, p, q);
        else if(!pLeft && !qLeft) return lowestCommonAncestor(root.right, p, q);
        else return root;
    }
}