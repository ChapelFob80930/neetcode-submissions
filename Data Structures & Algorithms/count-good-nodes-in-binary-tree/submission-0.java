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
    public int goodNodes(TreeNode root) {
        return dfs(root, root.val);
    }

    public int dfs(TreeNode root, int maxVal){
        if(root==null){
            return 0;
        }

        int isMax = (root.val>=maxVal)?1:0;
        maxVal = Math.max(root.val, maxVal);
        isMax += dfs(root.left, maxVal);
        isMax += dfs(root.right, maxVal);

        return isMax;
    }
}