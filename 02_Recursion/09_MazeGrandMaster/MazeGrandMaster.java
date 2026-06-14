// Name: Lavanya Krishna
// Date: 11/12/2022

import java.util.*;
import java.io.*;

public class MazeGrandMaster
{
   public static void main(String[] args)
   {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the maze's filename (no .txt): ");
      Maze m = new Maze(sc.next()+".txt");  //append the .txt
      m.display();

      System.out.println("Options: ");
      System.out.println("1: Length of the shortest path\n\tIf no path exists, say so.");
      System.out.println("2: Length of the shortest path\n\tList the shortest path\n\tDisplay the shortest path\n\tIf no path exists, say so.");
      System.out.print("Please make a selection: ");

      m.solve(sc.nextInt());
   }
}

class Maze
{
   //constants
   private final char WALL = 'W';
   private final char DOT = '.';
   private final char START = 'S';
   private final char EXIT = 'E';
   private final char TEMP = 'o';
   private final char PATH = '*';

   //instance fields
   private char[][] maze;
   private int startRow, startCol;


  /**
	 * Constructor.
    * Creates a "deep copy" of the array.
    * We use this in Codepost.
	 */
   public Maze(char[][] m)
   {
      maze = m;
      for(int r = 0; r < maze.length; r++)
      {
         for(int c = 0; c < maze[0].length; c++)
         {
            if(maze[r][c] == START)      //identify start
            {
               startRow = r;
               startCol = c;
            }
         }
      }
   }

  /**
	 * Write this one-arg constructor.
    * Use a try-catch block.
	 * Use next(), not nextLine()
    * Search the maze to find the location of 'S'
	 */
   public Maze(String filename)
   {
      Scanner infile = null;
      try
      {
         infile = new Scanner(new File(filename));
      }
      catch(Exception e)
      {
         System.out.println("File not found");
         return;
      }
      int rows = infile.nextInt();
      int cols = infile.nextInt();
      maze = new char[rows][cols];
      for(int r = 0; r < rows; r++)
      {
         char[] line = infile.next().toCharArray();
         for(int c = 0; c < cols; c++)
         {
            maze[r][c] = line[c];
            if(maze[r][c] == START)
            {
               startRow = r;
               startCol = c;
            }
         }
      }
   }

   public char[][] getMaze()
   {
      return maze;
   }

   public void display()
   {
      if(maze == null)
         return;
      for(int a = 0; a < maze.length; a++)
      {
         for(int b = 0; b < maze[0].length; b++)
            System.out.print(maze[a][b]);
         System.out.println();
      }
      System.out.println();
   }

   public void solve(int n)
   {
      switch(n)
      {
         case 1:
            int shortestPath = findShortestLengthPath(startRow, startCol);
            if( shortestPath < 999 )
               System.out.println("Shortest path is " + shortestPath);
            else
               System.out.println("No path exists.");
            display();
            break;

         case 2:
            String strShortestPath = findShortestPath(startRow, startCol);
            if( strShortestPath.length()!=0 )
            {
               System.out.println("Shortest length path is: " + getPathLength(strShortestPath));
               System.out.println("Shortest path is: " + strShortestPath);
               markPath(strShortestPath);
               display();  //display solved maze
            }
            else
               System.out.println("No path exists.");
            break;
         default:
            System.out.println("File not found");
      }
   }


 /*  MazeGrandMaster 1
     recur until you find E, then return the shortest path
     returns 999 if it fails
     precondition: Start can't match with Exit
 */
   public int findShortestLengthPath(int r, int c)
   {
      if(r<0 || r>maze.length-1 || c<0 || c>maze[0].length-1)
         return 999;
      if(maze[r][c] == WALL || maze[r][c] == TEMP)
         return 999;
      if(maze[r][c] == EXIT)
         return 0;
      char save = maze[r][c];
      maze[r][c] = TEMP;
      int min = 999;
      min = Math.min(min, findShortestLengthPath(r+1, c));
      min = Math.min(min, findShortestLengthPath(r-1, c));
      min = Math.min(min, findShortestLengthPath(r, c+1));
      min = Math.min(min, findShortestLengthPath(r, c-1));
      maze[r][c] = save;
      if(min == 999)
         return 999;
      return 1 + min;
   }

/*  MazeGrandMaster 2
    recur until you find E, then build the path with (r,c) locations
    and the number of steps, e.g. ((5,0),10),((5,1),9),((6,1),8),((6,2),7),
    ((6,3),6),((6,4),5),((6,5),4),((6,6),3),((5,6),2),((4,6),1),((4,7),0)

    as you build, choose the shortest path at each step
    returns empty String if there is no path
    precondition: Start can't match with Exit
 */
   public String findShortestPath(int r, int c)
   {
      if(r<0 || r>maze.length-1 || c<0 || c>maze[0].length-1)
         return "";
      if(maze[r][c] == WALL || maze[r][c] == TEMP)
         return "";
      if(maze[r][c] == EXIT)
         return "((" + r + "," + c + "),0)";
      char save = maze[r][c];
      maze[r][c] = TEMP;
      String best = "";
      int bestLen = 999;
      String[] subs = new String[]{
         findShortestPath(r+1, c),
         findShortestPath(r-1, c),
         findShortestPath(r, c+1),
         findShortestPath(r, c-1)
      };
      for(String sub : subs)
      {
         if(sub.length() == 0)
            continue;
         int subLen = getPathLength(sub);
         if(subLen + 1 < bestLen)
         {
            bestLen = subLen + 1;
            best = sub;
         }
      }
      maze[r][c] = save;
      if(best.length() == 0)
         return "";
      return "((" + r + "," + c + ")," + bestLen + ")," + best;
   }

