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
    List<Integer> inorder=new ArrayList<>();
    private void solve(TreeNode root){
        if(root==null) return;

        solve(root.left);
        inorder.add(root.val);
        solve(root.right);
    }
    public int getMinimumDifference(TreeNode root) {
        solve(root);
        int ans=Integer.MAX_VALUE;

        for(int i=0;i<inorder.size()-1;i++){
            ans=Math.min(ans,inorder.get(i+1)-inorder.get(i));
        }
        return ans;
    }
}