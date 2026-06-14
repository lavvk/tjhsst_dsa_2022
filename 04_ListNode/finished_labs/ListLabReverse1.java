// Name: Lavanya Krishna
// Date: 12/03/2022

/*****************************************
Demonstrates many ways to reverse a list made of ListNodes.
******************************************/
public class ListLabReverse1
{
   public static void main(String[] args)
   {
      ListNode head = new ListNode("hello", null);
      head = new ListNode("foo", head);
      head = new ListNode("boo", head);
      head = new ListNode("nonsense", head);
      head = new ListNode("computer",
         new ListNode("science",
         new ListNode("java",
         new ListNode("coffee", head))));
         
      System.out.print("print the original: \t\t\t\t");
      print(head);
         
      System.out.print("recur and print: \t\t\t\t\t");
      recurAndPrint(head);
      
      System.out.println();
      System.out.print("original is unchanged: \t\t\t\t");
      print(head);
      
      System.out.print("reverse by building a new list: \t");
      head = reverseBuildNew(head);
      print(head);      
      	
      System.out.print("iterate with 3 pointers:\t\t\t");
      head = iterateThreePointers(head);
      print(head);
      	
      System.out.print("recur with 2 pointers: \t\t\t\t");
      head = recurTwoPointers(null, head);
      print(head);
              
      System.out.print("recur with pointers and append: \t");
      head = recurPointersAppend(head);
      print(head);
      	
      System.out.print("Mind Bender reverse:\t\t\t\t\t");
      head = mindBender(head);
      print(head);
   }
   
   public static void print(ListNode head)
   {
      System.out.print("[");
      while(head != null)
      {
         System.out.print(head.getValue());
         head = head.getNext();
         if(head != null)
            System.out.print(", ");
      }
      System.out.println("]");
   }
   
	/*********************************************
	1. This approach doesn't actually reverse the list.  It only prints
	the list in reverse order.  recurAndPrint() prints the square 
	brackets and calls helper().  helper() is recursive.
	********************************************************/
   public static void recurAndPrint(ListNode h)
   {
      System.out.print("[");
      helper(h);
      System.out.print("]"); // this is for printing formatting being proper
   
   }
   
   private static void helper(ListNode p)
   {
      if(p != null)
         helper(p.getNext());
      if(p.getNext() != null)
         System.out.print(", ");
      else
         System.out.print(p.getValue());  
   }
   
   /*********************************************
	2. This iterative method (for or while) produces a copy of the 
	reversed list.	 For each node going forward, make a new node and 
	link it to the list.	The list will naturally be in reverse. 
	***********************************************************/
   public static ListNode reverseBuildNew(ListNode head) // use while keep looking untill next is null then attach neew node to list and keep going in reverse while copying list ok W
   {
      ListNode t = head; 
      ListNode node2 = ne LisNode(head.getNext().getValue(),head);
      head = head.getNext();
      while(head.getNext() != null)
         node2 = new ListNode(head.getNext().getValue(),node2); // change the value of the node and increment head by 1 
      return node2;
   }

   /*******************************************
	3a. This iterative method (while) uses 3 pointers to reverse 
	the list in place.   The two local pointers are called
	prev and next.
   ********************************************************/
   public static ListNode iterateThreePointers(ListNode head)
   {
      if(head == null) 
         return null;
      ListNode prev = null, next = head.getNext();
      /*  enter your code here   */
      while( head != null)
         head.setNext(prev); // head going in reverse
         next = next.getNext();
         prev = head;
         head = next();
         
      return head;
   }
   	
	/**************************************************
	3b. This recursive method uses two pointers as arguments to reverse 
	the list in place. Each level creates and uses a third pointer, called "next".
   ********************************************************/
   public static ListNode recurTwoPointers(ListNode prev, ListNode head)
   {
      ListNode next = head;
      if(head != null)
         next = head.getNext();
         head.setNext(prev);
         return recurTwoPointers(head, next);
      else{
         return prev;
      }
   } 
   
   /**********************************************
	3c. On each recursive level, find pointerToLast() and 
	nextToLast(). Make a new last. On way back, append() 
	one level to the other. 
	********************************************************/
   public static ListNode recurPointersAppend(ListNode head)
   {
      if(head.getNext() == null)
         return head;
      ListNode nodeEnd = pointerToLast(head);
      ListNode prev = prev(head);
      prev.setNext(null);
      return append(nodeEnd, recurPointersAppend(head));
   }
   
   private static ListNode pointerToLast(ListNode head) // copy from lab 1
   {
      if(head == null) 
         return null;
      if(head.getNext()== null)
         return head;
      else
         return pointerToLast(head.getNext());
   }
   
   private static ListNode nextToLast(ListNode head) // like pointer to last but checks one over 
   {
     if(head == null)
         return null;
      if(head.getNext().getNext() == null)
         return head;
      else
         return nextToLast(head.getNext());
   }
   
   private static ListNode append(ListNode h1, ListNode h2) // is this just set next of h1 to h2 what do i do if h1 and h2 are null
   {
      h1.setNext(h2); // setting theright equal toleft so chanes the value of h1
      return h1;
   }

   /**********************************************
   3d. This difficult method reverses the list in place, using one
   local pointer. Start with pointerToLast(). The helper method
   is recursive.
	********************************************************/
   public static ListNode mindBender(ListNode head)
   {
      ListNode temp = pointerToLast(head);
      mindBenderHelper(head);
      head.setNext(null);
      return temp;
   }
   
   public static void mindBenderHelper(ListNode head)
   {
      if(head!=null && head.getNext() != null)
         mindBener(head.getNext());
         head.getNext().setNext(head);
   }
}

/********************************************
 print the original: 				[computer, science, java, coffee, nonsense, boo, foo, hello]
 recur and print: 					[hello, foo, boo, nonsense, coffee, java, science, computer]
 
 original is unchanged: 				[computer, science, java, coffee, nonsense, boo, foo, hello]
 reverse by building a new list: 	[hello, foo, boo, nonsense, coffee, java, science, computer]
 iterate with 3 pointers:			   [computer, science, java, coffee, nonsense, boo, foo, hello]
 recur with 2 pointers: 				[hello, foo, boo, nonsense, coffee, java, science, computer]
 recur with pointers and append: 	[computer, science, java, coffee, nonsense, boo, foo, hello]
 Mind Bender reverse:					[hello, foo, boo, nonsense, coffee, java, science, computer]

**************************************/