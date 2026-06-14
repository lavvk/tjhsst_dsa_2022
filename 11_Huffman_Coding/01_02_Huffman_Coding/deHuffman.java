// Name: lavanya krishna              Date: may eleventh 2023 period : 4
import java.util.*;
import java.io.*;
public class deHuffman
{
   public static void main(String[] args) throws IOException
   {
      Scanner keyboard = new Scanner(System.in);
      System.out.print("\nWhat binary message (middle part)? ");
      String middlePart = keyboard.next();
      Scanner sc = new Scanner(new File("message."+middlePart+".txt")); 
      String binaryCode = sc.next();
      Scanner huffLines = new Scanner(new File("scheme."+middlePart+".txt")); 
      	
      TreeNode root = huffmanTree(huffLines);
      String message = dehuff(binaryCode, root);
      System.out.println(message);
      	
      sc.close();
      huffLines.close();
   }
   
   /*  
    To be consistent with the test in CodePost, 
    all the non-leaf nodes must store empty strings ("") 
    and each leaf node must store the letter as a String ("M").
    
    Do not store them as NULL and char!
    */  
   public static TreeNode huffmanTree(Scanner huffLines)
   {
      TreeNode root = new TreeNode("");
      while(huffLines.hasNextLine())
      {
         String line = huffLines.nextLine();
         if(line.length() == 0)
            continue;
         String letter = line.substring(0, 1);
         int colon = line.indexOf(":");
         String code = line.substring(colon + 1).trim();
         TreeNode cur = root;
         for(int i = 0; i < code.length(); i++)
         {
            if(code.charAt(i) == '0')
            {
               if(cur.getLeft() == null)
                  cur.setLeft(new TreeNode(""));
               cur = cur.getLeft();
            }
            else
            {
               if(cur.getRight() == null)
                  cur.setRight(new TreeNode(""));
               cur = cur.getRight();
            }
         }
         cur.setValue(letter);
      }
      return root;
   }

   public static String dehuff(String text, TreeNode root)
   {
      String result = "";
      TreeNode cur = root;
      for(int i = 0; i < text.length(); i++)
      {
         if(text.charAt(i) == '0')
            cur = cur.getLeft();
         else
            cur = cur.getRight();
         if(cur.getLeft() == null && cur.getRight() == null)
         {
            result += cur.getValue();
            cur = root;
         }
      }
      return result;
   }
}

 /* TreeNode class for the AP Exams */
class TreeNode
{
   private Object value; 
   private TreeNode left, right;
   
   public TreeNode(Object initValue)
   { 
      value = initValue; 
      left = null; 
      right = null; 
   }
   
   public TreeNode(Object initValue, TreeNode initLeft, TreeNode initRight)
   { 
      value = initValue; 
      left = initLeft; 
      right = initRight; 
   }
   
   public Object getValue()
   { 
      return value; 
   }
   
   public TreeNode getLeft() 
   { 
      return left; 
   }
   
   public TreeNode getRight() 
   { 
      return right; 
   }
   
   public void setValue(Object theNewValue) 
   { 
      value = theNewValue; 
   }
   
   public void setLeft(TreeNode theNewLeft) 
   { 
      left = theNewLeft;
   }
   
   public void setRight(TreeNode theNewRight)
   { 
      right = theNewRight;
   }
}
