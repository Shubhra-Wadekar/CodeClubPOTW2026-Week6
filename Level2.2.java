class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode trav=root;
        while(trav!=null){
             if(trav.val==p.val||trav.val==q.val)return trav;
             if((trav.val<p.val&&trav.val>q.val)||(trav.val<q.val&&trav.val>p.val))return trav;
             else if(trav.val>p.val)trav=trav.left;
             else trav=trav.right;
        }

        return null;
    }
}
