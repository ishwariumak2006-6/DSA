package Algorithms;

import java.util.Arrays;
import java.util.Scanner;



public class BellmanFord {

    static class Edge {
        int src, dest, weight;

        public Edge(int src, int dest, int weight) {
            this.src = src;
            this.dest = dest;
            this.weight = weight;
        }
    }
    static void bellmanFord(int vertices, Edge[] edges, int source) {
        int[] distance = new int[vertices];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[source] = 0;


        for (int i = 1; i < vertices; i++) {
            for (Edge edge : edges) {
                int u = edge.src;
                int v = edge.dest;
                int weight = edge.weight;

                if (distance[u] != Integer.MAX_VALUE && distance[u] + weight < distance[v]) {
                    distance[v] = distance[u] + weight;
                }
            }
        }

        for (Edge edge : edges) {
            int u = edge.src;
            int v = edge.dest;
            int weight = edge.weight;

            if (distance[u] != Integer.MAX_VALUE && distance[u] + weight < distance[v]) {
                System.out.println("Graph contains a negative-weight cycle");
                return;
            }
        }

        printSolution(distance, source);
    }

    static void printSolution(int[] distance, int source) {
        System.out.println("Vertex distances from source (" + source + "):");
        for (int i = 0; i < distance.length; i++) {
            System.out.println("Vertex " + i + " : " + (distance[i] == Integer.MAX_VALUE ? "∞" : distance[i]));
        }
    }

    public static void main(String[] args) {
        System.out.println("enter no. of vertices");
        Scanner in = new Scanner(System.in);
        int numV = in.nextInt();

        System.out.println("Enter the number of edges:");
        int edg = in.nextInt();
        Edge[] edges = new Edge[3];

        for (int i = 0; i < edg; i++) {
            System.out.println("Enter end vertices and weight to add an edge: ");
            int u = in.nextInt();
            int v = in.nextInt();
            int wt = in.nextInt();
//            if (u == -1 || v == -1 || wt == -1) {
//                break;
//            }
            edges[i] = new Edge(u , v , wt);
        }

        int source = 0;
        bellmanFord(numV, edges , source);
    }
}


