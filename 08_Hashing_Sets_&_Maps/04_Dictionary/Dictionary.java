// Name: Lavanya Krishna
// Date: 03/14/2023
// Period: 4

import java.io.*;
import java.util.*;

public class Dictionary
{
   public static void main(String[] args) 
   {
      Scanner infile = null;
      PrintWriter outputFile = null;
      try
      {
         infile = new Scanner(new File("spanglish.txt"));
         outputFile = new PrintWriter(new FileWriter("dictionaryOutput.txt"));
      }
      catch(Exception e)
      {
         System.out.println( e );
      }
      
      Map<String, Set<String>> eng2spn = makeDictionary( infile );
      outputFile.println("ENGLISH TO SPANISH");
      outputFile.println(display(eng2spn));
   
      Map<String, Set<String>>spn2eng = reverse(eng2spn);
      outputFile.println("SPANISH TO ENGLISH");
      outputFile.println(display(spn2eng));
      outputFile.close();
      
      System.out.println("File created.");
   }
   
   public static Map<String, Set<String>> makeDictionary(Scanner infile)
   {
      Map<String, Set<String>> dictionary = new HashMap<String, Set<String>>();
      while (infile.hasNextLine())
      {
         String line = infile.nextLine();
         String[] words = line.split(" ");
         add(dictionary, words[0], words[1]);
      }
      return dictionary;
   }

   public static void add(Map<String, Set<String>> dictionary, String word, String translation)
   {
      if (!dictionary.containsKey(word))
      {
         dictionary.put(word, new HashSet<String>());
      }
      Set<String> translations = dictionary.get(word);
      translations.add(translation);
   }

   public static String display(Map<String, Set<String>> m)
   {
      String output = "";
      for (String key : m.keySet())
      {
         output += key + " : ";
         Set<String> values = m.get(key);
         for (String value : values)
         {
            output += value + " ";
         }
         output += "\n";
      }
      return output;
   }

   public static Map<String, Set<String>> reverse(Map<String, Set<String>> dictionary)
   {
      Map<String, Set<String>> reversed = new HashMap<String, Set<String>>();
      for (String key : dictionary.keySet())
      {
         Set<String> values = dictionary.get(key);
         for (String value : values)
         {
            if (!reversed.containsKey(value))
            {
               reversed.put(value, new HashSet<String>());
            }
            Set<String> translations = reversed.get(value);
            translations.add(key);
         }
      }
      return reversed;
   }
}




   /********************
	FILE INPUT:
   	holiday
		fiesta
		holiday
		vacaciones
		party
		fiesta
		celebration
		fiesta
     <etc.>
  *********************************** 
	FILE OUTPUT:
		ENGLISH TO SPANISH
			banana [banana]
			celebration [fiesta]
			computer [computadora, ordenador]
			double [doblar, doble, duplicar]
			father [padre]
			feast [fiesta]
			good [bueno]
			hand [mano]
			hello [hola]
			holiday [fiesta, vacaciones]
			party [fiesta]
			plaza [plaza]
			priest [padre]
			program [programa, programar]
			sleep [dormir]
			son [hijo]
			sun [sol]
			vacation [vacaciones]

		SPANISH TO ENGLISH
			banana [banana]
			bueno [good]
			computadora [computer]
			doblar [double]
			doble [double]
			dormir [sleep]
			duplicar [double]
			fiesta [celebration, feast, holiday, party]
			hijo [son]
			hola [hello]
			mano [hand]
			ordenador [computer]
			padre [father, priest]
			plaza [plaza]
			programa [program]
			programar [program]
			sol [sun]
			vacaciones [holiday, vacation]

**********************/