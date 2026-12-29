// Last updated: 30/12/2026, 02:08:45
1/**
2 * Definition for a binary tree node.
3 * public class TreeNode {
4 *     int val;
5 *     TreeNode left;
6 *     TreeNode right;
7 *     TreeNode() {}
8 *     TreeNode(int val) { this.val = val; }
9 *     TreeNode(int val, TreeNode left, TreeNode right) {
10 *         this.val = val;
11 *         this.left = left;
12 *         this.right = right;
13 *     }
14 * }
15 */
16class Solution {
17    boolean var=true;
18    public boolean isBalanced(TreeNode root) {
19
20        balance(root);
21        return var;
22    }
23
24        
25
26        int balance(TreeNode node){
27            if(node==null){
28                return 0;
29            }
30            int left=balance(node.left);
31            int right=balance(node.right);
32            if(Math.abs(left-right)>1){
33                var=false;
34            }
35            return 1+Math.max(left,right);
36            
37            
38        }
39        
40    
41}