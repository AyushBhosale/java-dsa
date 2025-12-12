import java.util.ArrayList;

public class Graph{
    static ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
    public static ArrayList<ArrayList<int[]>> addEdge(int[] edge){
        int[] tempEdge = {edge[1], edge[2]};
        // System.out.print(edge[1]+ " " + edge[2]);
        graph.get(edge[0]).add(tempEdge);
        return graph;
    }
    public static void printGraph(){
        for(int i=0; i<graph.size(); i++){

            System.out.println("Vertex " + i);
            for(int j = 0; j<graph.get(i).size(); j++){
                int[] tempEdge = graph.get(i).get(j);
                System.out.println("  neighbour: " + tempEdge[0]);
                System.out.println("  Weight: " + tempEdge[1]);
            }
        }
         System.out.println(graph);
    }
    public static void main(String args[]){
        int V = 5;
        int[][] edges =  {
            {0, 1, 5},
            {0, 2, 8},
            {1, 3, 2},
            {2, 3, 10},
            {3, 4, 3},
            {4, 0, 15} 
        };
        for (int i = 0; i < edges.length; i++) {
            graph.add(new ArrayList<>());
            addEdge(edges[i]);
        }
        printGraph();
    }
}
