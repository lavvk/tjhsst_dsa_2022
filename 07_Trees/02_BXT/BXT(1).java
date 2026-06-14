// Name: Lavanya Krishna
// Date: 02/09/2023
/*  Represents a binary expression tree.
 *  The BXT builds itself from postorder expressions. It can
 *  evaluate and print itself.  Also prints inorder and postorder strings. 
 */
 
import java.util.*;

public class BXT {
    public static final String operators = "+ - * / % ^ !";
    private TreeNode root;

    public BXT() {
        root = null;
    }

    public TreeNode getRoot() {  // for Codepost
        return root;
    }

    public void buildTree(String str) {
        Stack<TreeNode> exp = new Stack<TreeNode>();
        for (String x : str.split(" ")) {
            if (isOperator(x)) {
                if (x.equals("!")) {
                    TreeNode temp = new TreeNode(x, null, exp.pop());
                    exp.push(temp);
                } else {
                    TreeNode right = exp.pop();
                    TreeNode left = exp.pop();
                    TreeNode temp = new TreeNode(x, left, right);
                    exp.push(temp);
                }
            } else {
                exp.push(new TreeNode(x));
            }
        }
        root = exp.pop();
    }

    public double evaluateTree() {
        return evaluateNode(root);
    }

    private double evaluateNode(TreeNode t) {
        if (t == null) {
            return -100;
        }
        String operand = t.getValue() + "";
        if (isOperator(operand)) {
            if (operand.equals("!")) {
                return computeFactorial(evaluateNode(t.getRight()));
            } else if (operand.equals("^")) {
                return computeExponentiation(evaluateNode(t.getRight()), evaluateNode(t.getLeft()));
            } else {
                return computeTerm(operand, evaluateNode(t.getRight()), evaluateNode(t.getLeft()));
            }
        } else {
            return Double.parseDouble(operand);
        }
    }

    private double computeTerm(String s, double a, double b) {
        if (s.equals("/")) {
            return a / b;
        } else if (s.equals("*")) {
            return a * b;
        } else if (s.equals("+")) {
            return a + b;
        } else if (s.equals("-")) {
            return a - b;
        } else {
            return a % b;
        }
    }

    private double computeFactorial(double a) {
        int intA = (int) a;
        double result = 1;
        for (int i = 2; i <= intA; i++) {
            result *= i;
        }
        return result;
    }

    private double computeExponentiation(double a, double b) {
        double result = 1;
        for (int i = 1; i <= b; i++) {
            result *= a;
        }
        return result;
    }

    private boolean isOperator(String s) {
        String operands = "/*+-%^!";
        return operands.contains(s);
    }

    public String display() {
        return display(root, 0);
    }

    private static String display(TreeNode t, int level) {
        // turn your head towards left shoulder visualize tree
        String toRet = "";
        if (t == null)
            return "";
        toRet += display(t.getLeft(), level + 1); // recurse right
        for (int k = 0; k < level; k++)
            toRet += "\t";
        toRet += t.getValue() + "\n";
        toRet += display(t.getRight(), level + 1); // recurse left
        return toRet;
    }

    public String inorderTraverse() {
        return inorderTraverse(root);
    }
   
   private  String inorderTraverse(TreeNode t)
   {
      if(t==null)
         return "";
      return inorderTraverse(t.getRight()) + t.getValue() + " "+ inorderTraverse(t.getLeft());
   }
   
   public String preorderTraverse()
   {
      return preorderTraverse(root);
   }
   
   private String preorderTraverse(TreeNode root)
   {
      if(root==null)
         return "";
      return root.getValue() + " " +preorderTraverse(  root.getRight()) + preorderTraverse(root.getLeft());
   
   }

   
  /* extension */
 public String inorderTraverseWithParentheses()
{
   return inorderTraverseWithParentheses(root);
}

private String inorderTraverseWithParentheses(TreeNode t)
{
   if (t == null) {
      return "";
   }
   if (isOperator((String)t.getValue())) {
      return "(" + inorderTraverseWithParentheses(t.getRight()) + " " + t.getValue() + " " + inorderTraverseWithParentheses(t.getLeft()) + ")";
   } else {
      return t.getValue() + "";
   }
}
}




