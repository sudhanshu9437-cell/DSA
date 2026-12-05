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
    int i = 0;
    public int search(int[] inorder, int value, int l, int r){
        for(int k = l; k<=r; k++){
            if(inorder[k]==value) return k;
        }
        return -1;
    }
    public TreeNode myTree(int[] preorder, int[] inorder, int l, int r){
        if(l>r){
            return null;
        }
        TreeNode root = new TreeNode(preorder[i]);
        int idx = search(inorder, root.val, l, r);
        i++;
        root.left = myTree(preorder, inorder, l, idx-1);
        root.right = myTree(preorder, inorder, idx+1, r);
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        i = 0;
        TreeNode root = myTree(preorder, inorder, 0, inorder.length-1);
        return root;
    }
}