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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result=new ArrayList<>();
        if(root==null){
            return result;
        }
        
        Deque<TreeNode> q=new LinkedList<>();
        q.add(root);
        boolean reverse=false;
        while(!q.isEmpty()){
            List<Integer> ans=new ArrayList<>();
            int size=q.size();
            for(int i=0;i<size;i++){
                if(!reverse){
                  TreeNode current=q.pollFirst();
                  ans.add(current.val);
                  if(current.left!=null){
                    q.addLast(current.left);
                  }
                  if(current.right!=null){
                   q.addLast(current.right);
                  }
                }
                if(reverse){
                  TreeNode current=q.pollLast();
                  ans.add(current.val);
                  if(current.right!=null){
                    q.addFirst(current.right);
                  }
                  if(current.left!=null){
                    q.addFirst(current.left);
                  }
                }
            }
            reverse=!reverse;
            result.add(ans);
        }
        return result;
    }
}