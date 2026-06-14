// Name: Lavanya Krishna
 // Date: 03/20/2023
 // Period: 4

import java.util.*;

interface PolynomialInterface
{
   public void makeTerm(Integer exp, Integer coef);
   public Map<Integer, Integer> getMap();
   public double evaluateAt(double x);
   
   //precondition: both polynomials are in standard form
   //postcondition: terms with zero disappear. If all terms disappear (the size is zero), 
   //               add pair (0,0).
   public Polynomial add(Polynomial other);
   
   //precondition: both polynomials are in standard form
   //postcondition: terms with zero disappear. If all terms disappear (the size is zero), 
   //               add pair (0,0)
   public Polynomial multiply(Polynomial other);
   public String toString();
}

class Polynomial implements PolynomialInterface
{
   private Map<Integer, Integer> myPoly = new TreeMap<Integer, Integer>();
   public Polynomial() 
   {
   
   }
   public Polynomial(String s) {
      myPoly = new TreeMap<Integer, Integer>();
   
      String[] terms = s.split(" + ");
   
      for (String term : terms) 
      {
         int coef, exp;
         if (term.contains("x")) 
         {
            if (term.charAt(0) == 'x') 
            {
               coef = 1;
            } 
            else if (term.charAt(0) == '-' && term.charAt(1) == 'x') 
            {
               coef = -1;
            } 
            else 
            {
               coef = Integer.parseInt(term.trim().substring(0, term.indexOf("x")).trim());
            }
            if (term.contains("^")) 
            {
               exp = Integer.parseInt(term.trim().substring(term.indexOf("^")+1).trim());
            } 
            else 
            {
               exp = 1;
            }
         } 
         else 
         {
            coef = Integer.parseInt(term.trim());
            exp = 0;
         }
         makeTerm(exp, coef);
      }
   }


   public void makeTerm(Integer exp, Integer coef)
   {
      myPoly.put(exp,coef);
   }
   
   public Map<Integer, Integer> getMap()
   {
      return myPoly;
   }
   
   public double evaluateAt(double x)
   {
      double result = 0.0;
      for (Integer exp : myPoly.keySet()) 
      {
         Integer coef = myPoly.get(exp);
         result += coef * Math.pow(x, exp);
      }
      return result;
   }
   
   public Polynomial add(Polynomial other)
   {
      Polynomial sumPoly = new Polynomial();
      
      for (Integer exp : myPoly.keySet()) 
      {
         Integer coef = myPoly.get(exp);
         sumPoly.makeTerm(exp, coef);
      }
      
      
      for (Integer exp : other.getMap().keySet()) 
      {
         Integer coef = other.getMap().get(exp);
         
         if (sumPoly.getMap().containsKey(exp)) 
         {
         
            Integer sum = sumPoly.getMap().get(exp) + coef;
            if (sum != 0) 
            {
               sumPoly.makeTerm(exp, sum);
            } 
            else 
            {
               sumPoly.getMap().remove(exp);
            }
         } 
         
         else if (coef != 0) 
         {
            sumPoly.makeTerm(exp, coef);
         }
         
      }
      
      
      if (sumPoly.getMap().isEmpty()) 
      {
         sumPoly.makeTerm(0, 0);
      }
      return sumPoly;
   }
   
   public Polynomial multiply(Polynomial other)
   {
      Polynomial prodPoly = new Polynomial();
      
      for (Integer exp1 : myPoly.keySet()) 
      {
         for (Integer exp2 : other.getMap().keySet()) 
         {
            Integer exp = exp1 + exp2;
            Integer coef = myPoly.get(exp1) * other.getMap().get(exp2);
            if (prodPoly.getMap().containsKey(exp)) 
            {
               Integer sum = prodPoly.getMap().get(exp) + coef;
               if (sum != 0) 
               {
                  prodPoly.makeTerm(exp, sum);
               } 
               else 
               
               {
                  prodPoly.getMap().remove(exp);
               }
            } 
            
            else if (coef != 0) 
            {
               prodPoly.makeTerm(exp, coef);
            }
         }
      }
      
      if (prodPoly.getMap().isEmpty()) 
      {
         prodPoly.makeTerm(0, 0);
      }
      return prodPoly;
   }
   
   public String toString()
   {
      String toRet="";
      if(myPoly.isEmpty())
      {
         return toRet;
      }
      for(int exp : myPoly.keySet())
      {
         if(exp==0)
         {
            toRet=" + " + myPoly.get(exp);
         }
         else if(exp==1)
         {
            toRet= " + " + myPoly.get(exp) + "x" + toRet;
         }
         else
         {
            toRet=" + " + myPoly.get(exp) + "x^" + exp + toRet;
         }
       }
      while(toRet.contains("1x")) // if coef is 1 p much
      {
         toRet=toRet.substring(0,toRet.indexOf("1")) + toRet.substring(toRet.indexOf("1")+1);
      }
      
      toRet=toRet.substring(3);
      return toRet;
   }
}