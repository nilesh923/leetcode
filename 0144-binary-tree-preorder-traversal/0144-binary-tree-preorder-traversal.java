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
    public List<Integer> preorderTraversal(TreeNode root) {
        Stack<TreeNode> stk = new Stack<>();
        List<Integer> out = new ArrayList<Integer>();
        if(root == null)
        return out;
        
        stk.push(root);
        while(!stk.isEmpty()){
            TreeNode nde = stk.pop();
            out.add(nde.val);
            if(nde.right != null){
                stk.push(nde.right);

            }
            if(nde.left != null){
                stk.push(nde.left);
            }
        }
    return out;
    }
}