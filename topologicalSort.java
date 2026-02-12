package Algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

//longest fibo seq
//min diff subset
public class topologicalSort {

    static void DFS(int src , Stack<Integer> S, ArrayList<ArrayList<Integer>> adj, boolean[] vis){
        vis[src] = true;

        for(int i : adj.get(src)){
            if(!vis[i]){
                DFS(i ,S, adj , vis);
            }
        }
        S.push(src);
    }

    static int[] topoSort(int V , ArrayList<ArrayList<Integer>> adj){
        boolean[] vis = new boolean[V];

        Stack<Integer> S = new Stack<>();
        for (int i = 0; i < V; i++) {
            if(!vis[i]){
                DFS(i , S , adj , vis);
            }
        }

        int[] ans = new int[V];
        int i = 0;
        while(!S.isEmpty()){
            ans[i++] = S.pop();
        }
        return ans;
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
            System.out.println("Enter end vertices to add an edge: ");
            int u = in.nextInt();
            int v = in.nextInt();
            if (u == -1 || v == -1) {
                break;
            }
            addEdge(adj, u, v);
        }

        System.out.println(Arrays.toString(topoSort(numV , adj)));
    }
}
