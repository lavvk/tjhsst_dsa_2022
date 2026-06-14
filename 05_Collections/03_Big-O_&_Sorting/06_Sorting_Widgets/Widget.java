// Name: Lavanya Krishna
// Date: 11/17/2022

class Widget implements Comparable<Widget>
{
   private int cubits, hands;
   public Widget(int c, int h){
      cubits = c;
      hands = h;
   }
   public int getCubits(){
      return cubits;
   }
   public int getHands(){
      return hands;
   }
   public void setCubits(int x){
      cubits = x;
   }
   public void setHands(int y){
      hands = y;
   }

   public int compareTo(Widget w){
   int comp = 0;
      if(cubits == w.getCubits()){
         if(hands == w.getHands())
            comp = 0;
         else if(hands > w.getHands())
            comp = 1;
         else if(hands < w.getHands())
            comp = -1;
      }
      else if(cubits < w.getCubits())
         comp = -1;
      else if(cubits > w.getCubits())
         comp = 1;
         return comp;
   }
   
   public boolean equals(Object o)
   {
      if(o instanceof Widget)
         return equals( (Widget) o);
      return false;
   }
   
   public boolean equals(Widget w)
   {
      return cubits == w.cubits && hands == w.hands;
   }
   
   @Override
   public String toString(){
      return cubits + " cubits " + hands + " hands";
   } 
}