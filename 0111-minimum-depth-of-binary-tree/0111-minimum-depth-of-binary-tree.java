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
    public int minDepth(TreeNode root) {
        List<TreeNode> arr = new ArrayList<>();
        sum = Integer.MAX_VALUE;
        if(root == null) return 0;
        mini(root, arr);
        return sum;
    }
    public static void mini(TreeNode root, List<TreeNode> arr){
        if(root == null) return;
        if(root.left == null && root.right == null){
            sum = Math.min(sum, arr.size()+1);
            return;
        }
        arr.add(root);
        mini(root.left, arr);
        mini(root.right, arr);
        arr.remove(arr.size()-1);
    }
}