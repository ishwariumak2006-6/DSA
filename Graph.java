package Algorithms;
import java.util.*;

    public class Graph {
         int numV;
         List<List<Integer>> adj;
        public Graph(int V) {
            this.numV = V;
            adj = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }
        }

         void addEdge(int u, int v) {
            adj.get(u).add(v);
        }

         void DFS(int v, boolean[] visited) {
            visited[v] = true;
            for (int neighbor : adj.get(v)) {
                if (!visited[neighbor]) {
                    DFS(neighbor, visited);
                }
            }
        }

         Graph getReverse() {
            Graph GRev = new Graph(numV);
            for (int i = 0; i < numV; i++) {
                for (int neighbor : adj.get(i)) {
                    GRev.addEdge(neighbor, i);
                }
            }
            return GRev;
        }

        public boolean isStronglyConnected() {

            boolean[] visited = new boolean[numV];
            //step1
            DFS(0, visited);

            //step2
            for (boolean v : visited) {
                if (!v) {
                    return false;
                }
            }
            //step3
            Graph GRev = getReverse();

            Arrays.fill(visited, false);
            //step4
            GRev.DFS(0, visited);

            for (boolean v : visited) {
                if (!v) {
                    return false;
                }
            }

            return true;
        }
        void displayList() {

            for(List<Integer> current : adj){
                for (Integer i : current){
                    System.out.print(i + "->");
                }
                System.out.println("null");
            }
        }

        public static void main(String[] args) {
            Graph graph = new Graph(5);
            graph.addEdge(0, 1);
            graph.addEdge(1, 2);
            graph.addEdge(2, 0);
            graph.addEdge(1, 3);
            graph.addEdge(3, 4);
            graph.addEdge(4, 1);


            //graph.displayList();
            if (graph.isStronglyConnected()) {
                System.out.println("The graph is strongly connected.");
            } else {
                System.out.println("The graph is not strongly connected.");
            }
        }
    }

