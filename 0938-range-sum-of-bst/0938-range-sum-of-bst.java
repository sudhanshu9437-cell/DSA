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
    public static void range(TreeNode root, int low, int high, List<Integer> arr){
        if(root == null) return;
        if(root.val>=low && root.val<=high){
            arr.add(root.val);
            range(root.left, low, high, arr);
            range(root.right, low, high, arr);
        }
        if(root.val<low) range(root.right, low, high, arr);
        if(root.val>high) range(root.left, low, high, arr);
        
    }

    public int rangeSumBST(TreeNode root, int low, int high) {
        List<Integer> arr = new ArrayList<>();
        range(root, low, high, arr);
        int sum = 0;
        for(int i=0; i<arr.size(); i++){
            sum = sum + arr.get(i);
        }
        return sum;
    }
}