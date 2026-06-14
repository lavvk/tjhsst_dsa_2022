// Name:   Lavanya Krishna
// Date:   09/06/2022
import java.util.*;
import java.io.*;
public class PigLatin
{
   public static void main(String[] args) 
   {
      part_1_using_pig();
      part_2_using_piglatenizeFile();
      
      /*  extension only    */
      // String pigLatin = pig("What!?");
      // System.out.print(pigLatin + "\t\t" + pigReverse(pigLatin));   //Yahwta!?
      // pigLatin = pig("{(Hello!)}");
      // System.out.print("\n" + pigLatin + "\t\t" + pigReverse(pigLatin)); //{(Yaholle!)}
      // pigLatin = pig("\"McDonald???\"");
      // System.out.println("\n" + pigLatin + "  " + pigReverse(pigLatin));//"YaDcmdlano???"
   }

   public static void part_1_using_pig()
   {
      Scanner sc = new Scanner(System.in); //input from the keyboard
      while(true)
      {
         System.out.print("\nWhat word? ");
         String s = sc.next();     //reads up to white space
         if(s.equals("-1"))
         {
            System.out.println("Goodbye!"); 
            System.exit(0);
         }
         String p = pig(s);
         System.out.println( p );
      }		
   }

   public static final String punct = ",./;:'\"?<>[]{}|`~!@#$%^&*()";
   public static final String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
   public static final String vowels = "AEIOUaeiou";
   public static final String yVal = "y";

   public static String pig(String s)
   {
   
      String sFin = "";

      if(s.length() == 0)
         return "";
   
      //remove and store the beginning punctuation 
      String startPunct = "";

      int a = 0;
      for(int b = 0; b<s.length(); b++)
      {
        if(!letters.contains(Character.toString(s.charAt(b)))) // if the char at i is not in letters aka a punct then add it to start punt
        {
         startPunct += Character.toString(s.charAt(b));
         a = 1+b;
         
        }
        else
        {
            break;
            
        }
      }
      startPunct = s.substring(0,a);
      s = s.substring(a);
   
      //remove and store the ending punctuation 
      String endPunct = "";

      int k = s.length();
      for(int i = s.length() - 1; i> -1; i--)
      {
        if(!letters.contains(Character.toString(s.charAt(i)))) // if the char at i is not in letters aka a punct then add it to start punt
        {
         endPunct += Character.toString(s.charAt(i));
         k = i;
         
        }
        else
        {
            break;
            
        }
      }
      endPunct = s.substring(k);
      s = s.substring(0,k);
      
    // finding i (index of first vowel)
    int indFirst = -1;
    for(int i = 0; i < s.length(); i++)
    {
      char c = s.charAt(i);
      if(vowels.contains(Character.toString(c)))
      {
         indFirst = i;
         break;
      }
    }
         
      //START HERE with the basic case:
      //     find the index of the first vowel  
      //     y is a vowel if it is not the first letter
      //     qu
      //     if no vowel has been found
      char x = s.charAt(0);
      boolean firstUpper = false;
      if(Character.isUpperCase(x)== true)
      {
        firstUpper = true;
        char y = Character.toLowerCase(x);
        s= s.replace(x,y); // replace upper letter with lower letter so full string is lowercase
      } 

      if(indFirst == 0) // first letter is vowel
      {
         sFin = (s + "way"); // full lowercase finished pig latin thing
         if(firstUpper == true) 
         {
            char n = sFin.charAt(0);
            if(Character.isLowerCase(n))
            {
               char m = Character.toUpperCase(n);
               sFin = sFin.replace(n,m); // lower with upper replace
            }
            
         }
         return startPunct + sFin + endPunct;
      }

      if(s.contains("y") && s.indexOf("y") != 0) // if string has y but its not the first letter
      {
          if(s.indexOf("y") < indFirst) // y is before first normal vowel
          {
            indFirst = s.indexOf("y"); // i is equal to y index
            sFin = s.substring(indFirst) + s.substring(0, indFirst) + "ay";
            if(firstUpper == true)
         {
            String n = sFin.substring(0,1);
            if(Character.isLowerCase(n.charAt(0)))
            {
               char m = Character.toUpperCase(n.charAt(0));
               n = n.replace(n.charAt(0),m);
               sFin = n + s.substring(indFirst + 1) + s.substring(0,indFirst) + "way";
            }
            
         }

         return startPunct + sFin + endPunct;


          }
          
      }  
     
      if(s.contains("y") && s.indexOf("y") == 0) // has y and is first letter
      {
         // print s. suub (ind first  + sub 0,1 + ay
         sFin = s.substring(indFirst) + s.substring(0,indFirst) + "ay";
         if(firstUpper == true)
         {
            String n = sFin.substring(0,1);
            if(Character.isLowerCase(n.charAt(0)))
            {
               char m = Character.toUpperCase(n.charAt(0));
               n = n.replace(n.charAt(0),m);
               sFin = n + s.substring(indFirst + 1) + s.substring(0,indFirst) + "ay";
            }
            
         }         return startPunct + sFin + endPunct;

      }  
      
      int u = s.indexOf("u");
      int q = s.indexOf("q");
      
      if(s.contains("qu") && vowels.contains(Character.toString(s.charAt(u+1)))) // contains qu and next letter aft u is vowel
      {
         if(q!=0) // if not first letter
         {
            for(int i = 0; i < q; i++) // check if other letters prev are vowels
            {
               if(vowels.contains(Character.toString(s.charAt(i)))) // if orev is vowel
               {
                  if(i == 0)
                  {
                     sFin = s + "way";
                  }
                  else
                  {
                     sFin = s.substring(i) + s.substring(0,i) + "ay";
                  }
               }
            }
         }
         else // if q is first letter
         {
            sFin = s.substring(u+1) + s.substring(0, u + 1) + "ay";
         }
         if(firstUpper == true)
         {
            String n = sFin.substring(0,1);
            if(Character.isLowerCase(n.charAt(0)))
            {
               char m = Character.toUpperCase(n.charAt(0));
               n = n.replace(n.charAt(0),m);
               sFin = n + s.substring(indFirst + 2) + s.substring(0,indFirst + 1) + "ay";
            }
            
         }  
         
         return startPunct + sFin + endPunct;

      }
         
               
      if(!vowels.contains(Character.toString(s.charAt(0))) && indFirst > 0) // first letter not vowel and contains a vowel
      {
         sFin = s.substring(indFirst) + s.substring(0,indFirst) + "ay";
         if(firstUpper == true)
         {
            String n = sFin.substring(0,1);
            if(Character.isLowerCase(n.charAt(0)))
            {
               char m = Character.toUpperCase(n.charAt(0));
               n = n.replace(n.charAt(0),m);
               sFin = n + s.substring(indFirst + 1) + s.substring(0,indFirst) + "ay";
            }
            
         }         
         return startPunct + sFin + endPunct;

      } 
              
      if(indFirst<0)  
      {
         return "**** NO VOWELS ****";
         
      }
      

      
            
      //is the first letter capitalized?
      
      
      //return the piglatinized word 
      
    return "";  
      
   }


