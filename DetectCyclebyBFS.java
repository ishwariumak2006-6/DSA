package Algorithms;

import java.util.*;

public class DetectCyclebyBFS {

    static boolean checkCycle(int src , ArrayList<ArrayList<Integer>> adj , boolean[] vis){
        vis[src] = true;

        Queue<Pair1> q = new LinkedList<>();
        q.add(new Pair1(src , -1));
        while(!q.isEmpty()){
            int node = q.peek().src;
            int parent = q.peek().wt;
            q.remove();

            for(int i : adj.get(node)){
                if(!vis[i]){
                    vis[i] = true;
                    q.add(new Pair1(i , node));
                }
                else if(parent != i){
                    return true;
                }
            }
        }
        return false;
    }

    static boolean isCycle(int numV , ArrayList<ArrayList<Integer>> adj){
        boolean[] vis = new boolean[numV];
        Arrays.fill(vis , false);
        for (int i = 0; i < numV; i++) {
            if(!vis[i]){
                if(checkCycle(i , adj , vis)) {
                    return true;
                }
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
