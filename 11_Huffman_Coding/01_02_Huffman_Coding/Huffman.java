// name: Lavanya Krishna
// Date: may 18 2023
// period 4

import java.util.*;
import java.io.*;

public class Huffman {
   public static Scanner keyboard = new Scanner(System.in);

   public static void main(String[] args) throws IOException {
      System.out.println("Encoding using Huffman codes");

      System.out.print("\nWhat message? ");
      String message = keyboard.nextLine();

      System.out.print("\nEnter middle part of filename: ");
      String middlePart = keyboard.next();

      huffmanize(message, middlePart);
   }

   public static void huffmanize(String message, String middlePart) throws IOException {
      // Make a frequency table of the letters
      Map<Character, Integer> frequencyTable = new HashMap<>();
      for (char ch : message.toCharArray()) {
         frequencyTable.put(ch, frequencyTable.getOrDefault(ch, 0) + 1);
      }

      // Put each letter-frequency pair into a HuffmanTreeNode
      PriorityQueue<HuffmanTreeNode> pq = new PriorityQueue<>();
      for (Map.Entry<Character, Integer> entry : frequencyTable.entrySet()) {
         pq.offer(new HuffmanTreeNode(entry.getKey(), entry.getValue()));
      }

      // Use the priority queue of nodes to build the Huffman tree
      while (pq.size() > 1) {
         HuffmanTreeNode left = pq.poll();
         HuffmanTreeNode right = pq.poll();
         HuffmanTreeNode merged = new HuffmanTreeNode('\0', left.getFrequency() + right.getFrequency(), left, right);
         pq.offer(merged);
      }

      HuffmanTreeNode huffmanTree = pq.poll();

      // Process the string letter-by-letter and search the tree for the letter
      StringBuilder binaryMessage = new StringBuilder();
      for (char ch : message.toCharArray()) {
         String path = huffmanTree.getPath(ch);
         if (path != null) {
            binaryMessage.append(path);
         }
      }

      // Write the binary message to the hard drive
      String messageFileName = "message." + middlePart + ".txt";
      try (PrintWriter messageWriter = new PrintWriter(new FileWriter(messageFileName))) {
         messageWriter.print(binaryMessage);
      }

      // Write the scheme to the hard drive
      String schemeFileName = "scheme." + middlePart + ".txt";
      try (PrintWriter schemeWriter = new PrintWriter(new FileWriter(schemeFileName))) {
         huffmanTree.printScheme(schemeWriter);
      }

      System.out.println("Binary message written to " + messageFileName);
      System.out.println("Scheme written to " + schemeFileName);
   }
}

class HuffmanTreeNode implements Comparable<HuffmanTreeNode> {
   private char letter;
   private int frequency;
   private HuffmanTreeNode left;
   private HuffmanTreeNode right;

   public HuffmanTreeNode(char letter, int frequency) {
      this.letter = letter;
      this.frequency = frequency;
   }

   public HuffmanTreeNode(char letter, int frequency, HuffmanTreeNode left, HuffmanTreeNode right) {
      this.letter = letter;
      this.frequency = frequency;
      this.left = left;
      this.right = right;
   }

   public int getFrequency() {
      return frequency;
   }

   public String getPath(char target) {
      return getPathHelper(target, "");
   }

   private String getPathHelper(char target, String path) {
      if (letter == target) {
         return path;
      }

      if (left != null) {
         String leftPath = left.getPathHelper(target, path + "0");
         if (leftPath != null) {
            return leftPath;
         }
      }

      if (right != null) {
         String rightPath = right.getPathHelper(target, path + "1");
         if (rightPath != null) {
            return rightPath;
         }
      }

      return null;
   }

   public void printScheme(PrintWriter writer) {
      printSchemeHelper(writer, "");
   }

   private void printSchemeHelper(PrintWriter writer, String path) {
      if (left == null && right == null) {
         writer.println(letter + ": " + path);
      }

      if (left != null) {
         left.printSchemeHelper(writer, path + "0");
      }

      if (right != null) {
         right.printSchemeHelper(writer, path + "1");
      }
   }

   public int compareTo(HuffmanTreeNode other) {
      return Integer.compare(this.frequency, other.frequency);
   }
}