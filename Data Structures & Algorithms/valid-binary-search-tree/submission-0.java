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
    List<Integer> preorderValues = new ArrayList<>();
    public void inorderTraversal(TreeNode root){
        if(root == null) return;
        inorderTraversal(root.left);
        preorderValues.add(root.val);
        inorderTraversal(root.right);
    }
    public boolean isValidBST(TreeNode root) {
        inorderTraversal(root);
        for(int i = 1; i < preorderValues.size(); i++){
            if(preorderValues.get(i) <= preorderValues.get(i - 1)) return false;
        }
        return true;
    }
}
