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
    public static void inorder(TreeNode root, List<TreeNode> arr){
        if(root == null) return;
        inorder(root.left, arr);
        arr.add(root);
        inorder(root.right, arr);
    }
    public TreeNode convertBST(TreeNode root) {
        List<TreeNode> arr = new ArrayList<>();
        inorder(root, arr);
        int sum = 0;
        for(int i = arr.size()-1; i>=0; i--){
            int x = arr.get(i).val;
            arr.get(i).val = sum + x;
            sum = arr.get(i).val;
        }
        return root;

    }
}