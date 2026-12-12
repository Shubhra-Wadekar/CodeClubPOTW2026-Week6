class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
          List<List<Integer>> ans=new ArrayList<>();
        if(root==null)return ans; 
        int dir=1;
        Deque<TreeNode> q=new ArrayDeque<>();
      
        q.addFirst(root);
        while(root!=null&&!q.isEmpty()){
            List<Integer> a=new ArrayList<>();
          if(dir==1){
            int size=q.size();
            for(int i=0;i<size;i++){
              a.add(q.peekFirst().val);
              TreeNode curr=q.pollFirst();
              if(curr.left!=null)q.addLast(curr.left);
               if(curr.right!=null)q.addLast(curr.right);
            }
            dir=-1;
          }
          else{
             int size=q.size();
            for(int i=0;i<size;i++){
              a.add(q.peekLast().val);
              TreeNode curr=q.pollLast();
               if(curr.right!=null)q.addFirst(curr.right);
              if(curr.left!=null)q.addFirst(curr.left);
              
            }
            dir=1;
          }
          ans.add(a);
        }

        return ans;
    }
}
