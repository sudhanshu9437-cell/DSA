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
    public int sumNumbers(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        int sum = 0;
        sumRoot(root, ans, sum);
        int s = ans.size();
        int a = 0;
        for(int i=0; i<s; i++){
            a = a + ans.get(i);
        }
        return a;
    }
    public static void sumRoot(TreeNode root, List<Integer> ans, int sum){
        if(root == null) return;
        if(root.left==null && root.right==null){
            sum = sum*10+root.val;
            ans.add(sum);
            sum = (sum-root.val)/10;
            return;
        }
        sum = sum*10+root.val;
        sumRoot(root.left, ans, sum);
        sumRoot(root.right, ans, sum);
        sum = (sum-root.val)/10;
    }
}