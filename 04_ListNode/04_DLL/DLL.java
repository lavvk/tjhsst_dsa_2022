// Name: Lavanya Krishna
// Date: 12/08/2022
//  DoubleLinkedList, circular, with a dummy head node
//  implements some of the List and LinkedList interfaces: 
//	 	  size(), add(i, o), remove(i);  addFirst(o), addLast(o); 
//  This class also overrides toString().
//  the list is zero-indexed.
//  Uses DLNode.

class DLL  
{
   private int size;
   private DLNode head; //points to a dummy node--very useful--don't mess with it
   public DLL()  
   {
   
     //make it circular
     head = new DlNode(null,null,null);
     head.setNext(head);
     head.setPrev(head);
     size = 0;
   } 
   
   /* two accessor methods  */
   public int size()
   {
      return size;
   }
   public DLNode getHead()
   {
      return head;
   }
   
   /* appends obj to end of list; increases size;
   	  @return true  */
   public boolean add(Object obj)
   {
      addLast(obj);
      return true;   
   }
   
   /* inserts obj at position index (the list is zero-indexed).  
      increments size. 
      no need for a special case when size == 0.
	   */
   public void add(int index, Object obj) throws IndexOutOfBoundsException  //this the way the real LinkedList is coded
   {
      if( index > size || index < 0 )
         throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
      /* enter your code below  */
         DLNode t = head;
                    for (int i = 0; i < index; i++)
                    t = t.getNext();
                    }
         t.setNext(new DLNode(obj, t , t.getNext()));
         t.getNext().getNext.setPrev(t.getNext());
                    
   }
   
   
    /* return obj at position index (zero-indexed). 
    */
   public Object get(int index) throws IndexOutOfBoundsException
   { 
      if(index >= size || index < 0)
         throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
      /* enter your code below  */
      DLNode t = head;
      for(int i = 0; i <= index; i ++)
         t = t.getNext();
      return t.getValue();
   }
   
   /* replaces obj at position index (zero-indexed). 
        returns the obj that was replaced.
        */
   public Object set(int index, Object obj) throws IndexOutOfBoundsException
   {
      if(index >= size || index < 0)
         throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
      /* enter your code below  */
      DLNode t = head;
      for(int i = 0; i <= index; i ++)
         t = t.getNext();
      return t.setValue(obj);
      
  //    return null;
   }
   
   /*  removes the node from position index (zero-indexed).  decrements size.
       @return the object in the node that was removed. 
        */
   public Object remove(int index) throws IndexOutOfBoundsException
   {
      if(index >= size || index < 0)
         throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
      /* enter your code below  */
      DLNode t = head;
      for(int i = 0; i <= index; i++)     
      {
         t = t.getNext();
      }
      DLNode p = t.getPrev();
      p.setNext(t.getNext());
      t.getNext().setPrev(p);
      t.setNext(null);
      t.setPrev(null);
      size --;
      return t.getValue();
    //  return null;
   }
   
  	/* inserts obj to front of list, increases size.
       */ 
   public void addFirst(Object obj)
   {
      DLNode temp = new DLNode(obj, head, head.getNext());
      temp.setNext(head.getNext());
      head.getNext().setPrev(temp);
      head.getNext(temp);
      size++;
   }
   
   /* appends obj to end of list, increases size.
   */
   public void addLast(Object obj)
   {
      DLNode temp = new DLNode(obj, head.getPrev(), head);
      head.getPrev().setNext(temp);
      head.getNext(temp);
      size++;
   }
   
   /* returns the first element in this list  
      */
   public Object getFirst()
   {
   
      return head.getNext().getValue();
   }
   
   /* returns the last element in this list  
     */
   public Object getLast()
   {
   
      return head.getPrev().getValue();
   }
   
   /* returns and removes the first element in this list, or
      returns null if the list is empty  
      */
   public Object removeFirst()
   {
      DLNode next = head.getNext().getNext();
      next.setPrev(head);
      DLNode gone = head.getNext();
      head.setNext(next);
      gone.setPrev(null);
      gone.setNext(null);
      size --;
      return gone.getValue();
   
   //   return null;
   }
   
   /* returns and removes the last element in this list, or
      returns null if the list is empty  
      */
   public Object removeLast()
   {
      DLNode next = head.getPrev().getPrev();
      next.setNext(head);
      DLNode gone = head.getPrev();
      head.setPrev(next);
      gone.setPrev(null);
      gone.setNext(null);
      size --;
      return gone.getValue();
   
      //return null;
   }
   
   /*  returns a String with the values in the list in a 
       friendly format, for example   [Apple, Banana, Cucumber]
       The values are enclosed in [], separated by one comma and one space.
    */
   public String toString()
   {
      String blank = "[";
      DLNode t = head.getNext();
      while(t != head)
         blank += t.getValue();
         if(t.getNext() == head)
            t = t.getNext()
         else
            blank += ", ";
      return blank;
      //return null;
   }
}