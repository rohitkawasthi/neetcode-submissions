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

        List<TreeNode> pathP = findPath(root, p);
        List<TreeNode> pathQ = findPath(root, q);

        int minLen = Math.min(pathP.size(), pathQ.size());
        while(minLen-->=0) {
            if(pathP.get(minLen) == pathQ.get(minLen)) {
                break;
            }
        }
        return pathP.get(minLen);
    }
    
    private List<TreeNode> findPath(TreeNode root, TreeNode search) {
        List<TreeNode> path = new ArrayList<>();
        dfs(root, search, path);
        return path;
    }

    private boolean dfs(TreeNode root, TreeNode search, List<TreeNode> path) {
        if(root == null) {
            return false;
        }
        path.add(root);
        if(root == search) {
            return true;
        }
        if(dfs(root.left, search, path)) {
            return true;
        }
        if(dfs(root.right, search, path)) {
            return true;
        }
        path.remove(root);
        return false;
    }
}