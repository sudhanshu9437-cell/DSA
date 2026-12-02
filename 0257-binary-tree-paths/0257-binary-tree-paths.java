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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        treePaths(root, sb, ans);
        return ans;

    }
    public static void treePaths(TreeNode root, StringBuilder sb, List<String> ans){
        if(root==null) return;
        int len = sb.length();
        if(root.left==null && root.right==null){
            sb.append(root.val);
            String str = sb.toString();
            ans.add(str);
            sb.setLength(len);
            return;
        }
        sb.append(root.val+"->");
        treePaths(root.left, sb, ans);
        treePaths(root.right, sb, ans);
        sb.setLength(len);
    }
}