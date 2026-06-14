//Name: Lavanya Krishna  Date: 01/12/2023  Period: 4

import java.io.*;
import java.util.*;

public class AuthorsNovels_shell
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
      String outStr = authors.toString();
      outputFile.println( outStr );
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
      Collections.sort(theList);
      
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
   public void addAuthorEntry(String name, String book)
   {
        name = name.toUpperCase();
        ListIterator<AuthorEntry> lst =  this.listIterator();
        
        boolean addChk = false;
        while (lst.hasNext())
        {
            if (!addChk){
                AuthorEntry str = lst.next();
                if (str.getName().contains(name))
                {
                    ArrayList<String> bookChk = str.getNovels();
                    if (bookChk.contains(book))
                    {
                        //this is duplicate data. So do not add
                    } else{
                        str.addNovel(book);
                        addChk = true;
                        break;
                    }                
                }
            }           
        }
        if (!addChk || this.size() == 0){ 
            AuthorEntry b = new AuthorEntry(name);        
            b.addNovel(book);
            this.add(b);
        }
   }

    @Override
    public String toString() {
        //List<String> retStr = new ArrayList<>();
        String retStr = "";    
        for (int i = 0; i < this.size(); i++) {
            boolean addComma = false;
            AuthorEntry e = this.get(i);
            ArrayList<String> bkPrn = e.getNovels();
            String tmpStr = e.getName() + " : ";
            if (bkPrn.size() > 1)
                addComma = true;
            ListIterator<String> bkLst = bkPrn.listIterator();
            while (bkLst.hasNext()){            
                String bkNovel = bkLst.next();
                tmpStr = tmpStr + bkNovel;
                if (addComma && bkLst.hasNext()){
                    tmpStr = tmpStr + ", ";
                }
            }
            tmpStr = tmpStr + "\n";
            retStr = retStr + tmpStr;        
        }
        return retStr;
    }

}

class AuthorEntry implements Comparable<AuthorEntry>
{
   //fields
    private String name;
    private String book;    
    private ArrayList<String> novels;
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<String> getNovels() {
        return novels;
    }

    public String getBook() {
        return book;
    }
    
    public void setBook(String book) {
        this.book = book;
    }

   //two constructors. argument n may be in lowercase. 
   public AuthorEntry(String n)
   {
      name = n.toUpperCase();
   }

   public AuthorEntry(String n, String book)
   {
      this.name = n.toUpperCase();
      this.book = book;
      addNovel(book);
   }
   
   /**  appends book to novels, but only if it is not already in that list.    
       */
   public void addNovel(String book)
   {
        if (novels == null)
            novels = new ArrayList<>();
        
        if (novels.contains(book))
        {
            return;
        }
        novels.add(book);        
   }
   
   /** two standard accessor methods  */
   
   
        
   /**  pre:  name is not an empty string.  novels might be an empty ArrayList.
       uses:  either a for-each loop or an iterator
       post:  returns a string representation of this AuthorEntry in the format as 
              shown on each line of the output file.  
     */
    public String toString()
    {
        String retStr = null;
        
        if (name != null && name.length() > 0)
        {
            String tempBk = "";
            if (novels != null)
            { 
                if (novels.size() > 0)
                {
                    tempBk = "";
                    for (String bookName : novels) {
                        if (tempBk.isEmpty())
                            tempBk = bookName;
                        else
                            tempBk = tempBk + ", " + bookName;
                    }
                }
            }
            retStr = name + ": " + tempBk;
        }
        return retStr;
    }

    @Override public int compareTo(AuthorEntry a)
    {
        // if the string are not equal
        if (this.name.compareTo(a.name) != 0) {
            return this.name.compareTo(a.name);
        }
        else {
            // we compare bookTitle if authorNames are equal
            return this.book.compareTo(a.book);
        }
    }

}

/*
   Extension   
 class Author extends ArrayList<String> implements Comparable<Author>
 {
 
 }
*/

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