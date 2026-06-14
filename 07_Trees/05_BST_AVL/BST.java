// Name: Lavanya Krishna
// Date: 03/05/2023

interface BSTinterface
{
   public int size();
   public TreeNode getRoot() ;
   public boolean contains(String obj);
   public void add(String obj);          //does not balance
   public void addBalanced(String obj);  //AVL
   public void remove(String obj);       //does not re-balance
   //public void removeBalanced(String obj); //extension
   public String min();
   public String max();
   public String display();
   public String toString();
}

public class BST implements BSTinterface
{
   /*  copy your BST code  here  */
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
   public TreeNode getRoot()
   {
      return root;
   }
   public void add(String s)
   {
      root = add(root, s);
      size++;
   }
   private TreeNode add(TreeNode t, String s)
   {
      if(t == null)
         return new TreeNode(s, null, null);
      if(s.compareTo((String)t.getValue()) <= 0)
         t.setLeft(add(t.getLeft(), s));
      else
         t.setRight(add(t.getRight(), s));
      return t;
   }
   public String display()
   {
      return display(root, 0);
   }
   private String display(TreeNode t, int level)
   {
      String toRet = "";
      if(t == null)
         return "";
      toRet += display(t.getRight(), level + 1);
      for(int k = 0; k < level; k++)
         toRet += "\t";
      toRet += t.getValue() + "\n";
      toRet += display(t.getLeft(), level + 1);
      return toRet;
   }
   public boolean contains(String obj)
   {
      return contains(root, obj);
   }
   private boolean contains(TreeNode t, String x)
   {
      if(t == null)
         return false;
      if(x.compareTo((String)t.getValue()) < 0)
         return contains(t.getLeft(), x);
      if(x.compareTo((String)t.getValue()) > 0)
         return contains(t.getRight(), x);
      return true;
   }
   public String min()
   {
      return min(root);
   }
   private String min(TreeNode t)
   {
      if(t == null)
         return null;
      while(t.getLeft() != null)
         t = t.getLeft();
      return (String)t.getValue();
   }
   public String max()
   {
      return max(root);
   }
   private String max(TreeNode t)
   {
      if(t == null)
         return null;
      if(t.getRight() == null)
         return (String)t.getValue();
      return max(t.getRight());
   }
   public String toString()
   {
      return toString(root);
   }
   private String toString(TreeNode t)
   {
      if(t == null)
         return "";
      String toRet = toString(t.getLeft());
      toRet += t.getValue() + " ";
      toRet += toString(t.getRight());
      return toRet;
   }
   public void remove(String target)
   {
      root = remove(root, target);
      size--;
   }
   private TreeNode remove(TreeNode current, String target)
   {
      int c = target.compareTo((String)current.getValue());
      if(c < 0)
      {
         current.setLeft(remove(current.getLeft(), target));
         return current;
      }
      if(c > 0)
      {
         current.setRight(remove(current.getRight(), target));
         return current;
      }
      if(current.getLeft() == null)
         return current.getRight();
      if(current.getRight() == null)
         return current.getLeft();
      String minRight = min(current.getRight());
      current.setValue(minRight);
      current.setRight(remove(current.getRight(), minRight));
      return current;
   }


   /*  start the addBalanced methods */
   private int calcBalance(TreeNode current) //height to right minus
   {                                    //height to left
      if(current == null)
         return 0;
      return height(current.getRight()) - height(current.getLeft());
   }

   private int height(TreeNode current)   //from TreeLab
   {
      if(current == null)
         return 0;
      return 1 + Math.max(height(current.getLeft()), height(current.getRight()));
   }

   public void addBalanced(String value)
   {
      add(value);
      root = balanceTree( root );   // for an AVL tree. Put in the arguments you want.
   }
   private TreeNode balanceTree( TreeNode current )  //recursive.  Whatever makes sense.
   {
      if(current == null)
         return null;
      current.setLeft(balanceTree(current.getLeft()));
      current.setRight(balanceTree(current.getRight()));
      int bal = calcBalance(current);
      if(bal > 1)
      {
         if(calcBalance(current.getRight()) < 0)
            current.setRight(rotateRight(current.getRight()));
         return rotateLeft(current);
      }
      if(bal < -1)
      {
         if(calcBalance(current.getLeft()) > 0)
            current.setLeft(rotateLeft(current.getLeft()));
         return rotateRight(current);
      }
      return current;
   }

   // 4 rotation helper methods
   private TreeNode rotateLeft(TreeNode t)
   {
      TreeNode x = t.getRight();
      t.setRight(x.getLeft());
      x.setLeft(t);
      return x;
   }

   private TreeNode rotateRight(TreeNode t)
   {
      TreeNode x = t.getLeft();
      t.setLeft(x.getRight());
      x.setRight(t);
      return x;
   }

}
