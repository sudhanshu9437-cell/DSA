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
    public TreeNode findingNode(TreeNode root, int val){
        if(root == null) return root;
        if (val < root.val) {
            if (root.left == null) return root;
            return findingNode(root.left, val);
        } else {
            if (root.right == null) return root;
            return findingNode(root.right, val);
        }
    }
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode temp = findingNode(root, val);
        TreeNode ans = new TreeNode(val);
        if(temp==null) return ans;
        if(temp.val>=val) temp.left = ans;
        else temp.right = ans;
        return root;
    }
}