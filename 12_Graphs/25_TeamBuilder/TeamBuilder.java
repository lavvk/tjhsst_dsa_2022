// Name: Lavanya Krishna
// Date: 06/10/2023
// period 4

import java.util.*;
import java.io.*;

public class TeamBuilder
{
   public static void main(String[] args)
   {
      String[] path = {"010", "000", "110"};
      //String[] path = {"0010", "1000", "1100", "1000"};
      //String[] path = {"01000", "00100", "00010", "00001", "10000"};
      //String[] path = {"0110000", "1000100", "0000001", "0010000", "0110000", "1000010", "0001000"};

      int[] ret = specialLocations(path);
      System.out.println("{" + ret[0] + ", " + ret[1] + "}");
   }

   public static int[] specialLocations(String[] paths)
   {
      int n = paths.length;
      int[][] r = new int[n][n];
      for( int i = 0; i < n; i++ )
         for( int j = 0; j < n; j++ )
            r[i][j] = paths[i].charAt(j) - '0';

      for( int k = 0; k < n; k++ )
         for( int i = 0; i < n; i++ )
            for( int j = 0; j < n; j++ )
               if( r[i][k] == 1 && r[k][j] == 1 )
                  r[i][j] = 1;

      int reachAll = 0;
      int reachedByAll = 0;
      for( int i = 0; i < n; i++ )
      {
         boolean canReach = true;
         boolean isReached = true;
         for( int j = 0; j < n; j++ )
         {
            if( i != j && r[i][j] == 0 )
               canReach = false;
            if( i != j && r[j][i] == 0 )
               isReached = false;
         }
         if( canReach )
            reachAll++;
         if( isReached )
            reachedByAll++;
      }
      return new int[]{ reachAll, reachedByAll };
   }

}
