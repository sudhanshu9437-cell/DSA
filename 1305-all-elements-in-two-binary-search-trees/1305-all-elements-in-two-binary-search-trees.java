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
    public void merge(List<Integer> ans, List<Integer> arr1, List<Integer> arr2) {
        int i=arr1.size()-1, j=arr2.size()-1;

        while(i>=0 && j>=0){
            if(arr1.get(i)>arr2.get(j)){
                ans.add(arr1.get(i));
                i--;
            }
            else{
                ans.add(arr2.get(j));
                j--;
            }
        }
        while(i>=0){
            ans.add(arr1.get(i));
            i--;
        }
        while(j>=0){
            ans.add(arr2.get(j));
            j--;
        }
        Collections.sort(ans);
        
    }
    public void inorder(TreeNode root, List<Integer> arr){
        if(root==null) return;
        inorder(root.left, arr);
        arr.add(root.val);
        inorder(root.right, arr);
    }
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        inorder(root1, arr1);
        inorder(root2, arr2);
        merge(ans, arr1, arr2);
        return ans;
    }
}