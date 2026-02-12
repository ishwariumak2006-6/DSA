package Algorithms;

import java.util.ArrayList;
import java.util.Scanner;

public class FloydWarshall {
    // For directed graph
    static void shortestDistance(int[][] mat){

        int n = mat.length;

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat.length; j++) {
                if(mat[i][j] == -1) {
                    mat[i][j] = Integer.MAX_VALUE;
                }
                if(i == j) mat[i][j] = 0;
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (mat[i][k] != Integer.MAX_VALUE && mat[k][j] != Integer.MAX_VALUE) {
                        mat[i][j] = Math.min(mat[i][j], mat[i][k] + mat[k][j]);
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if(mat[i][i] < 0){
                System.out.println("Negative cycle");
            }
        }
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(mat[i][j] == Integer.MAX_VALUE){
                    mat[i][j] = -1;
                }
                System.out.print(mat[i][j]+"  ");
            }
            System.out.println();
        }
    }

    static void addEdge(int[][] mat , int u , int v , int wt){
//        list.get(u).add(new Pair1(v , wt));
//        list.get(v).add(new Pair1(u , wt));
           mat[u][v] = wt;
    }

    public static void main(String[] args) {
        System.out.println("enter no. of vertices");
        Scanner in = new Scanner(System.in);
        int numV = in.nextInt();

        int[][] mat = new int[numV][numV];

        for (int i = 0; i < numV; i++) {
            for (int j = 0; j < numV; j++) {
                mat[i][j] = -1;
                System.out.println("Enter element at ("+i+ ","+ j+"): ");
                int dist = in.nextInt();
                mat[i][j] = dist;
            }
        }
        for (int i = 0; i < numV; i++) {
            for (int j = 0; j < numV; j++) {
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
//       while(true) {
//            System.out.println("Enter end vertices and weight to add an edge: ");
//            int u = in.nextInt();
//            int v = in.nextInt();
//            int wt = in.nextInt();
//            if (u == -1 || v == -1 || wt == -1) {
//                break;
//            }
//          addEdge(mat ,u ,v , wt);
//        }

       shortestDistance(mat);
    }
}
