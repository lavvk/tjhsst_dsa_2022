//name: Lavanya Krishna   date: 08/25/2022

import java.text.DecimalFormat;
public class SmartCard 
{
   public static DecimalFormat df = new DecimalFormat("$0.00");
   public final static double MIN_FARE = 0.5;
   /* enter the private fields */
   private double myBalance;
   private boolean isBoarded;
   private Station boardedAt;
   
   
   public SmartCard(double amount)
   {
      myBalance = amount;
      isBoarded = false;
      boardedAt = null; 
   }
   
   // get stuff
   public double getBalance()
   {
      return myBalance;
   }
   public String getFormattedBalance()
   {
      return df.format(myBalance);
   }
   
   public boolean getIsBoarded()
   {
      return isBoarded;
   }  
   
   public Station getBoardedAt()
   {
      return boardedAt;
   }

   /* write the instance methods  */
   public void board(Station s) //boarded at
   {
      if(isBoarded == true)
      {
       System.out.println("Error: already boarded?!");
      }
      
      else if(myBalance < 0.5)
      {
         System.out.println("Insuffient funds to board. Please add more money.");
         
      }
      else{
         boardedAt = s;
         isBoarded = true;
      }   
   }
   
   public double cost(Station s)
   {
      // if statements using zone difference
      //s.getZone - boardAt.getZone()
      int znDiff = (s.getZone() - boardedAt.getZone());
      double c = 0.00;
      if(znDiff > 0)
      {
         c = (znDiff * 0.75) + 0.5; 
      }
      else if(znDiff == 0)
      {
        c = 0.5;
      }
      else if(0< znDiff)
      {
         int k = znDiff * -1;
         c = (k *0.75) + 0.5;  
      }
      
      return c;
      }
      
  
   
   public void exit(Station s)
   {
      if(isBoarded == false)
      {
         System.out.println("Error: Did not board?!"); 
      }
      
      else{
      double money = cost(s); 
            
      
      if(0.00 = myBalance)
      {
         System.out.println("Insufficient funds to exit. Please add more money.");
         
      }
       myBalance = myBalance - money;
       
      else{    
         System.out.println("From " + boardedAt.getName() + " to " + s.getName() + " costs " + df.format(money) + ". SmartCard has " + df.format(myBalance));
        }
         boardedAt = null;  
         isBoarded = false;

      }
      }

   public void addMoney(double d)
   {
      myBalance += d;
      System.out.println(df.format(d) + " added. Your new balance is " + df.format(myBalance)); 
   }

}
   
// // ***********  start a new class.  The new class does NOT have public or private.  ***/

 class Station
 {
    private int myZone;
    private String myName;
    
    public Station ()
    {
       myName = "No station name provided.";
       myZone = 0;
    }  
    
    public Station(String diffName, int diffZone)
    {
       myName = diffName;
       myZone = diffZone;
    }
    
    public String getName()
    {
      return myName;
    }
    
    public int getZone()
    {
      return myZone;
    }
 }

