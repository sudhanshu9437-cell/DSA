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
    public int maxLevelSum(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int ans = 0;
        int level = 1;
        int max = 0;
        while(!q.isEmpty()){
            int maxLevel = 0;
            int size = q.size();
            for(int i=0; i<size; i++){
                TreeNode f = q.remove();
                maxLevel = maxLevel + f.val;
                if(f.left!=null) q.add(f.left);
                if(f.right!=null) q.add(f.right);
            }
            if(max<maxLevel || level == 1){
                max = maxLevel;
                ans = level;
            }
            level++;
        }
        return ans;
    }
}