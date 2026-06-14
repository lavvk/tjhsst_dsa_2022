//name: Lavanya Krishna      date: 02/02/2023   period: 4

import java.util.*;
import java.io.*;

public class Cashiers {
   public static final int CUSTOMERS_PER_MINUTE = 2;

   public static void main(String[] args) {
      System.out.println("Cashiers and Customers Simulation! ");
      Scanner kb = new Scanner(System.in);
      System.out.print("How many cashiers? ");
      int number_of_cashiers = kb.nextInt();
      System.out.print("How long, in minutes, should the simulation run? ");
      //Save current screen system.out for later use
      PrintStream prevConsole = System.out;
      int time = kb.nextInt();
     
     try {
         PrintStream outfile = new PrintStream(new File("customerWaitTimes.txt"));
         System.setOut(outfile);
         waitTimes(time, number_of_cashiers, outfile, prevConsole);
         kb.close();
      } catch (FileNotFoundException e) {
         System.out.println("Error opening the file customerWaitTimes.txt.");
         System.exit(0);
      }
   }

   public static void outputCashiersAndQueues(int min, ArrayList<Queue<Customer>> cashier, PrintStream setPrintStreamConsole) {
      System.setOut(setPrintStreamConsole);
      System.out.println("minute " + min + ": ");
      for (Queue<Customer> q : cashier) {
         System.out.print("          ");
         for (Customer c : q)
            System.out.print(c.getTimeSpentAtCashier() + " ");
         System.out.println();
      }
   }

   public static double calculateAverage(int totalMinutes, int customers) {
      return (int) (1.0 * totalMinutes / customers * 10) / 10.0;
   }

   public static void waitTimes(int time, int number_of_cashiers, PrintStream outputFileConsole, PrintStream outputScreenConsole) {
      int customers = 0;
      int customersCheckedOut = 0;
      int thisCustomersTime = 0;
      int totalMinutes = 0;
      int longestWaitTime = 0;
      int longestQueue = 0;

      ArrayList<Queue<Customer>> cashiers = new ArrayList<>();
      for (int i = 0; i < number_of_cashiers; i++) {
         cashiers.add(new LinkedList<Customer>());
      }
      /***************************************
       * Write your code for the simulation.
       * call outputCashiersAndQueues() to write the queues to the screen.
       **********************************/
      Random rand = new Random();
      for (int minute = 0; minute < time; minute++) {
         int customersArriving = 2;
         customers += customersArriving;
         for (int i = 0; i < cashiers.size(); i++) {
            Queue<Customer> currentQueue = cashiers.get(i);
            if (!currentQueue.isEmpty()) {
               Customer currentCustomer = currentQueue.peek();
               if (currentCustomer.timeSpentAtCashier == 0) {
                  currentCustomer.timeSpentAtCashier = rand.nextInt(5) + 2;
               }
               currentCustomer.timeSpentAtCashier--;
               if (currentCustomer.timeSpentAtCashier == 0) {
                  currentQueue.poll();
                  customersCheckedOut++;
                  thisCustomersTime = minute - currentCustomer.arrivedAt + 1;                  
                  totalMinutes += thisCustomersTime;
                  if (thisCustomersTime > longestWaitTime) {
                     longestWaitTime = thisCustomersTime;
                  }
               }
            }
         }
         for (int i = 0; i < customersArriving; i++) {
            int shortestQueueIndex = 0;
            for (int j = 1; j < cashiers.size(); j++) {
               if (cashiers.get(j).size() < cashiers.get(shortestQueueIndex).size()) {
                  shortestQueueIndex = j;
               }
            }
            Customer newCustomer = new Customer();
            newCustomer.arrivedAt = minute;
            cashiers.get(shortestQueueIndex).add(newCustomer);
         }
         outputCashiersAndQueues(minute, cashiers, outputFileConsole);
         System.out.println("*****");
         outputCashiersAndQueues(minute, cashiers, outputScreenConsole);
         System.out.println("*****");
         for (int i = 0; i < cashiers.size(); i++) {
            int currentQueueSize = cashiers.get(i).size();
            if (currentQueueSize > longestQueue) {
               longestQueue = currentQueueSize;
            }
         }
      }
      /* report the data to the screen */
      System.setOut(outputScreenConsole);
      System.out.println("Number of cashiers = " + number_of_cashiers);
      System.out.println("Customers joining each minute = " + CUSTOMERS_PER_MINUTE);
      System.out.println("Customers who joined queues = " + customers);
      System.out.println("Customers who were checked out = " + customersCheckedOut);
      System.out.println("Total wait = " + totalMinutes);
      System.out.println(
            "Average wait time of those who were checked out = " + calculateAverage(totalMinutes, customersCheckedOut));
      System.out.println("Longest wait time of those who were checked out = " + longestWaitTime);
      System.out.println("Longest queue of customers = " + longestQueue);
     /* System.setOut(outputFileConsole);
      System.out.println("Number of cashiers = " + number_of_cashiers);
      System.out.println("Customers joining each minute = " + CUSTOMERS_PER_MINUTE);
      System.out.println("Customers who joined queues = " + customers);
      System.out.println("Customers who were checked out = " + customersCheckedOut);
      System.out.println("Total wait = " + totalMinutes);
      System.out.println(
            "Average wait time of those who were checked out = " + calculateAverage(totalMinutes, customersCheckedOut));
      System.out.println("Longest wait time of those who were checked out = " + longestWaitTime);
      System.out.println("Longest queue of customers = " + longestQueue);*/
   }

   static class Customer {
      private int arrivedAt;
      private int timeSpentAtCashier;

      public Customer() {
         arrivedAt = 0;
         timeSpentAtCashier = (int) (Math.random() * 5 + 2);
      }

      public int getArrivedAt() {
         return arrivedAt;
      }

      public int getTimeSpentAtCashier() {
         return timeSpentAtCashier;
      }

      public String toString() {
         return arrivedAt + ":" + timeSpentAtCashier ;
      }
   }
}

/******************************************************
 * Cashiers and Customers Simulation!
 * How many cashiers? 3
 * How long, in minutes, should the simulation run? 10
 * minute 0:
 * 4
 * 5
 *
 * minute 1:
 * 3 6
 * 4
 * 5
 * minute 2:
 * 2 6
 * 3 3
 * 4 6
 * minute 3:
 * 1 6 6
 * 2 3 6
 * 3 6
 * minute 4:
 * 6 6 5
 * 1 3 6
 * 2 6 6
 * minute 5:
 * 5 6 5 4
 * 3 6 5
 * 1 6 6
 * minute 6:
 * 4 6 5 4
 * 2 6 5 5
 * 6 6 2
 * minute 7:
 * 3 6 5 4 3
 * 1 6 5 5
 * 5 6 2 4
 * minute 8:
 * 2 6 5 4 3
 * 6 5 5 5
 * 4 6 2 4 5
 * minute 9:
 * 1 6 5 4 3 5
 * 5 5 5 5 3
 * 3 6 2 4 5
 * Number of cashiers = 3
 * Customers joining each minute = 2
 * Customers who joined queues = 20
 * Customers who were checked out = 4
 * Average wait time of those who were checked out = 6.0
 * Longest wait time of those who were checked out = 7
 * Longest queue of customers = 6
 *
 ****************************************************/