// Name: lavanya krishna
// Date: 02232023
// period 4

interface BSTinterface
{
   public int size();
   public TreeNode getRoot();
   public boolean contains(String target);
   public void add(String target);           //does not balance
   //public void addBalanced(String target);  //AVL
   public void remove(String target);    
   //public void removeBalanced(String target); //extra lab
   public String min();
   public String max();
   public String display();
   public String toString();
}

/*******************
BST. Implement the remove() method.
Test it with BST_Remove_Driver.java
**********************/
public class BST implements BSTinterface
{
   private TreeNode root;
   private int size;
   public BST()
   {
      root = null;
      size = 0;
   }
   public int size()
   {
      return size;
   }
   public TreeNode getRoot()   //accessor method
   {
      return root;
   }

   /***************************************
   @param s -- one string to be inserted
   ****************************************/
   public void add(String s) 
   {
      root = add(root,s);
      size++;
   }
   private TreeNode add(TreeNode t, String s) //recursive helper method
   {      
      if(t == null)
         return new TreeNode(s, null,null);
      if(s.compareTo((String)t.getValue()) <= 0)
         t.setLeft(add(t.getLeft(),s));
      else
         t.setRight(add(t.getRight(),s));
      return t;
   }
     /*************************
      Copy the display() method from TreeLab. 
      **********************/
   public String display()
   {
      return display(root,0);
   }
   private String display(TreeNode t, int level)
   {
      String toRet = "";
      if(t == null)
         return "";
      toRet += display(t.getRight(), level + 1); //recurse right
      for(int k = 0; k < level; k++)
         toRet += "\t";
      toRet += t.getValue() + "\n";
      toRet += display(t.getLeft(), level + 1); //recurse left
      return toRet;
   }
      
   public boolean contains(String target)
   {
      return contains(root,target);
   }
   private boolean contains(TreeNode t, String x) //recursive helper method
   {
      if(t==null)
         return false;
      if(x.compareTo((String)t.getValue() ) < 0)
         return contains(t.getLeft(),x);
      if(x.compareTo((String)t.getValue() ) > 0)
         return contains(t.getRight(), x) ;
      return true;
   }  
   public String min()
   {
      return (String)min(root);
   }
   private String min(TreeNode t)  //use iteration
   {
      if(t == null)
         return null;
      while(t.getLeft() != null)
         t=t.getLeft();
      return (String)t.getValue();
   }
   
   public String max()
   {
      return (String)max(root);
   }
   private String max(TreeNode t)  //recursive helper method
   {
      if(t == null)
         return null;
      if(t.getRight() == null)
         return (String)t.getValue();
      return max(t.getRight());
   
   }
   
   public String toString()
   {
      return (String)toString(root);
   }
   private String toString(TreeNode t)  //an in-order traversal.  Use recursion.
   {
      if (t == null)
         return "";
      String toRet = toString(t.getLeft());
      toRet += t.getValue() + " ";
      toRet += toString(t.getRight());
      return toRet;
   }

   public void remove(String target)
   {
      if(root == null) 
         return;
      root = remove(root,target);
   }
   private TreeNode remove(TreeNode t, String target)
   {
      if(target.equals((String)t.getValue())){
         if(t.getLeft()!= null && t.getRight() != null){
            TreeNode p = t;
            TreeNode q = t.getLeft();
            while(q.getRight()!= null){
               p=q;
               q = q.getRight();}
            t.setValue(q.getValue());
            if(p==t) 
               t.setLeft(q.getLeft());
            else 
               p.setRight(q.getLeft());
            return t;
         } 
         else if(t.getLeft() != null) 
            return t.getLeft();
         else if(t.getRight() != null) 
            return t.getRight();
         else 
            return null;
           
         
      } 
      else if(target.compareTo((String) t.getValue()) <0)
         t.setLeft(remove(t.getLeft(),target));
      else 
         t.setRight(remove(t.getRight(),target));
      return t;
   }
}