package Algorithms;

import java.util.*;

public class BFS {
     public static void Bfs(int src, ArrayList<ArrayList<Integer>> adj){

        boolean[] visited = new boolean[adj.size()];

        Queue<Integer> Q = new LinkedList<>();

        Q.add(src);
        visited[src] = true;

        while(!Q.isEmpty()){
            Integer node = Q.poll();
            System.out.print(node +"-> ");

            for (Integer i : adj.get(node)) {
                if(!visited[i]){
                    visited[i] = true;
                    Q.add(i);
                }
            }
        }
         System.out.print("null");

    }

    static void addEdge(ArrayList<ArrayList<Integer>> list , int u , int v){
        list.get(u).add(v);
        list.get(v).add(u);
    }

    public static void main(String[] args) {
        System.out.println("enter no. of vertices");
        Scanner in = new Scanner(System.in);
        int numV = in.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>(numV);
        for (int i = 0; i < numV; i++) {
            adj.add(new ArrayList<>());
        }

        while(true) {
            System.out.println("Enter end vertices to add an edge: ");
            int u = in.nextInt();
            int v = in.nextInt();
            if (u == -1 || v == -1) {
                break;
            }
            addEdge(adj, u, v);
        }

        System.out.println("Enter start vertex: ");
        int src = in.nextInt();

       // ArrayList<Integer> traversal = new ArrayList<>();
        Bfs(src , adj);

    }
}
