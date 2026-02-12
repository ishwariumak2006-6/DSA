package Algorithms;

import java.util.*;
class Pair1 {
    int src , wt;
    public Pair1(int src , int wt){
        this.src = src;
        this.wt = wt;
    }
}

public class labexamGraph {
    static int[] dijkstras(int src , ArrayList<ArrayList<Pair1>> adj) {

        PriorityQueue<Pair1> p = new PriorityQueue<>(Comparator.comparingInt(wt-> wt.wt));

        int[] dis = new int[adj.size()];
        Arrays.fill(dis, Integer.MAX_VALUE);

        dis[src] = 0;
        p.add(new Pair1(src,0));

        while (!p.isEmpty()) {
            int disU = p.peek().wt;
            int node = p.peek().src;
            p.remove();

            for (int i = 0; i < adj.get(node).size(); i++) {
                int wt = 1;
                int node1 = adj.get(node).get(i).src;

                if (disU + wt < dis[node1]) {
                    dis[node1] = disU + wt;
                    p.add(new Pair1(node1, dis[node1]));
                }
            }
        }

        return dis;
    }


        static int MinDistance(int[] v1 , int[] v2 , ArrayList<ArrayList<Pair1>> adj , int V){
         int dis = Integer.MAX_VALUE;
         int[] ans = new int[V];

         int min = 0;
        for (int i = 0; i < v1.length; i++) {
            ans = dijkstras(v1[i], adj);
//            for (int j = 0; j < ans.length; j++) {
//                min = Math.min(Integer.MAX_VALUE , ans[i]);
//            }
        }

            for (int i = 0; i < v2.length; i++) {
               // System.out.println(ans[v2[i]]);
                dis = Math.min(Integer.MAX_VALUE , ans[v2[i]]);
            }
        return dis;
    }



   static void PrintList(ArrayList<ArrayList<Pair1>> adj){

       for (int i = 0; i < adj.size(); i++) {
           System.out.print(i+"->");
           for(Pair1 node : adj.get(i)){
               System.out.print("("+node.src+"," + node.wt+")" +"->");
           }
           System.out.print("null\n");
           }
       }

    static void addEdge(ArrayList<ArrayList<Pair1>> adj , int u , int v){
        adj.get(u).add(new Pair1(v , 1));
        adj.get(v).add(new Pair1(v , 1));
    }

    public static void main(String[] args) {

        System.out.println("Enter no. of vertices: ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println("Enter no. of edges: ");
        int m = in.nextInt();

        ArrayList<ArrayList<Pair1>> adj  = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            System.out.println("Enter end vertices to add an edge: ");

            int u = in.nextInt();
            int v = in.nextInt();

            if(u == -1 || v == -1){
                break;
            }

            addEdge(adj , u , v );
        }
        PrintList(adj);

        System.out.println("Enter size of V1: ");
        int n1 = in.nextInt();
        System.out.println("Enter size of V2: ");
        int n2 = in.nextInt();
        int[] v1 = new int[n1];
        int[] v2 = new int[n2];

        System.out.println("Enter Set V1: ");
        for (int i = 0; i < n1; i++) {
            v1[i] = in.nextInt();
        }

        System.out.println("Enter Set V2: ");
        for (int i = 0; i < n2; i++) {
            v2[i] = in.nextInt();
        }

//        int[] arr = dijkstras(0 , adj);
//        System.out.println(Arrays.toString(arr));
        int ans = MinDistance(v1 , v2 , adj , n);
        System.out.println("Minimum Distance= "+ ans );

    }
}
