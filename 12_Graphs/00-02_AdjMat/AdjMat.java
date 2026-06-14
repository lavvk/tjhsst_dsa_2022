//Name: Lavanya Krishna
//Date: may 18 2023
// perid 4


/* Resource classes and interfaces
 * for use with Graph0 AdjMat_0_Driver,
 *              Graph1 WarshallDriver,
 *          and Graph2 FloydDriver
 */

import java.util.*;
import java.io.*;

interface AdjacencyMatrix
{
   public int[][] getGrid();
   public int[][] readGrid(String fileName);
   public boolean isNeighbor(int from, int to);
   public int countEdges();
   public List<Integer> getNeighbors(int source);
   public String showAllNeighbors();
   public String toString();  //returns the grid as a String
}

interface WithNames
{
   public void readNames(String fileName);
   public Map<String, Integer> getNamesAndNumbers();
   public String toStringNamesAndNumbers();  // each line contains number-name, ex: 0-Pendleton
   public boolean isNeighbor(String from, String to);
}
  
interface Warshall
{    
   public int countReachables();
   public boolean isReachable(String from, String to);  
   public List<String> getReachables(String from);
   public String toStringReachability(); //displays the reachability matrix with 2 spaces in front of each value
   public void allPairsReachability();   // Warshall's Algorithm. fills the reachability matrix                                  
}

interface Floyd
{
   public int getCost(int from, int to);
   public int getCost(String from, String to);
   public void allPairsWeighted();  //Floyd's Algorithm
}

/***********************  the graph  ******************/
public class AdjMat implements AdjacencyMatrix, WithNames, Warshall, Floyd 
{
   private int[][] grid = null;   // adjacency matrix representation
   private Map<String, Integer> namesAndNumbers = null;    // maps name to number
   private ArrayList<String> nameList = null;  // reverses the map, index-->name
   private int[][] reachability = null; // reachability matrix for Warshall, cost matrix for Floyd

 /*  write constructors, accessor methods, and instance methods   */  
 public AdjMat(String fileMatrix) {
   grid = readGrid(fileMatrix);
}

public AdjMat(String matrixFile, String fileNames) {
   grid = readGrid(matrixFile);
   namesAndNumbers = new TreeMap<>();
   nameList = new ArrayList<>();
   readNames(fileNames);
}
 
 public int[][] getGrid() {
   return grid;
}

public int[][] readGrid(String fileName) {
   Scanner infile = null;
   try {
      infile = new Scanner(new File(fileName));
      int size = infile.nextInt();
      int[][] g = new int[size][size];
      for (int r = 0; r < size; r++) {
         for (int c = 0; c < size; c++) {
            try {
               g[r][c] = infile.nextInt();
            } catch (InputMismatchException e) {
               infile.next(); 
            }
         }
      }
      infile.close(); 
      return g;
   } catch (FileNotFoundException e) {
      System.out.println("File not found.");
   }
   return null;
}

public boolean isNeighbor(int from, int to) {
   return grid[from][to] != 0;
}

public int countEdges() {
   int count = 0;
   for (int r = 0; r < grid.length; r++) {
      for (int c = 0; c < grid[r].length; c++) {
         if (grid[r][c] != 0) {
            count++;
         }
      }
   }
   return count;
}

public List<Integer> getNeighbors(int source) {
   List<Integer> neighbors = new ArrayList<>();
   for (int c = 0; c < grid[source].length; c++) {
      if (grid[source][c] == 1) {
         neighbors.add(c);
      }
   }
   return neighbors;
}

public String showAllNeighbors() {
   String toRet = "";
   for (int r = 0; r < grid.length; r++) {
      toRet += r + ": " + getNeighbors(r) + "\n";
   }
   return toRet;
}

public String toString() {
   String toRet = "";
   for (int r = 0; r < grid.length; r++) {
      for (int c = 0; c < grid[r].length; c++) {
         toRet += grid[r][c] + " ";
      }
      toRet += "\n";
   }
   return toRet;
} //returns the grid as a String
   
   
   
   
   /**************  implement the WithNames interface ************/
   public void readNames(String fileName) {
      Scanner infile = null;
      try {
         infile = new Scanner(new File(fileName));
         int size = infile.nextInt();
         infile.nextLine(); 
         for (int r = 0; r < size; r++) {
            String city = infile.nextLine().trim();
            namesAndNumbers.put(city, r);
            nameList.add(city);
         }
         infile.close(); 
      } catch (FileNotFoundException e) {
         System.out.println("File not found.");
      }
   }

   public Map<String, Integer> getNamesAndNumbers() {
      return namesAndNumbers;
   }

   public String toStringNamesAndNumbers() {
      String toRet = "";
      for (int i = 0; i < nameList.size(); i++) {
         toRet += i + "-" + nameList.get(i) + "\n";
      }
      return toRet;
   }

   public boolean isNeighbor(String from, String to) {
      int f = namesAndNumbers.get(from);
      int t = namesAndNumbers.get(to);
      return isNeighbor(f, t);
   }
      
   /************  implement the Warshall interface ************/    
   public int countReachables() {
      allPairsReachability();
      int count = 0;
      for (int r = 0; r < reachability.length; r++) {
         for (int c = 0; c < reachability[r].length; c++) {
            if (reachability[r][c] == 1) {
               count++;
            }
         }
      }
      return count;
   }

   public boolean isReachable(String from, String to) {
      int f = namesAndNumbers.get(from);
      int t = namesAndNumbers.get(to);
      return reachability[f][t] == 1;
   }

   public List<String> getReachables(String from) {
      int f = namesAndNumbers.get(from);
      List<String> reachables = new ArrayList<>();
      for (int c = 0; c < reachability[f].length; c++) {
         if (reachability[f][c] == 1) {
            reachables.add(nameList.get(c));
         }
      }
      return reachables;
   }

   public String toStringReachability() {
      String toRet = "";
      for (int r = 0; r < reachability.length; r++) {
         for (int c = 0; c < reachability[r].length; c++) {
            toRet += "  " + reachability[r][c];
         }
         toRet += "\n";
      }
      return toRet;
   }

   public void allPairsReachability() {
      int size = grid.length;
      reachability = new int[size][size];
      for (int r = 0; r < size; r++) {
         for (int c = 0; c < size; c++) {
            reachability[r][c] = grid[r][c];
         }
      }
      for (int k = 0; k < size; k++) {
         for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
               reachability[i][j] = reachability[i][j] | (reachability[i][k] & reachability[k][j]);
            }
         }
      }
   }
   
  
        
   /*************  implement the Floyd interface  *********/
   public int getCost(int from, int to) {
      return grid[from][to];
   }

   public int getCost(String from, String to) {
      int f = namesAndNumbers.get(from);
      int t = namesAndNumbers.get(to);
      return grid[f][t];
   }

   public void allPairsWeighted() {
      int size = grid.length;
      for (int k = 0; k < size; k++) {
         for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
               if (grid[i][k] != Integer.MAX_VALUE && grid[k][j] != Integer.MAX_VALUE &&
                   grid[i][k] + grid[k][j] < grid[i][j]) {
                  grid[i][j] = grid[i][k] + grid[k][j];
               }
         }
      }
   }
}
}