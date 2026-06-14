//Name: Lavanya Krishna  Date: 01/12/2023  Period: 4

import java.io.*;
import java.util.*;

public class AuthorsNovels
{
   public static void main(String[] args) throws IOException
   {
      /*   test the AuthorEntry object  */
      AuthorEntry a = new AuthorEntry("Aaaa");
      System.out.println("name: " + a.getName());
      System.out.println("AuthorEntry.toString(): " + a);
      AuthorEntry b = new AuthorEntry("Dd", "y");
      System.out.println("name: " + b.getName());
      b.addNovel("z");
      b.addNovel("y");
      b.addNovel("x");
      System.out.println("AuthorEntry.toString(): " + b);
      System.out.println(b.compareTo(a));   // 3
      System.out.println(a.compareTo(b));   // -3
      
      /*  start the lab  */
      Scanner keyboard = new Scanner(System.in);
      System.out.print("\nEnter input file name: ");
      String inFileName = keyboard.nextLine().trim()+".txt";
      Scanner inputFile = new Scanner(new File(inFileName));
      //System.out.print("\nEnter output file name: ");
      //String outFileName = keyboard.nextLine().trim();
      AuthorList authors = readAndMakeTheList(inputFile);
      String outFileName = "authorsNovelsOut.txt";
      PrintWriter outputFile = new PrintWriter(new FileWriter(outFileName));
      outputFile.println( authors.toString() );
      inputFile.close(); 						
      outputFile.close();
      System.out.println("Done.");
   }
   
   public static AuthorList readAndMakeTheList(Scanner inputFile)
   {
      AuthorList theList = new AuthorList();
      while(inputFile.hasNextLine())
      {
         theList.readOneLine(inputFile.nextLine());
      }
      return theList;
   }
}

class AuthorList extends ArrayList<AuthorEntry>
{
    /**   you get an ArrayList for free   **/
   public AuthorList()
   {
      super();
   }
     /** extracts the author and book from oneLine.
         calls addAuthorEntry      
      */
   public void readOneLine(String oneLine) 
   {       
      String author; 
      String book;
      int pos = oneLine.indexOf(",");
      if (pos > 0){ // If pos is -1, it means it is empty line
         author = oneLine.substring(0,pos);
         book = oneLine.substring(pos+1);
         addAuthorEntry(author, book);
      }   
   }   
    /** use a listIterator.  Needs to call .previous() 
          either inserts a new AuthorEntry object, or 
          adds a novel to a previous AuthorEntry object,
          in alphabetic order
    */
   public void addAuthorEntry(String name, String book) {
      name = name.toUpperCase();
   // create new AuthorEntry object
      AuthorEntry newAuthor = new AuthorEntry(name, book);
   // get list iterator
      ListIterator<AuthorEntry> iterator = this.listIterator();
   // iterate through list
      while (iterator.hasNext()) {
         AuthorEntry current = iterator.next();
      // check if new author should be inserted before current author
         if (newAuthor.compareTo(current) < 0) {
            iterator.previous();
            iterator.add(newAuthor);
            return;
         } else if (newAuthor.getName().equalsIgnoreCase(current.getName())) {
         // if author already exists, add novel to existing entry
            current.addNovel(book);
            return;
         }
      }
      iterator.add(newAuthor);
   }
   
   public String toString() {
      String listString = "";
      for (AuthorEntry author : this) {
         listString += author.toString().toUpperCase() + "\n";
      }
      listString = listString.toUpperCase();
      return listString;
   }
}

class AuthorEntry implements Comparable<AuthorEntry>
{
   //fields
   private String name;
   private ArrayList<String> novels;
   
   //two constructors. argument n may be in lowercase. 
   public AuthorEntry(String name) {
      this.name = name.toUpperCase();
      this.novels = new ArrayList<String>();
   }

   public AuthorEntry(String name, String novel) {
      this.name = name.toUpperCase();
      this.novels = new ArrayList<String>();
      this.novels.add(novel);
   }   
   /**  appends book to novels, but only if it is not already in that list.    
       */
   public void addNovel(String book) {
      if (!this.novels.contains(book)) {
         this.novels.add(book);
      }
   }
   
   /** two standard accessor methods  */
   public String getName() {
      return this.name.toUpperCase();
   }

   public ArrayList<String> getNovels() {
      return this.novels;
   }
   public void removeNovel(String novel) {
      this.novels.remove(novel);
   } 
   
   @Override
   public int compareTo(AuthorEntry other) {
      // compare by name
      return this.name.compareTo(other.name);
   }

        
   /**  pre:  name is not an empty string.  novels might be an empty ArrayList.
       uses:  either a for-each loop or an iterator
       post:  returns a string representation of this AuthorEntry in the format as 
              shown on each line of the output file.  
     */
   public String toString()
    {
       String finstr = "";
       String temp = "";
       int numb = novels.size()-1;
       if (numb + 1 == 0)
          finstr = name;
       else{
          for(int i=0; i< numb; i++)
             temp += novels.get(i) + ", ";
          temp += novels.get(numb) ;
          finstr = name + ": " + temp;
       }
      
      
       return finstr;
    }
 
}




/*
   Extension   
   */
class Author extends ArrayList<String> implements Comparable<Author>
{
   public int compareTo(Author other) {
      return this.get(0).compareTo(other.get(0));
   }
}


/**********************  SAMPLE RUN  ********************************
 name: AAAA
 novels: []
 toString(): AAAA
 name: DD
 novels: [y, z, x]
 toString(): DD: y, z, x
 3
 -3
 
 Enter input file name: infile2
 Done.
 
 **********************************************************/
   /******** Output file for infile2:
   
   DOSTOEVSKI: Crime and Punishment, The Possessed, The Brothers Karamazov, The Grand Inquisitor
   FLAUBERT: Madame Bovary, A Simple Heart, Memoirs of a Madman, Sentimental Education
   STENDHAL: The Red and the Black
   TOLSTOY: Anna Karenina, War and Peace, The Death of Ivan Illyich, The Kreutzer Sonata
   
    */