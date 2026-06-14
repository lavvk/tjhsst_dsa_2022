//Name: 
//Date:

interface BSTinterface
{
   public int size();
   public TreeNode getRoot();
   public boolean contains(String obj);
   public void add(String obj);           //does not balance
   //public void addBalanced(String obj);  //AVL
   //public void remove(String obj);       //BST with remove
   //public void removeBalanced(String obj); //extra lab 
   public String min();
   public String max();
   public String display();
   public String toString();
}

/*******************
Represents a binary search tree holding Strings. 
Implements (most of) BSTinterface, above. 
The recursive methods all have a public method calling a private helper method. 
Copy the display() method from TreeLab. 
**********************/
class BST implements BSTinterface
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
     
   }
   public TreeNode getRoot()   //accessor method
   {
   
   }
   /***************************************
   @param s -- one string to be inserted
   ****************************************/
   public void add(String s) 
   {
      
   }
   private TreeNode add(TreeNode t, String s) //recursive helper method
   {      
   
   }
     /*************************
      Copy the display() method from TreeLab. 
      **********************/
   public String display()
   {
      
   }
   private String display(TreeNode t, int level) //recursive helper method
   {
   
   }
   
   public boolean contains( String obj)
   {
      
   }
   private boolean contains(TreeNode t, String x) //recursive helper method
   {
   
   }
   
   public String min()
   {
      
   }
   private String min(TreeNode t)  //use iteration
   {
      
   }
   
   public String max()
   {
      
   }
   private String max(TreeNode t)  //recursive helper method
   {
      
   }
   
   public String toString()
   {
      
   }
   private String toString(TreeNode t)  //an in-order traversal.  Use recursion.
   {
   
   }
}
