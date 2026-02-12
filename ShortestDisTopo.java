package Practice_Algo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

class Pair{
    int node, weight;
    Pair(int n , int w){
        node = n;
        weight = w;
    }
}
public class ShortestDisTopo {
    private static void topoSort(int node, ArrayList<ArrayList<Pair>> adj, int[] vis, Stack<Integer> st){
        vis[node] = 1;
        for(int i = 0 ; i < adj.get(node).size(); i++){
            int v = adj.get(node).get(i).node;
            if(vis[v] == 0){
                topoSort(v, adj ,vis, st);
            }
        }

        st.push(node);
    }

    public static int[] shortestPath(int src,int V ,ArrayList<ArrayList<Pair>> adj ){
        int[] vis = new int[V];
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < V; i++) {
            if(vis[i] == 0){
                topoSort(i , adj, vis, st);
            }
        }

        int[] dis = new int[V];
        Arrays.fill(dis, Integer.MAX_VALUE);

        dis[src] = 0;
        while(!st.isEmpty()){
            int node = st.peek();
            st.pop();

            for(int i = 0; i  < adj.get(node).size(); i++){
                int v = adj.get(node).get(i).node;
                int w = adj.get(node).get(i).weight;

                if(dis[node] + w < dis[v]){
                    dis[v] = w + dis[node];
                }
            }
        }
        return dis;
    }
    static void addEdge(ArrayList<ArrayList<Pair>> list , int u , int v , int wt){
        list.get(u).add(new Pair(v , wt));
    }


    public static void main(String[] args) {
        System.out.println("enter no. of vertices");
        Scanner in = new Scanner(System.in);
        int numV = in.nextInt();

        ArrayList<ArrayList<Pair>> adj = new ArrayList<>(numV);
        for (int i = 0; i < numV; i++) {
            adj.add(new ArrayList<>());
        }

        while(true) {
            System.out.println("Enter end vertices and weight to add an edge: ");
            int u = in.nextInt();
            int v = in.nextInt();
            int wt = in.nextInt();
            if (u == -1 || v == -1 || wt == -1) {
                break;
            }
            addEdge(adj, u, v , wt);
        }
        System.out.println("Enter source");
        int src= in.nextInt();

        System.out.println(Arrays.toString(shortestPath(src, numV ,adj)));


    }
}
