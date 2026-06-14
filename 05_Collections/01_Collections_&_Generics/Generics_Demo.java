//name: ________Lavanya Krishna___________________  date: __01/03/2023_______pd: ____4th________
import java.util.*;

public class Generics_Demo
{
   public static void main(String[] args)
   {
   /*************  non-generic data structures **********************/
   
      List myList = new ArrayList();          //old style, non-generic
      myList.add("this is a string");         //put a String in the arrayList
      // String str = myList.get(0);           //error: _incompatible types___________________________________________
      
      Object obj = myList.get(0);//Fix it.
      
      String s1 = (String) obj; //Fix it by casting.
      
      String s2 = "" + obj;//another way to cast.
      
      String s3 = String.valueOf(obj); //Stack Overflow's way to change obj to a String
      
      String s4 = obj.toString(); //every Object has a toString()
      System.out.println(s1+s2+s3+s4);
   
      List theList = new ArrayList();         //old style, non-generic
      theList.add(3);                         //put an int in the arrayList    
      //int x = theList.get(0);          //error: _incompatible types____________________________________
      
      Object xx = theList.get(0); //Fix it.
   
      int x1 = (int)xx; //Fix it by casting.
      
      int x2 = Integer.valueOf(xx.toString()); //Stack Overflow's way to change obj to an Integer
      
      int x = Integer.parseInt(xx.toString()); //every Object has a toString()
     
      int square1 = x * x;                  // it behaves like an Integer
      System.out.println( square1 );
      
      
    /*************  generic data structures  **********************/  
     
      List<String> stringList = new ArrayList<>();  // ArrayList<E>
      stringList.add("this is a string");
      String str2 = stringList.get(0);       //it "remembers" the data is a String
      String str3 = str2.substring(1,2);     //all String methods are available without casting
      System.out.println( str3 );
      
      LinkedList<Integer> ints = new LinkedList<>();  // LinkedList<E>
      ints.add(3);
      Integer y = ints.getFirst();          //it "remembers" the data is an Integer
      Integer square = y * y;               //no need to cast
      System.out.println( square );
   
   /*************  ListNode  **********************/   
   
      ListNode<Integer> s = new ListNode<>(4, null);   //uses the generic ListNode<E>, see below
      ListNode<Integer> t = new ListNode<>(5, s);
      Integer num = t.getNext().getValue();            //what type does getNext() return?
      Integer sq = num * num;                    
      System.out.println( sq );
   }


   static class ListNode<E>     //write the generic ListNode<E> class
   {
   /*  two private fields  */
      private E value;
      private ListNode<E> next;     
      
   /* one two-arg constructor  */
      public ListNode(E v, ListNode<E> n)
      { 
         value = v;
         next = n;  
      }      
         
      
   /*  2 accessor methods   */       
      public E getValue() { 
         return value;}
      public ListNode<E> getNext() { 
         return next; }
   
     /*  2 modifier methods  */        
      public void setValue(E v){ value = v; }
      public void setNext(ListNode<E> n) { next = n; } 
    
   }
}
