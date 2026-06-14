// Name: Lavanya Krishna
// Date: 06/03/2023

import java.util.*;
import java.io.*;

/* For use with Graphs11: State Graphs,
   Heads-Tails-Heads
 */

class HTH_Driver
{
   public static void main(String[] args) throws FileNotFoundException
   {
      System.out.println("Start with three coins arranged in a row, Heads-Tails-Heads (HTH). \n"+
         " The goal is to change the arrangement into THT within the rules, namely, \n"+
         "1) You may flip the middle coin (from H to T or vice versa) whenever you want to. \n"+
         "2) You may flip the end coins only if the other two coins \n"+
         "    are the same as each other (both H or both T).  \n"+
         "3) You may not change the coins in any other way, for example by shuffling.");

      System.out.print("Enter the initial state, three H and/or T:  ");
      Scanner in = new Scanner(System.in);
      String initial = in.next().toUpperCase();
      Vertex v = makeGraph(initial);
      System.out.println("The state graph has been made.");

      while(true)
      {
         System.out.print("Enter the final state, three H and/or T:  ");
         String finalState = in.next().toUpperCase();;
         if( finalState.equals("-1") )
            break;
         v = findBreadth(v, finalState);  //BFS
         System.out.println("The shortest path from "+initial+" to "+ finalState+ " is: ");
         System.out.println(initial);
         String s = "";
         while(v.getPrevious()!= null)  //collect the previous fields
         {
            s = v+"\n"+s;
            v = v.getPrevious();
         }
         System.out.println(s);
      }
   }

   public static Vertex makeGraph(String s)
   {
      HashMap<String, Vertex> map = new HashMap<String, Vertex>();
      Queue<String> q = new LinkedList<String>();
      q.add(s);
      map.put(s, new Vertex(s));
      while(!q.isEmpty())
      {
         String cur = q.remove();
         Vertex vCur = map.get(cur);
         for(String n : neighbors(cur))
         {
            if(!map.containsKey(n))
            {
               map.put(n, new Vertex(n));
               q.add(n);
            }
            vCur.addAdj(map.get(n));
         }
      }
      return map.get(s);
   }

   public static ArrayList<String> neighbors(String s)
   {
      ArrayList<String> result = new ArrayList<String>();
      char c0 = s.charAt(0), c1 = s.charAt(1), c2 = s.charAt(2);
      result.add("" + c0 + flip(c1) + c2);
      if(c1 == c2)
         result.add("" + flip(c0) + c1 + c2);
      if(c0 == c1)
         result.add("" + c0 + c1 + flip(c2));
      return result;
   }

   public static char flip(char c)
   {
      return c == 'H' ? 'T' : 'H';
   }

   public static Vertex findBreadth(Vertex v, String goal)
   {
      HashSet<Vertex> seen = new HashSet<Vertex>();
      Queue<Vertex> q1 = new LinkedList<Vertex>();
      q1.add(v);
      seen.add(v);
      while(!q1.isEmpty())
      {
         Vertex c = q1.remove();
         c.setPrevious(null);
         for(Vertex n : c.getAdj())
            if(!seen.contains(n))
            {
               seen.add(n);
               q1.add(n);
            }
      }
      seen.clear();
      Queue<Vertex> q = new LinkedList<Vertex>();
      q.add(v);
      seen.add(v);
      while(!q.isEmpty())
      {
         Vertex cur = q.remove();
         if(cur.getName().equals(goal))
            return cur;
         for(Vertex n : cur.getAdj())
         {
            if(!seen.contains(n))
            {
               seen.add(n);
               n.setPrevious(cur);
               q.add(n);
            }
         }
      }
      return null;
   }
}

class Vertex
{
   private String name;
   private HashSet<Vertex> adj = new HashSet<Vertex>();
   private Vertex previous;

   public Vertex(String n)
   {
      name = n;
   }
   public String getName() { return name; }
   public HashSet<Vertex> getAdj() { return adj; }
   public void addAdj(Vertex v) { adj.add(v); }
   public Vertex getPrevious() { return previous; }
   public void setPrevious(Vertex p) { previous = p; }
   public String toString() { return name; }
}

/************************
 Start with three coins arranged in a row, say, Heads-Tails-Heads (HTH).
 The goal is to change the arrangement of Heads and Tails into something else within the rules, namely,
 1) You may flip the middle coin (from H to T or vice versa) whenever you want to.
 2) You may flip the end coins only if the other two coins
     are the same as each other (both H or both T).
 3) You may not change the coins in any other way, for example by shuffling.
 Enter the initial state, three H and/or T:  HTH
 The state graph has been made.
 Enter the final state, three H and/or T:  THT
 The shortest path from HTH to THT is:
 HTH
 HHH
 HHT
 HTT
 TTT
 THT

 Enter the final state, three H and/or T:  HHH
 The shortest path from HTH to HHH is:
 HTH
 HHH

 Enter the final state, three H and/or T:  -1


 *************************************/
