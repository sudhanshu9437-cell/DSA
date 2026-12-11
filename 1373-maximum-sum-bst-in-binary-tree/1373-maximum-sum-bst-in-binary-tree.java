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
class Pair{
    int min;
    int max;
    int size;
    TreeNode node;
    Pair(int min, int max, int size){
        this.min = min;
        this.max = max;
        this.size = size;
        
    }
}
class Solution {
    static int maxSum;
    Pair helper(TreeNode root){
        if(root==null) return new Pair(Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        
        Pair left = helper(root.left);
        Pair right = helper(root.right);
        
        if(root.val>left.max && root.val<right.min){
            int currMin = Math.min(root.val, left.min);
            int currMax = Math.max(root.val, right.max);
            int currS = left.size + root.val + right.size;
            maxSum = Math.max(maxSum, currS);
            return new Pair(currMin, currMax, currS);
        }
        return new Pair(Integer.MIN_VALUE, Integer.MAX_VALUE, Math.max(left.size, right.size));
    }
    public int maxSumBST(TreeNode root) {
        maxSum = 0; 
        helper(root);
        return maxSum;
    }
}