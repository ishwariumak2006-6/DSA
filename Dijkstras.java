package Algorithms;

import java.util.*;

public class Dijkstras {

    static void dijkstras(int src , ArrayList<ArrayList<Pair1>> adj, int numV) {

       PriorityQueue<Pair1> p = new PriorityQueue<>(Comparator.comparingInt(weight->weight.wt) );

        int[] dis = new int[numV];
        Arrays.fill(dis, Integer.MAX_VALUE);

        dis[src] = 0;
        p.add(new Pair1(src, 0));

        while(!p.isEmpty()){
            int disU = p.peek().wt;
            int node = p.peek().src;
            p.remove();

            for (int i = 0; i < adj.get(node).size(); i++) {
                int wt = adj.get(node).get(i).wt;
                int node1 = adj.get(node).get(i).src;

                if(disU + wt < dis[node1]){
                    dis[node1] = disU + wt;
                    p.add(new Pair1(node1 , dis[node1]));

                }
            }
        }
        

        System.out.println("Shortest dist. from "+src+" : ");
        for(int i=0;i<numV;i++){
            System.out.println("To "+i+" ="+dis[i]);
        }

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
        System.out.println("Enter source");
        int src= in.nextInt();
        dijkstras(src , adj , numV);
    }
}
