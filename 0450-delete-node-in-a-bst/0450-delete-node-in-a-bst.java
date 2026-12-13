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
    public TreeNode left(TreeNode root){
        TreeNode ans = root;
        while(root!=null){
            ans = root;
            root = root.left;
        }
        return ans;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return root;
        if(root.val>key) root.left = deleteNode(root.left, key);
        else if(root.val<key) root.right = deleteNode(root.right, key);
        else{
            if(root.left==null){
                return root.right;
            }
            if(root.right==null){
                return root.left;
            }
            TreeNode s = left(root.right);
            root.val = s.val;
            root.right = deleteNode(root.right, s.val);
        }
        return root;
    }
}