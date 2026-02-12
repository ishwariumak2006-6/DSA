package Algorithms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class DetectCyclebyDFS {
    static boolean checkCycle(int src ,int parent ,  ArrayList<ArrayList<Integer>> adj , boolean[] vis) {

        vis[src] = true;
        for (int i : adj.get(src)) {
            if (!vis[i]) {
                if (checkCycle(i, src, adj, vis))
                    return true;
            } else if (i != parent) return true;
        }

        return false;
    }

    static boolean isCycle(int numV , ArrayList<ArrayList<Integer>> adj){
        boolean[] vis = new boolean[numV];
        Arrays.fill(vis , false);
        for (int i = 0; i < numV; i++) {
            if(!vis[i]){
                if(checkCycle(i , -1, adj , vis)) return true;
            }
        }
        return false;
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

        System.out.println(isCycle(numV , adj));
    }


}
