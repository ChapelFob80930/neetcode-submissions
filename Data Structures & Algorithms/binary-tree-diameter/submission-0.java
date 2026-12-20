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
    public int diameterOfBinaryTree(TreeNode root) {
        int[] res = new int[1];
        dfs(root, res);
        return res[0];
    }

    public int dfs(TreeNode root, int[] temp){
        if(root == null){
            return 0;
        }

        int l = 0;
        int r = 0;

        l = dfs(root.left, temp);
        r = dfs(root.right, temp);

        temp[0] = Math.max(temp[0], l+r);

        return 1+Math.max(l,r);
    }
}
