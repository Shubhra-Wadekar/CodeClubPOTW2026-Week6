class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
       root=delete(root,key);
       return root;
    }

    private TreeNode delete(TreeNode root,int key){
        if(root==null)return null;
        if(root.val==key){
           if(root.left==null&&root.right==null){
            return null;
           }
           else if(root.right==null)return root.left;
           else if(root.left==null)return root.right;
           else{
             TreeNode trav=root.right;
             while(trav.left!=null)trav=trav.left;
             root.val=trav.val;
             root.right=delete(root.right,root.val);

           }
        }

        else if(root.val>key){
            root.left=delete(root.left,key);
        }
        else root.right=delete(root.right,key);

        return root;
    }
}
