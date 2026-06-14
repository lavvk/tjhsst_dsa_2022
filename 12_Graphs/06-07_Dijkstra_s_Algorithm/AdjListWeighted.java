// Name:   Lavanya Krishna
// Date:   06/06/2023
// period 4 kim
 
import java.util.*;
import java.io.*;

/* Resource classes and interfaces for 
 *              Graphs6: Dijkstra
 *              Graphs7: Dijkstra with Cities
 */

class Neighbor implements Comparable<Neighbor>
{
   //2 Neighbors are equal if and only if they have the same name
   //implement all methods needed for a HashSet and TreeSet to work with Neighbor objects
   private final wVertex target;
   private final double edgeDistance;
   
   public Neighbor(wVertex t, double d) 
   {
      target = t;
      edgeDistance = d;
   }
   
   
   //add all methods needed for a HashSet and TreeSet to function with Neighbor objects
   //use only target, not distances, since a vertex can't have 2 neighbors that have the same target
   //.........
   public wVertex getTarget() 
   {
      return target;
   }
   
   public double getEdgeDistance() 
   {
      return edgeDistance;
   }
   
   public int compareTo(Neighbor neighbor) {
      return target.compareTo(neighbor.getTarget());
   }
   
   public int hashCode(){
      return target.getName().hashCode();
   }
   
   public boolean equals(Neighbor neighbor) {
      return this.compareTo(neighbor) == 0;
   }

   
   public String toString()
   {
      return target.getName() + " " + edgeDistance;  
   }
}

 /**************************************************************/
class PQelement implements Comparable<PQelement> { 
//used just for a PQ, contains a wVertex and a distance, also previous that is used for Dijksra 7
//compareTo is using the distanceToVertex to order them such that the PriorityQueue works
//will be used by the priority queue to order by distance
 
   private wVertex vertex;
   private Double distanceToVertex; 
   private wVertex previous; //for Dijkstra 7
      
   public PQelement(wVertex v, double d) {
      vertex = v;
      distanceToVertex = d;
   }
   
   //getter and setter methods provided
 public wVertex getVertex() {
      return vertex;
   }

   public Double getDistanceToVertex() {
      return distanceToVertex;
   }

   public void setVertex(wVertex v) {
      vertex = v;
   }

   public void setDistanceToVertex(double d) {
      distanceToVertex = d;
   }
   
   
public wVertex getPrevious()  //Dijkstra 7
   {
      return this.previous;
   }
   public void setPrevious(wVertex v) //Dijkstra 7
   {
      this.previous = v;
   }

   public int compareTo(PQelement p) {
      return (int)(distanceToVertex - p.distanceToVertex);
   }

   public String toString() {
      return vertex.getName() + " " + distanceToVertex;
   }
}


/********************* wVertexInterface ************************/
interface wVertexInterface 
{
   public String getName();
   
   public Set<Neighbor> getNeighbors();
   
   /*  adds to the neighbors set  
       called at the beginning of the lab*/
   public void addAdjacent(wVertex v, double d); 
     
    /*returns an arraylist of PQelements that store distanceToVertex to another wVertex  */
   public ArrayList<PQelement> getAlDistanceToVertex();
   
   //returns the PQelement that has the vertex equal to v
   public PQelement getPQelement(wVertex v);
   
   /*
   postcondition: returns null if wVertex v is not in the alDistanceToVertex
                  or the distance associated with that wVertex in case there is a PQelement that has v as wVertex
   */
   public Double getDistanceToVertex(wVertex v);
   
   /*
   precondition:  v is not null
   postcondition: - if the alDistanceToVertex has a PQelement that has the wVertex component equal to v
                  it updates the distanceToVertex component to d
                  - if the alDistanceToVertex has no PQelement that has the wVertex component equal to v,
                  then a new PQelement is added to the alDistanceToVertex using v and d   
   */
   public void setDistanceToVertex(wVertex v, double d); 
 
   public String toString();  
 
}

class wVertex implements Comparable<wVertex>, wVertexInterface 
{ 
   public static final double NODISTANCE = Double.POSITIVE_INFINITY; //constant to be used in class
   private final String name;
   private Set<Neighbor> neighbors;  
   private ArrayList<PQelement> alDistanceToVertex; //should have no duplicates, enforced by the getter/setter methods
  
   /* constructor, accessors, modifiers  */ 
    public wVertex(String n) {
      name = n;
      neighbors = new HashSet<>();
      alDistanceToVertex = new ArrayList<>();
   }
   
   public String getName() {
      return name;
   }

   public Set<Neighbor> getNeighbors() {
      return neighbors;
   }

   public void addAdjacent(wVertex v, double d) {
      neighbors.add(new Neighbor(v, d));
   }

   public ArrayList<PQelement> getAlDistanceToVertex() {
      return alDistanceToVertex;
   }

   public PQelement getPQelement(wVertex v) {
      for (PQelement pqe : alDistanceToVertex) {
         if (pqe.getVertex() == v) {
            return pqe;
         }
      }
      return null;
   }


   public void setDistanceToVertex(wVertex v, double d) {
      PQelement pqe = getPQelement(v);
      if (pqe != null) {
        pqe.setDistanceToVertex(d);
      } 
      else 
      {
          pqe= new PQelement(v,d);
      }
   }

   public Double getDistanceToVertex(wVertex v) {
      PQelement pqe = getPQelement(v);
      if (pqe == null) {
          return null;
      }
      return pqe.getDistanceToVertex();
   }
   
