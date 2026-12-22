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
    boolean balanced = true;
    public int recusiveIsBalanced(TreeNode root){
        if(root == null) return 0;
        int left = recusiveIsBalanced(root.left);
        int right = recusiveIsBalanced(root.right);
        if(Math.abs(left - right ) > 1) balanced = false;
        return Math.max(left + 1, right + 1);
    }


    public boolean isBalanced(TreeNode root) {
        recusiveIsBalanced(root);
        return balanced;
    }
}
