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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res  = new ArrayList<Integer>();
        traversal(res, root);
        return res;
    }
    public void traversal(List<Integer> arr, TreeNode root) {
        if(root==null) return;
        traversal(arr, root.left);
        arr.add(root.val);
        traversal(arr, root.right);
        return;
    }
}
