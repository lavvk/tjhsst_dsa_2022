// Name: Lavanya Krishna
// Date: 01/23/2023
// period 4
//uses PostfixEval

import java.util.*;
public class InfixPostfixEval
{
   public static final String LEFT  = "([{<";
   public static final String RIGHT = ")]}>";
   public static final String operators = "+ - * / % ^ !";
   
   public static void main(String[] args)
   {
      System.out.println("Infix  \t-->\tPostfix\t\t-->\tEvaluate");
      /*build your list of Infix expressions here  */
      List<String> infixExp = new ArrayList<>();
   //    infixExp.add("8 + 3 * 9 - 8 / 2");
    //  infixExp.add("3 + 4 * 5"); 
      //infixExp.add("3 * 4 + 5");  
      infixExp.add("( -5 + 15 ) - 6 / 3");
      infixExp.add("( 3 + 4 ) * ( 5 + 6 )");  
      infixExp.add("( 3 * ( 4 + 5 ) - 2 ) / 5");  
      infixExp.add("8 + -1 * 2 - 9 / 3");
      infixExp.add("3 * ( 4 * 5 + 6 )");  
      infixExp.add("8 + 3 * 9 - 8 / 2");
      infixExp.add("3 + 4 * 5"); 
      infixExp.add("3 * 4 + 5");  
      infixExp.add("( -5 + 15 ) - 6 / 3");
      infixExp.add("( 3 + 4 ) * ( 5 + 6 )");  
      infixExp.add("( 3 * ( 4 + 5 ) - 2 ) / 5");  
      infixExp.add("8 + -1 * 2 - 9 / 3");
      infixExp.add("3 * ( 4 * 5 + 6 )");  
   
   
   
         
         
         
         
      for( String infix : infixExp )
      {
         String pf = infixToPostfix(infix);  //get the conversion to work first
         System.out.println(infix + "\t\t\t" + pf );  
       //  System.out.println(infix + "\t\t\t" + pf + "\t\t\t" + PostfixEval.eval(pf));  //PostfixEval must work!
      }
   }
   
   public static String infixToPostfix(String infix)
   {
      List<String> nums = new ArrayList<String>(Arrays.asList(infix.split(" ")));
            /* enter your code here  */
      Stack<String> stk = new Stack<String>();
      String finstr = "";
      for(int i = 0; i < nums.size(); i++){
         String var = nums.get(i) + "";
         if(!operators.contains(var) && !LEFT.contains(var) && !RIGHT.contains(var)) { // so if its a number
            finstr += var + " ";
            //stk.push(var);
         }
         else if(LEFT.contains(var)){
            stk.push(var);}
         else if(RIGHT.contains(var)){
            while(!LEFT.contains(stk.peek())){
               finstr += stk.pop() + " ";
            }
            stk.pop();
         }        
         else { // if its an operator
            if(stk.isEmpty()){
               stk.push(var);
            }
            
            else if (!LEFT.contains(stk.peek()) && !isStrictlyLower(stk.peek(), var)){
               finstr += stk.pop() + " ";
            //   stk.push(var);
            }
            stk.push(var);
          //  break;
         }
            
         
      
      }
      //while(!stk.isEmpty())
         finstr+= stk.pop() + " " ;
      
      return finstr;
   }
   
   //enter your precedence method below
   public static boolean isStrictlyLower(String next, String top) {
      if (next.equals("+") || next.equals("-")) {
         return true;
      } else if (next.equals("*") || next.equals("/") || next.equals("^")) {
         return false;
      }
      return false;
   }
   
}


/********************************************

Infix  	-->	Postfix		-->	Evaluate
 5 - 1 - 1			5 1 - 1 -			3.0
 5 - 1 + 1			5 1 - 1 +			5.0
 12 / 6 / 2			12 6 / 2 /			1.0
 3 + 4 * 5			3 4 5 * +			23.0
 3 * 4 + 5			3 4 * 5 +			17.0
 1.3 + 2.7 + -6 * 6			1.3 2.7 + -6 6 * +			-32.0
 ( 33 + -43 ) * ( -55 + 65 )			33 -43 + -55 65 + *			-100.0
 8 + 1 * 2 - 9 / 3			8 1 2 * + 9 3 / -			7.0
 3 * ( 4 * 5 + 6 )			3 4 5 * 6 + *			78.0
 3 + ( 4 - 5 - 6 * 2 )			3 4 5 - 6 2 * - +			-10.0
 2 + 7 % 3			2 7 3 % +			3.0
 ( 2 + 7 ) % 3			2 7 + 3 %			0.0
      
***********************************************/