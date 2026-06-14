//Lavanya Krishna || 03/14/2023 || Period:4


import java.io.*;
import java.util.*;

public class AuthorsNovelsMap
{
   public static void main(String[] args) throws IOException
   {
      Scanner keyboard = new Scanner(System.in);
      System.out.print("\nEnter input file name: ");
      String inFileName = keyboard.nextLine().trim()+".txt";
      Scanner inputFile = new Scanner(new File(inFileName));
      //System.out.print("\nEnter output file name: ");
      //String outFileName = keyboard.nextLine().trim();
   
      AuthorsMap authors = readAndMakeTheList(inputFile);
      PrintWriter outputFile = new PrintWriter(new FileWriter("authorsNovelsOut.txt"));
      outputFile.println( authors.toString() );
      inputFile.close(); 						
      outputFile.close();
      System.out.println("File created.");
   }
   
   public static AuthorsMap readAndMakeTheList(Scanner inputFile)
   {
      AuthorsMap theAuthors = new AuthorsMap();
      while(inputFile.hasNextLine())
      {
         theAuthors.readOneLine(inputFile.nextLine());
      }
      return theAuthors;
   }
}

class AuthorsMap extends TreeMap<String, Set<String>>
{
  /**   you get a TreeMap for free  **/

    
   /** extracts the author and book from oneLine.
       calls addAuthorOrNovel      
      */
   public void readOneLine(String oneLine) 
   {
      String[] splitLine = oneLine.split(",");
      String author = splitLine[0].trim().toUpperCase();
      String book = splitLine[1].trim();
      addAuthorOrNovel(author, book);
   }

   
   /**  either inserts a new Author mapping, or updates a previous Author mapping
        */
   public void addAuthorOrNovel(String name, String book)
   {
      name = name.toUpperCase();
      Set<String> novels = get(name);
      if (novels == null) {
         novels = new TreeSet<String>();
         put(name, novels);
      }
      novels.add(book);
   }

   
   public String toString() {
      StringBuilder s = new StringBuilder();
      for (String author : this.keySet()) {
         s.append(author).append(": ");
         Set<String> novels = this.get(author);
         int i = 0;
         for (String novel : novels) {
            s.append(novel);
            if (i < novels.size() - 1) {
               s.append(", ");
            }
            i++;
         }
         s.append("\n");
      }
      return s.toString();
   }
}


   

/**********************  SAMPLE RUN  ********************************
   /******** Output file for infile2:
   
   DOSTOEVSKI: Crime and Punishment, The Possessed, The Brothers Karamazov, The Grand Inquisitor
   FLAUBERT: Madame Bovary, A Simple Heart, Memoirs of a Madman, Sentimental Education
   STENDHAL: The Red and the Black
   TOLSTOY: Anna Karenina, War and Peace, The Death of Ivan Illyich, The Kreutzer Sonata
   
    **********************************/