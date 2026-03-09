import java.util.ArrayList; 
public class bfs{
    //for directed graph
    static class Edge{
        //src = source
        //dest = destination
        int src;
        int dest;
        //int wt;
        //constructor
        public Edge(int s, int d) {
            //initialization
            this.src = s;
            this.dest = d;
          //  this.wt = w; 
            //this keyword is used to refer to the current object of the class;
            }        
    }
    public static void createGraph(ArrayList<Edge> graph[]){
        for(int i=0; i< graph.length; i++){
            graph [i] = new ArrayList<Edge>();
        }
         graph[0].add (new Edge(0, 1 ));
         graph[0].add (new Edge(0, 2 ));

         graph[1].add (new Edge(1, 0 ));
         graph[1].add (new Edge(1, 3 ));

         graph[2].add (new Edge(2, 0));
         graph[2].add (new Edge(2, 4));

         graph[3].add (new Edge(3, 1 ));
         graph[3].add (new Edge(3, 4 )); 
         graph[3].add (new Edge(3, 5 ));

         graph[4].add (new Edge(4, 2 ));
         graph[4].add (new Edge(4, 3 ));
         graph[4].add (new Edge(3, 5 ));


         graph[3].add (new Edge(3, 5 ));


         
    }
    public static void main(String[] args)    {
        //number of vertices
        int v = 4;
        //graph is represented as an array of ArrayList
        ArrayList<Edge> graph[] = new ArrayList[v];
        //initialization of graph
        createGraph(graph);
        //print 2's neighbours
        for(int i = 0; i<graph[2].size(); i++){
            Edge e = graph[2].get(i);
            System.out.println(e.dest +  " "); 
        }
   }
}