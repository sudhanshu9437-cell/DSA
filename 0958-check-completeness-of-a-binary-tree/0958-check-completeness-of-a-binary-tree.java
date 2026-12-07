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
    public boolean isCompleteTree(TreeNode root) {
        boolean ans = false;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int s = q.size();
            for(int i=0; i<s; i++){
                TreeNode f = q.remove();

                if(f.left!=null) {
                    q.add(f.left);
                    if(ans == true) return false;
                }
                else ans = true;

                if(f.right!=null) {
                    q.add(f.right);
                    if(ans == true) return false;
                }
                else ans = true;
            }
        }
        return ans;
    }
}