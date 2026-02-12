package Algorithms;
import java.util.*;


    public class GraphDiameter {
         int numV;
         List<List<Integer>> adj;

        public GraphDiameter(int V) {
            this.numV = V;
            adj = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }
        }

        public void addEdge(int u, int v) {
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] BFS(int start) {
            boolean[] visited = new boolean[numV];
            int[] distance = new int[numV];
            Queue<Integer> queue = new LinkedList<>();

            queue.offer(start);
            visited[start] = true;

            int farthestNode = start;
            int currentMax = 0;

            while (!queue.isEmpty()) {
                int node = queue.poll();
                for (int neighbor : adj.get(node)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        distance[neighbor] = distance[node] + 1;
                        queue.offer(neighbor);


                        if (distance[neighbor] > currentMax) {
                            currentMax = distance[neighbor];
                            farthestNode = neighbor;
                        }
                    }
                }
            }

            return new int[]{farthestNode, currentMax};
        }

        public int findDiameter() {

            int[] firstBFS = BFS(0);
            int[] secondBFS = BFS(firstBFS[0]);

            return secondBFS[1];
        }


        public static void main(String[] args) {
            GraphDiameter graph = new GraphDiameter(6);
            graph.addEdge(0, 1);
            graph.addEdge(1, 2);
            graph.addEdge(1, 3);
            graph.addEdge(3, 4);
            graph.addEdge(4, 5);

            int diameter = graph.findDiameter();
            System.out.println("The diameter of the graph is: " + diameter);
        }
    }

