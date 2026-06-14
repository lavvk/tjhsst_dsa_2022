// Name: Lavanya Krishna
// Date: 3/7/23 period 4

interface BST_Generic_interface<E>
{
   public int size();
   public TreeNode<E> getRoot() ;
   public boolean contains(E obj);
   public void add(E obj);         //does not balance
   public void addBalanced(E obj); //AVL
   public void remove(E obj);      //does not balance
   public E min();
   public E max();
   public String display();
   public String toString();
}

/*******************
Copy your BST code.  Implement generics.
If you skipped remove() and/or addBalanced(), just leave the method bodies empty.
**********************/
public class BST_Generic<E extends Comparable<E>> implements BST_Generic_interface<E>
{
   private TreeNode<E> root;
   private int size;
   public BST_Generic()
   {
      root = null;
      size = 0;
   }
   public int size()
   {
      return size;
   }
   public TreeNode<E> getRoot()   //accessor method
   {
      return root;
   }

   /***************************************
   @param s -- one string to be inserted
   ****************************************/
   public void add(E s)  {
      root = add(root,s);
      size++;
   }
   private TreeNode<E> add(TreeNode<E> t, E s) {      
      if(t == null)
         return new TreeNode(s, null,null);
      if(s.compareTo(t.getValue()) <= 0)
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
   private String display(TreeNode<E> t, int level)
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
      
   public boolean contains(E target)   {
      return contains(root,target);
   }
   private boolean contains(TreeNode<E> t, E x) //recursive helper method
   {
      if(t==null)
         return false;
      if(x.compareTo(t.getValue() ) < 0)
         return contains(t.getLeft(),x);
      if(x.compareTo(t.getValue() ) > 0)
         return contains(t.getRight(), x) ;
      return true;
   }  
   public E min()
   {
      return min(root);
   }
   private E min(TreeNode<E> t)  //use iteration
   {
      if(t == null)
         return null;
      while(t.getLeft() != null)
         t=t.getLeft();
      return t.getValue();
   }
   
   public E max()
   {
      return max(root);
   }
   private E max(TreeNode<E> t)  //recursive helper method
   {
      if(t == null)
         return null;
      if(t.getRight() == null)
         return t.getValue();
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

   public void remove(E target)
   {
      if(root == null) 
         return;
      root = remove(root,target);
   }
   private TreeNode remove(TreeNode<E> t, E target)
   {
      if(target.equals((String)t.getValue())){
         if(t.getLeft()!= null && t.getRight() != null){
            TreeNode<E> p = t;
            TreeNode<E> q = t.getLeft();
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
      else if(target.compareTo(t.getValue()) <0)
         t.setLeft(remove(t.getLeft(),target));
      else 
         t.setRight(remove(t.getRight(),target));
      return t;
   }

  
   /*  start the addBalanced methods */
   
   private int calcBalance(TreeNode<E> current) {
      int rightHeight = height(current.getRight());
      int leftHeight = height(current.getLeft());
      return rightHeight - leftHeight;
   }

   private int height(TreeNode<E> t) {
      if (t == null) {
         return 0;
      }
      int leftHeight = height(t.getLeft());
      int rightHeight = height(t.getRight());
      return Math.max(leftHeight, rightHeight) + 1;
   }

   public void addBalanced(E value) {
      add(value);
      root = balanceTree(root);
   }

   private TreeNode balanceTree(TreeNode<E> current) {
      if (current == null) {
         return null;
      }
      int num = calcBalance(current);
      if (num > 1) {
         if (calcBalance(current.getRight()) < 0) {
            current.setRight(rightRotation(current.getRight()));
         }
         current = leftRotation(current);
      }
      else if (num < -1) {
         if (calcBalance(current.getLeft()) > 0) {
            current.setLeft(leftRotation(current.getLeft()));
         }
         current = rightRotation(current);
      }
      current.setLeft(balanceTree(current.getLeft()));
      current.setRight(balanceTree(current.getRight()));
      return current;
   }

   private TreeNode leftRotation(TreeNode<E> current) {
      TreeNode newRoot = current.getRight();
      current.setRight(newRoot.getLeft());
      newRoot.setLeft(current);
      return newRoot;
   }

   private TreeNode rightRotation(TreeNode<E> current) {
      TreeNode newRoot = current.getLeft();
      current.setLeft(newRoot.getRight());
      newRoot.setRight(current);
      return newRoot;
   }

   private TreeNode leftRightRotation(TreeNode<E> current) {
      current.setLeft(leftRotation(current.getLeft()));
      return rightRotation(current);
   }

   private TreeNode rightLeftRotation(TreeNode<E> current) {
      current.setRight(rightRotation(current.getRight()));
      return leftRotation(current);
   }
}


/*******************
  Copy your TreeNode code.  Implement generics.
**********************/
class TreeNode<E>
{
   private E value; 
   private TreeNode<E> left, right;
   
   public TreeNode(E initValue)
   { 
      value = initValue; 
      left = null; 
      right = null; 
   }
   
   public TreeNode(E initValue, TreeNode<E> initLeft, TreeNode<E> initRight)
   { 
      value = initValue; 
      left = initLeft; 
      right = initRight; 
   }
   
   public E getValue()
   { 
      return value; 
   }
   
   public TreeNode<E> getLeft() 
   { 
      return left; 
   }
   
   public TreeNode<E> getRight() 
   { 
      return right; 
   }
   
   public void setValue(E theNewValue) 
   { 
      value = theNewValue; 
   }
   
   public void setLeft(TreeNode<E> theNewLeft) 
   { 
      left = theNewLeft;
   }
   
   public void setRight(TreeNode<E> theNewRight)
   { 
      right = theNewRight;
   }
}

