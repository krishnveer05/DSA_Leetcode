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
    long fm=Long.MAX_VALUE,sm=Long.MAX_VALUE;
    private void solve(TreeNode root){
        if(root==null) return;

        if(root.val<fm){
            sm=fm;
            fm=root.val;
        }
        if(root.val<sm && root.val>fm){
            sm=root.val;
        }

        solve(root.left);
        solve(root.right);
    }
    public int findSecondMinimumValue(TreeNode root) {
        solve(root);
        return sm==Long.MAX_VALUE ? -1 : (int)sm;
    }
}