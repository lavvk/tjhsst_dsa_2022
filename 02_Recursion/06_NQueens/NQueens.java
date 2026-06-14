// Name: Lavanya Krishna    Date: 10/06/2022

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class NQueens extends JPanel
{
   // Instance Variables: Encapsulated data for EACH NQueens problem
   private JButton[][] board;
   private int N;
   JSlider speedSlider;
   private int timerDelay;

   public NQueens(int n)
   {
      N = n;
      this.setLayout(new BorderLayout());
   
      JPanel north = new JPanel();
      north.setLayout(new FlowLayout());
      add(north, BorderLayout.NORTH);
      JLabel label = new JLabel( N + "Queens solution");
      north.add(label);
      
      JPanel center = new JPanel();
      center.setLayout(new GridLayout(N,N));
      add(center, BorderLayout.CENTER);
      board = new JButton[N][N];
      for(int r = 0; r < N; r++)
         for(int c = 0; c < N; c++)
         {
            board[r][c] = new JButton();
            board[r][c].setBackground(Color.blue);
            board[r][c].setOpaque(true);
            board[r][c].setBorderPainted(false);
            center.add(board[r][c]);
         }
   
      speedSlider = new JSlider();   
      speedSlider.setInverted(true);   
      add(speedSlider, BorderLayout.SOUTH);
      display();   
   }

   /** Returns the number of queens to be placed on the board. **/
   public int numQueens()
   {
      return N;   
   }

    /** Solves (or attempts to solve) the N Queens Problem. **/
   public boolean solve()
   {
      return isPlaced(0, 0);
   }

 /**
  * Iteratively try to place the queen in each column.
  * Recursively try the next row.
  **/       
   private boolean isPlaced(int row, int col)
   {
   
      //addQueen(row, col); 
      if(row == N)            //matrix is filled
         return true;
      for(int i = 0; i < N; i++){
         if(locationIsOK(row,i)){
            addQueen(row,i);
            if(isPlaced(row+1,i)){
               return true;
            }
            removeQueen(row, i);
         }
      }
      return false; 
      
         
        
   } 
   
  /** Verify that another queen can't attack this location.
    * You only need to check the locations above this row.
    * Iteration is fine here.
    **/
   private boolean locationIsOK(int r, int c)
   {
      for(int i = 0; i < r; i++){
         if(board[i][c].getBackground() == Color.RED){
            return false;
         }
      }
      for(int i = 1; i < N; i++){
         if(r - i >= 0 && c - i >= 0){
            if(board[r-i][c-i].getBackground() == Color.RED){
               return false;
            }
         }
         if(r - i >= 0 && c + i < N){
            if(board[r-i][c+i].getBackground() == Color.RED){
               return false;
            }
         }
      }
      return true;
   }

    /** Adds a queen to the specified location.
       **/
   private void addQueen(int r, int c)
   {
      board[r][c].setBackground(Color.RED);
      board[r][c].setOpaque(true);
      pause();
   }

    /** Removes a queen from the specified location.
     **/
   private void removeQueen(int r, int c)
   {
      board[r][c].setBackground(Color.BLUE);
      board[r][c].setOpaque(true);
      pause();
   }
   private void pause()
   {
      int timerDelay = speedSlider.getValue(); 
      for(int i=1; i<=timerDelay*1E7; i++)  {}
   }
   private void display(){
      for(int i = 0; i < N; i++){
         for(int j = 0; j < N; j++){
            board[i][j].setBackground(Color.BLUE);
            board[i][j].setOpaque(true);
         }
      }
   }
}


