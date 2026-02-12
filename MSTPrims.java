package Algorithms;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;


public class MSTPrims {

    static int prims(int src, ArrayList<ArrayList<Pair1>> adj , int numV){
        boolean[] vis = new boolean[numV];

        PriorityQueue<Pair1> q = new PriorityQueue<>(Comparator.comparingInt(a->a.wt));
        q.add(new Pair1(src , 0));
        int mstlength = 0;

        while(!q.isEmpty()){
            Pair1 p = q.poll();
            int dest = p.src;
            int wei = p.wt;

            if(!vis[dest]){
                vis[dest] = true;
                mstlength += wei;
            //    System.out.println(p.dest);

                for(Pair1 pair : adj.get(dest)){
                    if(!vis[pair.src]){
                        q.add(new Pair1(pair.src , pair.wt));
                    }
                }
            }
        }
               return mstlength;
    }

    static void addEdge(ArrayList<ArrayList<Pair1>> list , int u , int v , int wt){
        list.get(u).add(new Pair1(v , wt));
        list.get(v).add(new Pair1(u , wt));
    }

    public static void main(String[] args) {
        System.out.println("enter no. of vertices");
        Scanner in = new Scanner(System.in);
        int numV = in.nextInt();

        ArrayList<ArrayList<Pair1>> adj = new ArrayList<>(numV);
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

        System.out.println("Enter source: ");
        int src = in.nextInt();
        System.out.println(prims(src , adj , numV));
    }
}
