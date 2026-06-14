// Name: Lavanya Krisna
// Date: 01/19/2023
// period 4

import java.util.*;

public class PostfixEval
{
   public static final String operators = "+ - * / % ^ !";
   
   public static void main(String[] args)
   {
      System.out.println("Postfix  -->  Evaluate");
      ArrayList<String> postfixExp = new ArrayList<String>();
      /*  build your list of expressions here  */
      
        
   
      
      for( String pf : postfixExp )
      {
         System.out.println(pf + "\t\t" + eval(pf));
      }
   }
   
   public static double eval(String pf)
   {
      List<String> postfixParts = new ArrayList<String>(Arrays.asList(pf.split(" ")));
      /*  enter your code here  */
      Stack<Double> stk = new Stack<Double>();
      for(int i = 0; i <postfixParts.size(); i++){
         if(isOperator(postfixParts.get(i)) == false){
            stk.push(Double.parseDouble(postfixParts.get(i)));
         }
         else if(!postfixParts.get(i).equals("!")){
            double x = eval(stk.pop(), stk.pop(), postfixParts.get(i));
            stk.push(x);
         }
         else{ // because factorial only needs one number)
            double y = factorial(stk.pop(),"!");
            stk.push(y);
         
         }
      
      } 
      return stk.pop();         
   }
   
   public static double eval(double b, double a, String op)
   {
      for(int i = 0; i < op.length(); i ++){
         if(operators.contains(Character.toString(op.charAt(i)))){
            if(Character.toString(op.charAt(i)).equals("+")){
               return a + b;
            }
            else if(Character.toString(op.charAt(i)).equals("-")){
               return a - b;
            }
            else if(Character.toString(op.charAt(i)).equals("*")){
               return a * b;
            }
            else if(Character.toString(op.charAt(i)).equals("/")){
               return a / b;
            }
            else if(Character.toString(op.charAt(i)).equals("%")){
               return a % b;
            }
            else if(Character.toString(op.charAt(i)).equals("^")){
               if(b==0)
                  return 1;
               else if(a == 0)
                  return 0;
               else
                  return a * eval(b-1,a,"^");
            }
               
         }
      }
      return -1; // to compile
   }
   
   public static double factorial(double a, String exclam)
   {
      if(a ==0)
         return 1.0;
      else
         return a * factorial (a -1, exclam);         
   }
   public static boolean isOperator(String op)
   {
      if(operators.contains(op)){
         return true;
      }
      else{
         return false; 
      }  
   }
}

/**********************************************
Postfix  -->  Evaluate
 3 4 5 * +		23
 3 4 * 5 +		17
 10 20 + -6 6 * +		-6
 3 4 + 5 6 + *		77
 3 4 5 + * 2 - 5 /		5
 8 1 2 * + 9 3 / -		7
 2 3 ^		8
 20 3 %		2
 21 3 %		0
 22 3 %		1
 23 3 %		2
 5 !		120
 1 1 1 1 1 + + + + !		120
 
 
 *************************************/