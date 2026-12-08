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
    HashMap<Integer,Integer> mp=new HashMap<>();
    private boolean solve(TreeNode root, int k){
        if(root==null) return false;

        int req=k-root.val;
        if(mp.containsKey(req)) return true;
        mp.put(root.val,1);

        return solve(root.left,k) || solve(root.right,k);
    }
    public boolean findTarget(TreeNode root, int k) {
        return solve(root,k);
    }
}