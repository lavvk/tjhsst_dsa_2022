//lavanya krishna
// june 1 2023
// period 4

import java.util.*;
import java.io.*;

interface VertexInterface {
    public String getName();
    public HashSet<Vertex> getAdjacencies();
    public void addAdjacent(Vertex v);
    public String toString();
}

class Vertex implements VertexInterface, Comparable<Vertex> {
    private final String name;
    private HashSet<Vertex> adjacencies;

    public Vertex(String name) {
        this.name = name;
        this.adjacencies = new HashSet<>();
    }

    public String getName() {
        return name;
    }

    public HashSet<Vertex> getAdjacencies() {
        return adjacencies;
    }

    public void addAdjacent(Vertex v) {
        adjacencies.add(v);
    }

    public String toString() {
        ArrayList<Vertex> sortedAdjacencies = new ArrayList<>(adjacencies);
        int n = sortedAdjacencies.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (sortedAdjacencies.get(j).compareTo(sortedAdjacencies.get(j + 1)) > 0) {
                    Vertex temp = sortedAdjacencies.get(j);
                    sortedAdjacencies.set(j, sortedAdjacencies.get(j + 1));
                    sortedAdjacencies.set(j + 1, temp);
                }
            }
        }

        String toRet = name + " [";
        boolean isFirst = true;
        for (Vertex v : sortedAdjacencies) {
            if (isFirst) {
                toRet += v.getName();
                isFirst = false;
            } else {
                toRet += " " + v.getName();
            }
        }
        toRet += "]";
        return toRet;
    }

    public int compareTo(Vertex other) {
        return this.name.compareTo(other.name);
    }
}

interface AdjListInterface {
    public Set<Vertex> getVertices();
    public Vertex getVertex(String vName);
    public Map<String, Vertex> getVertexMap();
    public void addVertex(String vName);
    public void addEdge(String source, String target);
    public String toString();
}

interface DFS_BFS {
   public String depthFirstSearch(String name);
   public String breadthFirstSearch(String name);
   public String depthFirstRecur(String name);
   public List<Vertex> depthFirstRecurHelper(Vertex v, List<Vertex> reachable);
}

interface EdgeListWithCities {
   public void readData(String cities, String edges) throws FileNotFoundException;
   public int edgeCount();
   public int vertexCount();
   public boolean isReachable(String source, String target);
   public boolean isStronglyConnected();
}

public class AdjList implements AdjListInterface, DFS_BFS, EdgeListWithCities {
    private Map<String, Vertex> vertexMap;

    public AdjList() {
        vertexMap = new TreeMap<>();
    }

    public Set<Vertex> getVertices() {
        return new HashSet<>(vertexMap.values());
    }

    public Vertex getVertex(String vName) {
        return vertexMap.get(vName);
    }

    public Map<String, Vertex> getVertexMap() {
        return vertexMap;
    }

    public void addVertex(String vName) {
        if (!vertexMap.containsKey(vName)) {
            Vertex v = new Vertex(vName);
            vertexMap.put(vName, v);
        }
    }

    public void addEdge(String source, String target) {
        Vertex s = vertexMap.get(source);
        Vertex t = vertexMap.get(target);

        if (s != null && t != null){

        s.addAdjacent(t);
}
    }

    public String toString() {
        String result = "";
        for (Vertex v : vertexMap.values()) {
            result += v.toString() + "\n";
        }
        return result;
    }

           public String depthFirstSearch(String name) {
        ArrayList<Vertex> al = new ArrayList<>();
        Stack<Vertex> stk = new Stack<>();
        HashSet<Vertex> visited = new HashSet<>();

        Vertex start = vertexMap.get(name);
        if (start == null)
            return "";

        stk.push(start);

        while (!stk.isEmpty()) {
            Vertex popped = stk.pop();
            if (!visited.contains(popped)) {
                visited.add(popped);
                al.add(popped);
                for (Vertex v : popped.getAdjacencies()) {
                    stk.push(v);
                }
            }
        }

        String toRet = "";
        for (Vertex v : al) {
            toRet += v.getName() + " ";
        }
        return toRet;
    }

    public String breadthFirstSearch(String name) {
        ArrayList<Vertex> al = new ArrayList<>();
        Queue<Vertex> queue = new LinkedList<>();
        HashSet<Vertex> visited = new HashSet<>();

        Vertex start = vertexMap.get(name);
        if (start == null)
            return "";

        queue.add(start);

        while (!queue.isEmpty()) {
            Vertex popped = queue.poll();
            if (!visited.contains(popped)) {
                visited.add(popped);
                al.add(popped);
                for (Vertex v : popped.getAdjacencies()) {
                    queue.add(v);
                }
            }
        }

        String toRet = "";
        for (Vertex v : al) {
            toRet += v.getName() + " ";
        }
        return toRet;
    }

        public String depthFirstRecur(String name) {
        List<Vertex> reachable = new ArrayList<>();
        Vertex start = vertexMap.get(name);
        if (start == null)
            return "";

        depthFirstRecurHelper(start, reachable);

        String toRet = "";
        for (Vertex v : reachable) {
            toRet += v.getName() + " ";
        }
        return toRet;
    }

    public List<Vertex> depthFirstRecurHelper(Vertex v, List<Vertex> reachable) {
        reachable.add(v);
        for (Vertex adj : v.getAdjacencies()) {
            if (!reachable.contains(adj)) {
                depthFirstRecurHelper(adj, reachable);
            }
        }
        return reachable;
    }

public void readData(String cities, String edges) throws FileNotFoundException {
    Scanner city_infile = new Scanner(new File(cities));
    while (city_infile.hasNext())
       addVertex(city_infile.next());
    Scanner edge_infile = new Scanner(new File(edges));
    while (edge_infile.hasNext()) {
       String source = edge_infile.next();
       String target = edge_infile.next();
       addVertex(source);
       addVertex(target);
       addEdge(source, target);
    }
 }

 public int edgeCount() {
    int count = 0;
    for (Vertex v : getVertices())
       count += v.getAdjacencies().size();
    return count;
 }

 public int vertexCount() {
    return getVertices().size();
 }

 public boolean isReachable(String source, String target) {
    Vertex start = vertexMap.get(source);
    if (start == null || vertexMap.get(target) == null)
       return false;

    ArrayList<Vertex> al = new ArrayList<>();
    Queue<Vertex> queue = new LinkedList<>();
    HashSet<Vertex> visited = new HashSet<>();

    queue.add(start);

    while (!queue.isEmpty()) {
       Vertex popped = queue.poll();
       if (popped.getName().equals(target))
          return true;
       if (!visited.contains(popped)) {
          visited.add(popped);
          al.add(popped);
          for (Vertex v : popped.getAdjacencies()) {
             queue.add(v);
          }
       }
    }

    return false;
 }

 public boolean isStronglyConnected() {
    for (Vertex source : getVertices()) {
       for (Vertex target : getVertices()) {
          if (source != target && !isReachable(source.getName(), target.getName())) {
             return false;
          }
       }
    }
    return true;
 } //return true if every vertex is reachable from every 
                                          //other vertex, otherwise false 
}