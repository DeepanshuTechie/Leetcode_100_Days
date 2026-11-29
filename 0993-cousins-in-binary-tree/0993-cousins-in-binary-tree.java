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
    TreeNode xpar = null;
    TreeNode ypar = null;
    int l1 = -1;
    int l2 = -1;
    public boolean isCousins(TreeNode root, int x, int y) {
        dfs(root,null,0,x,y);
        return xpar != ypar && l1 == l2;
    }
    public void dfs(TreeNode node,TreeNode parent,int depth,int x,int y){
        if(node == null) return ;
        if(node.val == x){
            l1 = depth;
            xpar = parent;
        }
        if(node.val == y){
            l2 = depth;
            ypar = parent;
        }
        dfs(node.left,node,depth+1,x,y);
        dfs(node.right,node,depth+1,x,y);
    }
}