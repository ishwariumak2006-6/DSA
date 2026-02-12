package Algorithms;
import java_lab.Array;

import java.util.*;

public class Kosaraju{

    static void dfs1(int src ,ArrayList<ArrayList<Integer>> adj, boolean[] vis, Stack<Integer> S){

        vis[src] = true;

        for(Integer i : adj.get(src)){
            if(!vis[i]){
                dfs1(i , adj ,vis, S );
            }
        }
        S.push(src);
    }

    static void dfs2(int src ,ArrayList<ArrayList<Integer>> adj, boolean[] vis){
        vis[src] = true;
        for(Integer i : adj.get(src)){
            if(!vis[i]){
                dfs2(i , adj , vis);
            }
        }
    }

    static ArrayList<ArrayList<Integer>> revGraph(ArrayList<ArrayList<Integer>> adj){
        ArrayList<ArrayList<Integer>> adjT = new ArrayList<>();
        for (int i = 0; i < adj.size(); i++) {
            adjT.add(new ArrayList<>());
        }

        for (int i = 0; i < adj.size(); i++) {
            for(Integer node : adj.get(i)){
                adjT.get(node).add(i);
            }
        }

        return adjT;
    }

    static int kosaraju(int V , ArrayList<ArrayList<Integer>> adj){
        boolean[] vis = new boolean[V];
        Stack<Integer> S = new Stack<>();

        for (int i = 0; i < V; i++) {
            dfs1(i , adj , vis , S);
        }

        int scc = 0;
        Arrays.fill(vis , false);
       while(!S.empty()){
           int node = S.pop();
           if(!vis[node]){
               scc++;
               dfs2(node , adj , vis);
           }
        }

       return scc;
    }
    static void addEdge(ArrayList<ArrayList<Integer>> list , int u , int v){
        list.get(u).add(v);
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
            System.out.println("Enter end vertices and weight to add an edge: ");
            int u = in.nextInt();
            int v = in.nextInt();
            if (u == -1 || v == -1) {
                break;
            }
            addEdge(adj, u, v );
        }

        System.out.print("SCC = ");
        System.out.println(kosaraju(numV, adj));
    }
}


