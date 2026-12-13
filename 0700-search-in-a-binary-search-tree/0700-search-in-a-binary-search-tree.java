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
    public TreeNode BSThelp(TreeNode root,int val){
        TreeNode curr = root;
        int vall = val;
       // while( curr != null){
            if(curr == null){
                return null;
            }else
            if(curr.val == vall){
                return curr;
            }else if(curr.val > vall){
              return BSThelp(curr.left,vall);
            }else{
               return  BSThelp(curr.right,vall);
            }
       // }
    }
    public TreeNode searchBST(TreeNode root, int val) {
        return BSThelp(root,val);
    }
}