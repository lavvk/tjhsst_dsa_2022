// Name: Lavanya Krishna
// Date: 06/12/2023
// period 4

import java.util.*;
import java.io.*;

public class Jugs
{
   public static void main(String[] args) throws Exception
   {
      solve(3, 5, 4);  //replace this line
   }

   public static void solve(int a, int b, int n)
   {
      //Build a graph of the possible Jug pair states,
      //given a as the capacity of the first jug, b as the capacity of the second jug,
      Jug startJug = createGraph(a, b);

      //Given n as the desired measurement of liquid,
      //print the solution to the given Jug problem using breadth-first search
      findReachableBreadth(startJug, a, b, n);
   }

	//Breadth-first search from EdgeList
   public static void findReachableBreadth(Jug v, int ac, int bc, int n)
   {
      HashMap<Jug, Jug> parent = new HashMap<Jug, Jug>();
      Queue<Jug> q = new LinkedList<Jug>();
      q.add(v);
      parent.put(v, null);
      Jug end = null;
      while( !q.isEmpty() )
      {
         Jug u = q.remove();
         if( u.getB() == n )
         {
            end = u;
            break;
         }
         for( Jug w : u.getEdges() )
         {
            if( !parent.containsKey(w) )
            {
               parent.put(w, u);
               q.add(w);
            }
         }
      }
      ArrayList<Jug> path = new ArrayList<Jug>();
      Jug cur = end;
      while( cur != null )
      {
         path.add(0, cur);
         cur = parent.get(cur);
      }
      for( int i = 1; i < path.size(); i++ )
         System.out.println( actionName(path.get(i-1), path.get(i), ac, bc) );
      System.out.println("success");
   }

   public static String actionName(Jug u, Jug v, int ac, int bc)
   {
      int ua = u.getA(), ub = u.getB();
      int va = v.getA(), vb = v.getB();
      if( va == ac && vb == ub )
         return "fill A";
      if( vb == bc && va == ua )
         return "fill B";
      if( va == 0 && vb == ub )
         return "empty A";
      if( vb == 0 && va == ua )
         return "empty B";
      if( va + vb == ua + ub && va < ua )
         return "pour A B";
      return "pour B A";
   }

   public static Jug createGraph(int a, int b)
   {
   	/* Use a HashMap mapping a string representing the state of the jugs
   	   (e.g. "1 2") to its analagous Jug object (e.g. Jug(1, 2)) */
      HashMap<String, Jug> map = new HashMap<String, Jug>();

      /*It's easier if you first add every possible Jug combination to the map, ignoring whether the Jug can be reached.
         Use nested for-loops. */
      for( int i = 0; i <= a; i++ )
         for( int j = 0; j <= b; j++ )
            map.put(i + " " + j, new Jug(i, j));

   	/* For each Jug object in the map, add an edge to every other Jug that can be reached from the present state.
   		In other words, add an edge for the filling of either jug, the emptying of either jug, or the pouring of
   		one jug into the other. */
      for( Jug j : map.values() )
      {
         int x = j.getA(), y = j.getB();
         j.addEdge( map.get(a + " " + y) );
         j.addEdge( map.get(x + " " + b) );
         j.addEdge( map.get(0 + " " + y) );
         j.addEdge( map.get(x + " " + 0) );
         int pourAB = Math.min(b, x + y);
         int leftA = x + y - pourAB;
         j.addEdge( map.get(leftA + " " + pourAB) );
         int pourBA = Math.min(a, x + y);
         int leftB = x + y - pourBA;
         j.addEdge( map.get(pourBA + " " + leftB) );
         j.getEdges().remove(j);
      }

      return map.get("0 0"); //Return starting point of the graph (empty jugs)
   }
}

/* The Jug object is a representation of the state of the pair of jugs.
 * Jug is a slight modification of the Vertex class from EdgeList.
 */
class Jug
{
   private final int a, b; //a is the volume of the liquid in the first jug, b is the second jug
   private HashSet<Jug> edges = new HashSet<Jug>(); //Adjacency List

   public Jug(int a, int b)
   {
      this.a = a;
      this.b = b;
   }

   public int getA() { return a; }
   public int getB() { return b; }
   public HashSet<Jug> getEdges() { return edges; }
   public void addEdge(Jug j)
   {
      if( j != null )
         edges.add(j);
   }

   public String toString()
   {
      return "(" + a + ", " + b + ")";
   }
}
