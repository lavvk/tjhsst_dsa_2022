// Name: Lavanya Krishna
// Date: 05/05/2023
import java.util.*;
import java.io.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.swing.*;
public class HuffmanPix
{
   public static int WIDTH = 5;   // 500 x 500 is too big
   public static int HEIGHT = 5;

   public static void main(String[] args) throws IOException
   {
      Scanner keyboard = new Scanner(System.in);
      System.out.print("Encoding using Huffman codes");
      System.out.print("\nWhat image (including extension)? ");
      String pixName = keyboard.nextLine();
      ImageIcon i = new ImageIcon(pixName);
      BufferedImage bufImg = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);

      JFrame f = new JFrame("HuffmanPix");
      f.setSize(500,500);    // width, height
      f.setLocation(100,50);
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      f.setContentPane(new DisplayPix(bufImg, i));
      f.setVisible(true);

      System.out.print("\nEnter middle part of filename:  ");
      String middlePart = keyboard.nextLine();

      huffmanize( bufImg, middlePart );

      System.exit(0);
   }


   public static void huffmanize(BufferedImage bufImg, String middlePart) throws IOException
   {
      /*   your Huffman code goes  here  */
      Map<Integer, Integer> freq = new HashMap<Integer, Integer>();
      for(int y = 0; y < HEIGHT; y++)
         for(int x = 0; x < WIDTH; x++)
         {
            int rgb = bufImg.getRGB(x, y);
            freq.put(rgb, freq.getOrDefault(rgb, 0) + 1);
         }
      PriorityQueue<HuffmanNode> pq = new PriorityQueue<HuffmanNode>();
      for(Map.Entry<Integer, Integer> e : freq.entrySet())
         pq.add(new HuffmanNode(e.getKey(), e.getValue()));
      while(pq.size() > 1)
      {
         HuffmanNode left = pq.poll();
         HuffmanNode right = pq.poll();
         pq.add(new HuffmanNode(left.getFreq() + right.getFreq(), left, right));
      }
      HuffmanNode root = pq.poll();
      Map<Integer, String> codes = new HashMap<Integer, String>();
      buildCodes(root, "", codes);

      String code = "";
      for(int y = 0; y < HEIGHT; y++)
         for(int x = 0; x < WIDTH; x++)
            code += codes.get(bufImg.getRGB(x, y));

      String binaryFileName = "pix." + middlePart + ".txt";
      PrintWriter outfile = new PrintWriter(new FileWriter(binaryFileName));
      outfile.print(code);
      System.out.println("Pix done");

      Map<String, String> huffmanScheme = new HashMap<String,String>();
      String schemeFile = "schemePix."+ middlePart + ".txt";
      PrintWriter outfile2 = new PrintWriter(new FileWriter(schemeFile));
      outfile2.println(""+ WIDTH +" " + HEIGHT);    //outputs the width x height
      String scheme = "";
      for(Map.Entry<Integer, String> e : codes.entrySet())
         scheme += e.getKey() + ": " + e.getValue() + "\n";
      outfile2.println( scheme.trim() );
      System.out.println("Scheme done");

      outfile.close();
      outfile2.close();
   }

   /*  several Huffman methods go here  */
   public static void buildCodes(HuffmanNode node, String path, Map<Integer, String> codes)
   {
      if(node == null)
         return;
      if(node.isLeaf())
      {
         codes.put(node.getColor(), path);
         return;
      }
      buildCodes(node.getLeft(), path + "0", codes);
      buildCodes(node.getRight(), path + "1", codes);
   }

}


  /*
  * This node stores two values.
  * The compareTo method must ensure that the lowest frequency has the highest priority.
  */
class HuffmanNode implements Comparable<HuffmanNode>
{
   private int color;
   private int freq;
   private HuffmanNode left, right;

   public HuffmanNode(int color, int freq)
   {
      this.color = color;
      this.freq = freq;
   }
   public HuffmanNode(int freq, HuffmanNode left, HuffmanNode right)
   {
      this.freq = freq;
      this.left = left;
      this.right = right;
   }
   public int getColor() { return color; }
   public int getFreq() { return freq; }
   public HuffmanNode getLeft() { return left; }
   public HuffmanNode getRight() { return right; }
   public boolean isLeaf() { return left == null && right == null; }
   public int compareTo(HuffmanNode o) { return freq - o.freq; }
}
  /*
  * Minimum code necessary to display a BufferedImage.
  */
class DisplayPix extends JPanel
{
   private BufferedImage img;
   private Graphics g;
   public DisplayPix(BufferedImage bufImg, ImageIcon i)   //for Huffman
   {
      int w = bufImg.getWidth();
      int h = bufImg.getHeight();
      img = bufImg;
      g = bufImg.getGraphics();
      g.drawImage( i.getImage() , 0 , 0 , w , h, null );
   }
   public DisplayPix(BufferedImage bufImg)              //for deHuffman
   {
      img = bufImg;
   }
   public void paintComponent(Graphics g)
   {
      g.drawImage( img , 0 , 0 , getWidth() , getHeight() , null );
   }
}
