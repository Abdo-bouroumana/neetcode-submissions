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
    int max = 0;
    public int recursiveFind(TreeNode root){
        if(root == null) return 0;

        int left = recursiveFind(root.left);
        int right = recursiveFind(root.right);
        max = Math.max(max, right + left);
        return Math.max(left + 1, right + 1);
    } 

    public int diameterOfBinaryTree(TreeNode root) {
        recursiveFind(root);
        return max;
    }
}
