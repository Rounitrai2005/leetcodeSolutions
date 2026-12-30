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
    public boolean isCousins(TreeNode root, int x, int y) {
        TreeNode xx = findNode(root, x);
        TreeNode yy = findNode(root, y);
        int lx = level(root, xx, 0);
        int ly = level(root, yy, 0);

        return lx != -1 && ly != -1
                && lx == ly
                && !isSibling(root, xx, yy);
    }

    public TreeNode findNode(TreeNode node, int x) {
        if (node == null) {
            return null;
        }
        if (node.val == x) {
            return node;
        }
        TreeNode n = findNode(node.left, x);
        if (n != null) {
            return n;
        }
        return findNode(node.right, x);
    }

    public boolean isSibling(TreeNode node, TreeNode x, TreeNode y) {
        if (node == null) {
            return false;
        }
        return (node.left == x && node.right == y)
                || (node.left == y && node.right == x)
                || isSibling(node.left, x, y)
                || isSibling(node.right, x, y);
    }
    public int level(TreeNode node, TreeNode x, int level) {
        if (node == null) {
            return -1;
        }
        if (node == x) {
            return level;
        }
        int l = level(node.left, x, level + 1);
        if (l != -1) {
            return l;
        }
        return level(node.right, x, level + 1);
    }
}