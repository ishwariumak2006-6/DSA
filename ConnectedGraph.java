package Algorithms;

import javax.swing.plaf.IconUIResource;
import java.util.ArrayList;

public class ConnectedGraph {
 static void DFS(int src, ArrayList<ArrayList<Integer>> adj , boolean[] vis){
     vis[src] = true;

     for(int node : adj.get(src)){
         if(!vis[node]){
             DFS(node , adj , vis);
         }
     }
 }
    public int findCircleNum(int[][] isConnected, int V) {
      ArrayList<ArrayList<Integer>> adj = new ArrayList<>(V);

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

     boolean[] vis = new boolean[V];

        for (int i = 0; i < isConnected.length; i++) {
            for (int j = 0; j < isConnected[i].length; j++) {
                if(isConnected[i][j] == 1 && i!= j){
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }
       int count = 0;
        for (int i = 0; i < V; i++) {
            if(!vis[i]){
                DFS(i , adj , vis);
                count++;
            }
        }
        return count;
    }



    }
