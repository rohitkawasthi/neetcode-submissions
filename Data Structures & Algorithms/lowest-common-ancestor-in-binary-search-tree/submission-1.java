/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }

 List<TreeNode> findPath(TreeNode x)

 pathP = findPath(p)
 pathQ = findPath(q)

 two pointers approach - start from the end 
 end = min(pathPLen, pathQLen)

 if same at any point then return that - there won't be any case where not matching

 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || root == p || root == q) {
            return root;
        }
        TreeNode left = null;
        if(p.val < root.val || q.val < root.val) {
            left = lowestCommonAncestor(root.left, p, q);
        }
        TreeNode right = null;
        if(p.val > root.val || q.val > root.val) {
            right = lowestCommonAncestor(root.right, p, q);
        }

        if(left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }
}