   public int compareTo(wVertex v){
      return name.compareTo(v.name);
   }
   public boolean equals(wVertex v){
      return name.equals(v.getName());
   }
   public int hashCode(){
      return name.hashCode();
   }
   
   /* 2 vertexes are equal if and only if they have the same name
      add all methods needed for a HashSet and TreeSet to function with Neighbor objects
      use only target, not distances, since a vertex can't have 2 neighbors that have the same target   
   */
   
   public String toString()
   { 
      String toReturn = name;
      toReturn += " "+ neighbors;
      toReturn += " List: " + alDistanceToVertex; 
      return toReturn;
   }
}

/*********************   Interface for Graphs 6:  Dijkstra ****************/
interface AdjListWeightedInterface 
{
   public Set<wVertex> getVertices();  
   public Map<String, wVertex> getVertexMap();  //this is just for codepost testing
   public wVertex getVertex(String vName);
   /* 
      postcondition: if a Vertex with the name v exists, then the map is unchanged.
                     addVertex should work in O(logn)
   */
   public void addVertex(String vName);
   /*
      precondition:  both Vertexes, source and target, are already stored in the graph.
                     addEdge should work in O(1)
   */   
   public void addEdge(String source, String target, double d);
   public void minimumWeightPath(String vertexName); // Dijstra's algorithm
   public String toString();  
}  

 /***********************  Interface for Graphs 7:  Dijkstra with Cities   */
interface AdjListWeightedInterfaceWithCities 
{       
   public List<String> getShortestPathTo(wVertex vSource, wVertex target);
   public void readData(String vertexNames, String edgeListData) ;
}
 
/****************************************************************/ 
/**************** this is the graph  ****************************/
public class AdjListWeighted implements AdjListWeightedInterface//,AdjListWeightedInterfaceWithCities
{
   //we want our map to be ordered alphabetically by vertex name
   private Map<String, wVertex> vertexMap = new TreeMap<String, wVertex>();
   
   /* default constructor -- not needed!  */
  
   /* similar to AdjList, but handles distances (weights) and wVertex*/ 
    
    public Set<wVertex> getVertices(){
      TreeSet<wVertex> x = new TreeSet<>();
      for(String s : vertexMap.keySet()){
         x.add(vertexMap.get(s));
      }
      return x;
   }  
   public Map<String, wVertex> getVertexMap(){
      return vertexMap;
}   

public wVertex getVertex(String s){
      return vertexMap.get(s);
   }
  
   public void addVertex(String s){
      if(vertexMap.get(s) == null)
      {
         vertexMap.put(s, new wVertex(s));
      }
   }
     
   public void addEdge(String source, String target, double d){
      wVertex v = vertexMap.get(source);
      wVertex t = vertexMap.get(target);
      v.addAdjacent(t, d);
   }
   public void minimumWeightPath(String s){
      wVertex source = vertexMap.get(s);
      for(wVertex v : getVertices()){
         source.getAlDistanceToVertex().add(new PQelement(v, Double.POSITIVE_INFINITY));
      }
      source.setDistanceToVertex(source, 0.0);
      PriorityQueue<PQelement> pq = new PriorityQueue<>();
      pq.add(source.getPQelement(source));
      while(!pq.isEmpty()){
         PQelement removed = pq.remove();
         for(Neighbor x: removed.getVertex().getNeighbors()){
            double distance = removed.getDistanceToVertex() + x.getEdgeDistance();
            if(distance < source.getPQelement(x.getTarget()).getDistanceToVertex()){
               source.getPQelement(x.getTarget()).setDistanceToVertex(distance);
               pq.add(source.getPQelement(x.getTarget()));
            }
         }
      }
     
   }

   
   public String toString() {
      String result = "";
      for (wVertex vertex : vertexMap.values()) {
         result += vertex + "\n";
      }
      return result;
   }
   
   /*  Graphs 7 has two more methods */
   public List<String> getShortestPathTo(wVertex target)
   {
      return null;
   }

   public List<String> getShortestPathTo(wVertex source, wVertex target)
   {
      List<String> path = new ArrayList<String>();
      Double dTarget = source.getDistanceToVertex(target);
      if(dTarget == null || dTarget == Double.POSITIVE_INFINITY)
         return path;
      wVertex cur = target;
      path.add(0, cur.getName());
      while(cur != source)
      {
         double curDist = source.getDistanceToVertex(cur);
         wVertex prev = null;
         for(wVertex u : getVertices())
         {
            for(Neighbor n : u.getNeighbors())
            {
               if(n.getTarget() == cur)
               {
                  Double du = source.getDistanceToVertex(u);
                  if(du != null && du + n.getEdgeDistance() == curDist)
                  {
                     prev = u;
                     break;
                  }
               }
            }
            if(prev != null)
               break;
         }
         if(prev == null)
            return path;
         path.add(0, prev.getName());
         cur = prev;
      }
      return path;
   }

   public void readData(String vertexNames, String edgeListData)
   {
     /* use a try-catch  */
      try
      {
         Scanner sc = new Scanner(new File(vertexNames));
         int n = sc.nextInt();
         for(int i = 0; i < n; i++)
            addVertex(sc.next());
         sc.close();
         Scanner edges = new Scanner(new File(edgeListData));
         while(edges.hasNext())
         {
            String src = edges.next();
            String tgt = edges.next();
            double d = edges.nextDouble();
            addEdge(src, tgt, d);
         }
         edges.close();
      }
      catch(IOException e)
      {
         System.out.println("File not found");
      }
   }
}