 //Name:   lavanya krishna
 //Date: may 10 2023
 // period 4
 
import java.util.*;
import java.util.ArrayList;


/* implement the API for java.util.PriorityQueue
 *     a min-heap of objects in an ArrayList<E> in a resource class
 * test this class with HeapPriorityQueue_Driver.java.
 * test this class with LunchRoom.java.
 * add(E) and remove()  must work in O(log n) time
 */
public class HeapPriorityQueue<E extends Comparable<E>> 
{
   private ArrayList<E> myHeap;
   
   public HeapPriorityQueue() 
   {
      myHeap = new ArrayList<E>();
      myHeap.add(null);
   }
   
   public ArrayList<E> getHeap()   //for Codepost
   {
      return myHeap;
   }
   
   public int lastIndex()
   {
      return myHeap.size() - 1;
   
   }
   
   public boolean isEmpty()
   {
      return myHeap.size() == 1;
   
   }
   
   public boolean add(E obj)
   {
      myHeap.add(obj);
      heapUp(lastIndex());
      return true;
   }
   
   public E remove()
   {
      if (isEmpty()) 
      {
         return null;
      }
      E removedItem = myHeap.get(1);
      swap(1, lastIndex());
      myHeap.remove(lastIndex());
      heapDown(1, lastIndex() - 1);
      return removedItem;
   }
   
   public E peek()
   {
      if (isEmpty()) {
         return null;
      }
      return myHeap.get(1);
   }
   
         
   //  it's a min-heap of objects in an ArrayList<E> in a resource class
   public void heapUp(int k)
   {
      while (k > 1 && myHeap.get(k).compareTo(myHeap.get(k / 2)) < 0) 
      {
         swap(k, k / 2);
         k = k / 2;
      }
   }
   
   private void swap(int a, int b)
   {
      E temp = myHeap.get(a);
      myHeap.set(a, myHeap.get(b));
      myHeap.set(b, temp);
   }
   
  //  it's a min-heap of objects in an ArrayList<E> in a resource class
   public void heapDown(int k, int lastIndex)
   {
      int child;
      while (2 * k <= lastIndex) {
         child = 2 * k;
         if (child < lastIndex && myHeap.get(child).compareTo(myHeap.get(child + 1)) > 0) {
            child++;
         }
         if (myHeap.get(k).compareTo(myHeap.get(child)) <= 0) {
            break;
         }
         swap(k, child);
         k = child;
      }
   }
   
   public String toString()
   {
      return myHeap.toString();
   }  
}
