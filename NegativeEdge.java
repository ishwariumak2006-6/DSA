package Algorithms;

import java.util.ArrayList;
import java.util.Scanner;

public class NegativeEdge {

    static boolean CheckNegativeEdge(ArrayList<ArrayList<Pair1>> adj , int numV){

        boolean[] vis = new boolean[numV];
        return true;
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
    }
}
