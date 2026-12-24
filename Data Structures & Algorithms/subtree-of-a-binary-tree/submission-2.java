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


// 
//


class Solution {  
    boolean found = false;
    List<TreeNode> rootOfSubtreeInTreeList = new ArrayList<>(); ;

    public void findRoot(TreeNode root, TreeNode subRoot){
        if(root == null) return;
        if(root.val == subRoot.val) {
            rootOfSubtreeInTreeList.add(root);
        }
        findRoot(root.left, subRoot);
        findRoot(root.right, subRoot);

    }

    public void isSubtreeChecker(TreeNode rootInTree, TreeNode subRoot){
        if((rootInTree == null && subRoot == null) || found == false) return;
        if(rootInTree == null || subRoot == null || rootInTree.val != subRoot.val){
            found = false;
            return;
        } 
        if(rootInTree == null) return;
        isSubtreeChecker(rootInTree.left, subRoot.left);
        isSubtreeChecker(rootInTree.right, subRoot.right);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) { 
        findRoot(root, subRoot);
        for(TreeNode r : rootOfSubtreeInTreeList){
            found = true;
            isSubtreeChecker(r, subRoot);
            if(found == true) break;
        }
        return found;
    }
}
