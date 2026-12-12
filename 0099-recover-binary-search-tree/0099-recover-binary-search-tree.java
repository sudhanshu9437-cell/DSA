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
    TreeNode f = null;
    TreeNode s = null;
    TreeNode p  = null;
    public void inorder(TreeNode root){
        if(root == null) return;
        inorder(root.left);
        if(p!=null && root.val<p.val){
            if(f==null) f = p;
            s = root;
        }
        p = root;
        inorder(root.right);
    }
    public void recoverTree(TreeNode root) {
        inorder(root);
        TreeNode temp = new TreeNode(f.val);
        f.val = s.val;
        s.val = temp.val;
    }
}