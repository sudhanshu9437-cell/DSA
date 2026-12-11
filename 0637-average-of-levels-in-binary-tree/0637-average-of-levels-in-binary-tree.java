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
    public List<Double> averageOfLevels(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<Double> ans = new ArrayList<>();
        if(root == null) return ans;
        q.add(root);
        while(!q.isEmpty()){
            int s = q.size();
            double avg = 0;
            for(int i = 0; i < s; i++){
                TreeNode f = q.remove();
                avg = avg + f.val;
                if(f.left!=null) q.add(f.left);
                if(f.right!=null) q.add(f.right);
            }
            double x =  avg/s;
            ans.add(x);
        }
        return ans;
    }
}