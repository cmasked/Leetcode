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
    boolean var=true;
    public boolean isBalanced(TreeNode root) {

        balance(root);
        return var;
    }

        

        int balance(TreeNode node){
            if(node==null){
                return 0;
            }
            int left=balance(node.left);
            int right=balance(node.right);
            if(Math.abs(left-right)>1){
                var=false;
            }
            return 1+Math.max(left,right);
            
            
        }
        
    
}