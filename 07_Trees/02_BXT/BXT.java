// Name: Lavanya Krishna
// Date: 02/20/2023
/*  Represents a binary expression tree.
 *  The BXT builds itself from postorder expressions. It can
 *  evaluate and print itself.  Also prints inorder and postorder strings.
 */

import java.util.*;

public class BXT
{
   public static final String operators = "+ - * / % ^ !";
   private TreeNode root;

   public BXT()
   {
      root = null;
   }
   public TreeNode getRoot()   //for Codepost
   {
      return root;
   }

   public void buildTree(String str)
   {
      Stack<TreeNode> stk = new Stack<TreeNode>();
      Scanner sc = new Scanner(str);
      while(sc.hasNext())
      {
         String tok = sc.next();
         if(isOperator(tok))
         {
            TreeNode right = stk.pop();
            TreeNode left = stk.pop();
            stk.push(new TreeNode(tok, left, right));
         }
         else
            stk.push(new TreeNode(tok, null, null));
      }
      root = stk.pop();
   }

   public double evaluateTree()
   {
      return evaluateNode(root);
   }

   private double evaluateNode(TreeNode t)  //recursive
   {
      if(t == null)
         return 0;
      String s = (String)t.getValue();
      if(!isOperator(s))
         return Double.parseDouble(s);
      double a = evaluateNode(t.getLeft());
      double b = evaluateNode(t.getRight());
      return computeTerm(s, a, b);
   }

   private double computeTerm(String s, double a, double b)
   {
      if(s.equals("+")) return a + b;
      if(s.equals("-")) return a - b;
      if(s.equals("*")) return a * b;
      if(s.equals("/")) return a / b;
      if(s.equals("%")) return a % b;
      if(s.equals("^")) return Math.pow(a, b);
      return 0;
   }

   private boolean isOperator(String s)
   {
      return operators.contains(s) && s.length() == 1;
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
      toRet += display(t.getRight(), level + 1); //recurse right
      for(int k = 0; k < level; k++)
         toRet += "\t";
      toRet += t.getValue() + "\n";
      toRet += display(t.getLeft(), level + 1); //recurse left
      return toRet;
   }

   public String inorderTraverse()
   {
      return inorderTraverse(root);
   }

   private  String inorderTraverse(TreeNode t)
   {
      if(t == null)
         return "";
      return inorderTraverse(t.getLeft()) + t.getValue() + " " + inorderTraverse(t.getRight());
   }

   public String preorderTraverse()
   {
      return preorderTraverse(root);
   }

   private String preorderTraverse(TreeNode root)
   {
      if(root == null)
         return "";
      return root.getValue() + " " + preorderTraverse(root.getLeft()) + preorderTraverse(root.getRight());
   }

  /* extension */
   // public String inorderTraverseWithParentheses()
   // {
      // return inorderTraverseWithParentheses(root);
   // }
//
   // private String inorderTraverseWithParentheses(TreeNode t)
   // {
      // return "";
   // }
}
