public List<Integer> inorderTraversal(TreeNode root) {
        ArrayList<Integer> in=new ArrayList<>();
        if(root==null)return in;
        
       inorder(in,root);
      
        return in;
    }

    void inorder(List<Integer> in,TreeNode root){
        if(root!=null){
            inorder(in,root.left);
            in.add(root.val);
            inorder(in,root.right);
        }
    }
