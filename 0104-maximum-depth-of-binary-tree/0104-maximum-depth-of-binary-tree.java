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
    static int sum;
    public int maxDepth(TreeNode root) {
        List<TreeNode> arr = new ArrayList<>();
        sum = 0;
        maxi(root, arr);
        return sum;
    }
    public static void maxi(TreeNode root, List<TreeNode> arr){
        if(root == null) return;
        if(root.left == null && root.right == null){
            sum = Math.max(sum, arr.size()+1);
            return;
        }
        arr.add(root);
        maxi(root.left, arr);
        maxi(root.right, arr);
        arr.remove(arr.size()-1);
    }
}