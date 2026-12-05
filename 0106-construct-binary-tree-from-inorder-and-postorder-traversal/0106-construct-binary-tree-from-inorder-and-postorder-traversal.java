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
    int i;
    public int search(int[] inorder, int value, int l, int r){
        for(int k = l; k<=r; k++){
            if(inorder[k]==value) return k;
        }
        return -1;
    }
    public TreeNode myTree(int[] postorder, int[] inorder, int l, int r){
        if(l>r){
            return null;
        }
        TreeNode root = new TreeNode(postorder[i]);
        int idx = search(inorder, root.val, l, r);
        i--;
        root.right = myTree(postorder, inorder, idx+1, r);
        root.left = myTree(postorder, inorder, l, idx-1);
        return root;
    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        i = postorder.length-1;
        TreeNode root = myTree(postorder, inorder, 0, inorder.length-1);
        return root;
    }
}