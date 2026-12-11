/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        Queue<Node> q = new LinkedList<>();
        if(root == null) return null;
        q.add(root);
        while(!q.isEmpty()){
            int s = q.size();
            int l = s-1;
            for(int i=0; i<s; i++){
                Node f = q.remove();
                if(l==0) f.next = null;
                else f.next = q.peek();

                if(f.left!=null) q.add(f.left);
                if(f.right!=null) q.add(f.right);
                l--;
            }
        }
        return root;
    }
}