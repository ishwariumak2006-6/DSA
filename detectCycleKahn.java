package Practice_Algo;

import java.util.*;
import java.util.LinkedList;

public class detectCycleKahn {
    static boolean isCyclic(int V, ArrayList<ArrayList<Integer>> adj){

        int[] indeg = new int[V];
        for(int i = 0 ; i < V ; i++){
            for(int it : adj.get(i)){
                indeg[it]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < V; i++) {
            if (indeg[i] == 0) {
                q.add(i);
            }
        }

        int count = 0;

//        int topo[] = new int[V];
//        int i = 0;

        while(!q.isEmpty()){
            int node = q.peek();
            q.remove();
            count++;

            for(int it : adj.get(node)){
                indeg[it]--;
                if(indeg[it] == 0){
                    q.add(it);
                }
            }
        }

        if(count == V) return false;
        return true;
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

        System.out.println(isCyclic(numV , adj));
    }

}
