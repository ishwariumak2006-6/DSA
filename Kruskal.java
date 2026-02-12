//package Algorithms;
//
//import java.util.*;
//
//public class Kruskal {
//    static class Edge {
//        int src, dest, weight;
//
//        public Edge(int src, int dest, int weight) {
//            this.src = src;
//            this.dest = dest;
//            this.weight = weight;
//        }
//    static int spanningTree(int V , ArrayList<ArrayList<Pair1>> adj){
//
//        List<Edge> edges = new ArrayList<>();
//        for (int i = 0; i < V; i++) {
//            for (int j = 0; j < adj.get(i).size(); j++) {
//                int adjnode = adj.get(i).get(j).src;
//                int wt = adj.get(i).get(j).wt;
//                Edge temp = new Edge(i, adjnode , wt);
//                edges.add(temp);
//            }
//        }
//
//        DisjointSet ds = new DisjointSet(V);
//
//      //  edges.sort((e1 , e2)-> Integer.compare(e1.weight , e2.weight));
//        //OR
//        edges.sort(Comparator.comparing(e->e.weight));
//        int mst_wt = 0;
//        for (int i = 0; i < edges.size(); i++) {
//            int wt = edges.get(i).weight;
//            int u = edges.get(i).src;
//            int v = edges.get(i).dest;
//
//            if(ds.findParent(u) != ds.findParent(v)){
//                mst_wt += wt;
//                ds.unionbySize(u , v);
//            }
//        }
//        return mst_wt;
//    }
//    static void addEdge(ArrayList<ArrayList<Pair1>> list , int u , int v , int wt){
//        list.get(u).add(new Pair1(v , wt));
//        list.get(v).add(new Pair1(u , wt));
//    }
//
//    public static void main(String[] args) {
//        System.out.println("enter no. of vertices");
//        Scanner in = new Scanner(System.in);
//        int numV = in.nextInt();
//
//        ArrayList<ArrayList<Pair1>> adj = new ArrayList<>(numV);
//        for (int i = 0; i < numV; i++) {
//            adj.add(new ArrayList<>());
//        }
//
//        while(true) {
//            System.out.println("Enter end vertices and weight to add an edge: ");
//            int u = in.nextInt();
//            int v = in.nextInt();
//            int wt = in.nextInt();
//            if (u == -1 || v == -1 || wt == -1) {
//                break;
//            }
//            addEdge(adj, u, v , wt);
//        }
//
//        System.out.println("MST of length:");
//        int ans = spanningTree(numV , adj);
//        System.out.println(ans);
//    }
//}