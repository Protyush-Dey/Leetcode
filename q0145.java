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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> arr = new ArrayList<Integer>();
        traversal(arr,root);
        return arr;
    }
    public void traversal(List<Integer> arr, TreeNode root){
        if(root==null)return;
        traversal(arr,root.left);
        traversal(arr,root.right);
        arr.add(root.val);
        return;
    }
}
