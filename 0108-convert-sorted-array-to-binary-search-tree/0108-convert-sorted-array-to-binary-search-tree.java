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
    public TreeNode bst(int[] nums, int l, int h){
        if(l>h) return null;
        int m = l + (h-l)/2;
        TreeNode root = new TreeNode(nums[m]);
        root.left = bst(nums, l, m-1);
        root.right = bst(nums, m+1, h);
        return root;
    }
    public TreeNode sortedArrayToBST(int[] nums) {
        int l = 0;
        int h = nums.length-1;
        return bst(nums, l, h);
    }
}