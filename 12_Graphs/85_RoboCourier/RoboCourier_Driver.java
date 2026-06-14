// Name: Lavanya Krishna
// Date: 06/14/2023
// period 4

import java.util.*;
import java.io.*;

public class RoboCourier_Driver
{
   public static void main(String[] args) throws Exception
   {
      System.out.println("RoboCourier");
      System.out.print("Enter rc number: ");
      Scanner sc = new Scanner(System.in);
      String rcnumber = sc.next();
      Scanner file = new Scanner(new File("rc" + rcnumber + ".txt"));
      ArrayList<String> movesArray = new ArrayList<String>();
      while(file.hasNextLine())
         movesArray.add(file.nextLine());
      String[] moves	= new String[movesArray.size()];
      moves = movesArray.toArray(moves);
      RoboCourier rc = new RoboCourier();   //student writes this resource class
      int totalTime = rc.timeToDeliver(moves);
      System.out.println("Returns: " + totalTime);
   }
}

class RoboCourier
{
   private static final int[] DQ = { 0, 1, 1, 0, -1, -1 };
   private static final int[] DR = { -1, -1, 0, 1, 1, 0 };

   public int timeToDeliver(String[] path)
   {
      String all = "";
      for( String s : path )
         all += s.trim();

      HashMap<String, HashSet<Integer>> edges = new HashMap<String, HashSet<Integer>>();
      int q = 0, r = 0, dir = 0;
      String start = key(q, r);
      edges.put(start, new HashSet<Integer>());
      for( int i = 0; i < all.length(); i++ )
      {
         char c = all.charAt(i);
         if( c == 'L' )
            dir = (dir + 5) % 6;
         else if( c == 'R' )
            dir = (dir + 1) % 6;
         else
         {
            int nq = q + DQ[dir];
            int nr = r + DR[dir];
            String from = key(q, r);
            String to = key(nq, nr);
            if( !edges.containsKey(to) )
               edges.put(to, new HashSet<Integer>());
            edges.get(from).add(dir);
            edges.get(to).add((dir + 3) % 6);
            q = nq;
            r = nr;
         }
      }
      String end = key(q, r);

      if( start.equals(end) )
         return 0;

      HashMap<String, Integer> best = new HashMap<String, Integer>();
      PriorityQueue<int[]> pq = new PriorityQueue<int[]>(new Comparator<int[]>()
      {
          public int compare(int[] a, int[] b)
         {
            return a[0] - b[0];
         }
      });
      HashMap<Integer, String> idToPos = new HashMap<Integer, String>();
      HashMap<String, Integer> posToId = new HashMap<String, Integer>();
      int nextId = 0;
      for( String p : edges.keySet() )
      {
         posToId.put(p, nextId);
         idToPos.put(nextId, p);
         nextId++;
      }
      int startId = posToId.get(start);
      int endId = posToId.get(end);

      pq.add( new int[]{ 0, startId, 0, 0 } );
      int answer = Integer.MAX_VALUE;
      while( !pq.isEmpty() )
      {
         int[] cur = pq.poll();
         int time = cur[0];
         int id = cur[1];
         int d = cur[2];
         int run = cur[3];
         String state = id + "," + d + "," + run;
         if( best.containsKey(state) && best.get(state) <= time )
            continue;
         best.put(state, time);

         if( id == endId )
         {
            int finalTime = time + (run == 2 ? 2 : 0);
            if( finalTime < answer )
               answer = finalTime;
         }

         int closeCost = (run == 2 ? 2 : 0);
         pq.add( new int[]{ time + 3 + closeCost, id, (d + 5) % 6, 0 } );
         pq.add( new int[]{ time + 3 + closeCost, id, (d + 1) % 6, 0 } );

         String pos = idToPos.get(id);
         if( edges.get(pos).contains(d) )
         {
            int[] qr = unkey(pos);
            int nq = qr[0] + DQ[d];
            int nr = qr[1] + DR[d];
            String npos = key(nq, nr);
            int nid = posToId.get(npos);
            int stepCost = (run == 0 ? 4 : 2);
            int nrun = (run == 0 ? 1 : 2);
            pq.add( new int[]{ time + stepCost, nid, d, nrun } );
         }
      }
      return answer;
   }

   private String key(int q, int r)
   {
      return q + "," + r;
   }

   private int[] unkey(String s)
   {
      String[] parts = s.split(",");
      return new int[]{ Integer.parseInt(parts[0]), Integer.parseInt(parts[1]) };
   }
}
