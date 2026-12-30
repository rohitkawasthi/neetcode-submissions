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
        while(root != null && root != p && root != q) {
            if(root.val < p.val && root.val < q.val) {
                root = root.right;
            } else
                if(root.val > p.val && root.val > q.val) {
                    root = root.left;
                } else {
                    return root;
                }
        }
        return root;
    }
}