	/** MazeGrandMaster 2
       returns the length, i.e., third number when the format of the strPath is
            "((3,4),10),((3,5),9),..."
       returns 999 if the string is empty
       precondition: strPath is either empty or follows the format above
    */
   public int getPathLength(String strPath)
   {
      if(strPath.length() == 0)
         return 999;
      int idx2 = strPath.indexOf(',', strPath.indexOf(',') + 1);
      int end = strPath.indexOf(')', idx2);
      return Integer.parseInt(strPath.substring(idx2 + 1, end));
   }

  /** MazeGrandMaster 2
      recursive method that takes a String created by findShortestPath(r, c)
      in the form of ((5,0),10),((5,1),9),((6,1),8),((6,2),7),
              ((6,3),6),((6,4),5),((6,5),4),((6,6),3),((5,6),2),((4,6),1),
              ((4,7),0) and marks the actual path in the maze
      precondition: the String is either an empty String or one that
                    has the format shown above
                    the (r,c) must be correct for this method to work
   */
   public void markPath(String strPath)
   {
      if(strPath.equals(""))
         return;
      /*  enter your code  below  */
      int comma1 = strPath.indexOf(',');
      int closeInner = strPath.indexOf(')');
      int r = Integer.parseInt(strPath.substring(2, comma1));
      int c = Integer.parseInt(strPath.substring(comma1 + 1, closeInner));
      if(maze[r][c] != START && maze[r][c] != EXIT)
         maze[r][c] = PATH;
      int next = strPath.indexOf("),(") + 2;
      if(next == 1)
         return;
      markPath(strPath.substring(next));
   }
}


   /*************************************************************
 ----jGRASP exec: java MazeGrandMaster_teacher
 Enter the maze's filename (no .txt): maze1
 WWWWWWWW
 W....W.W
 WW.W...W
 W....W.W
 W.W.WW.E
 S.W.WW.W
 W......W
 WWWWWWWW

 Options:
 1: Length of the shortest path
 	If no path exists, say so.
 2: Length of the shortest path
 	List the shortest path
 	Display the shortest path
 	If no path exists, say so.
 Please make a selection: 1
 Shortest path is 10
 WWWWWWWW
 W....W.W
 WW.W...W
 W....W.W
 W.W.WW.E
 S.W.WW.W
 W......W
 WWWWWWWW


  ----jGRASP: operation complete.

 ******************************************************************/
 /**************************************************************
      ----jGRASP exec: java MazeGrandMaster_teacher
 Enter the maze's filename (no .txt): maze1
 WWWWWWWW
 W....W.W
 WW.W...W
 W....W.W
 W.W.WW.E
 S.W.WW.W
 W......W
 WWWWWWWW

 Options:
 1: Length of the shortest path
 	If no path exists, say so.
 2: Length of the shortest path
 	List the shortest path
 	Display the shortest path
 	If no path exists, say so.
 Please make a selection: 2
 Shortest length path is: 10
 Shortest path is: ((5,0),10),((5,1),9),((6,1),8),((6,2),7),((6,3),6),((6,4),5),((6,5),4),((6,6),3),((5,6),2),((4,6),1),((4,7),0)
 WWWWWWWW
 W....W.W
 WW.W...W
 W....W.W
 W.W.WW*E
 S*W.WW*W
 W******W
 WWWWWWWW


  ----jGRASP: operation complete.

  ******************************************/