   public static void part_2_using_piglatenizeFile() 
   {
      Scanner sc = new Scanner(System.in);
      System.out.print("input filename including .txt: ");
      String fileNameIn = sc.next();
      System.out.print("output filename including .txt: ");
      String fileNameOut = sc.next();
      piglatenizeFile( fileNameIn, fileNameOut );
      System.out.println("Piglatin done!");
   }

/****************************** 
*  piglatinizes each word in each line of the input file
*    precondition:  both fileNames include .txt
*    postcondition:  output a piglatinized .txt file 
******************************/
  public static void piglatenizeFile(String fileNameIn, String fileNameOut) 
   {
      Scanner infile = null;
      try
      {
         infile = new Scanner(new File(fileNameIn));  
      }
      catch(IOException e)
      {
         System.out.println("oops");
         System.exit(0);   
      }
   
      PrintWriter outfile = null;
      try
      {
         outfile = new PrintWriter(new FileWriter(fileNameOut));
      }
      catch(IOException e)
      {
         System.out.println("File not created");
         System.exit(0);
      }
   	//process each word in each line      
         while(infile.hasNextLine())
          {
              String s = infile.nextLine();
              String [] lol = s.split(" ");
              for(int i = 0; i < lol.length; i++)
              {
               outfile.write((pig(lol[i]) + " "));
              }
              if(infile.hasNextLine())
              {
               outfile.print("\n");
              }
           }

   
       outfile.close();
       infile.close();
  }
   
   /** EXTENSION: Output each PigLatin word in reverse, preserving before-and-after 
       punctuation.  
   */
   public static String pigReverse(String s)
   {
      if(s.length() == 0)
         return "";
         
      return "";   //just to compile   
   }
}

