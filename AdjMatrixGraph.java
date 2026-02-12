package Algorithms;

import java.util.Arrays;
import java.util.Scanner;

//class Graph{
//    int vertices;
//    int[][] AdjMatrix;
//
//    public Graph(int V){
//        vertices = V;
//    }
//}
public class AdjMatrixGraph {

    public static void main(String[] args) {
        System.out.print("Enter number of vertices: ");
        Scanner in = new Scanner(System.in);
        int numV = in.nextInt();
        int[][] matrix = new int[numV][numV];
        int count = 0;

        while(true){
            System.out.println("Enter end vertices to add an edge: ");
            int u = in.nextInt();
            int v = in.nextInt();
            if(u == -1 || v == -1){
                break;
            }
            addEdgeUndirected(matrix , u , v);
            //addEdgeDirected(matrix , u , v);
        }
        System.out.println("Adjacency Matrix");
        displayMatrix(matrix);
       // System.out.println(StronglyConntected(matrix));
    }
     static void addEdgeUndirected(int[][] mat , int  i , int j){
         mat[i][j] = 1;
         mat[j][i] = 1;
     }
    static void addEdgeDirected(int[][] mat , int  i , int j){
        mat[i][j] = 1;
    }
     static void displayMatrix(int[][] mat){
         for (int i = 0; i < mat.length; i++) {
             for (int j = 0; j < mat[i].length; j++) {
                 System.out.print(mat[i][j]);
             }
             System.out.println();
         }

     }

     static void DFS(int[][] mat , int V , boolean[] visited){
        visited[V] = true;

         for (int i = 0; i < mat.length; i++) {
             if(mat[V][i] == 1 && !visited[i] ){
                 DFS(mat , i  , visited);
             }
         }

     }
     static boolean CheckConnectivityUndirected(int [][] mat){

          boolean[] visited = new boolean[mat.length];
          DFS(mat , 0 , visited);

          for(boolean v : visited){
              if(!v){
                  return false;
              }

          }
          return true;
     }

     static int[][] reverseGraph(int[][] mat){

        int[][] reverse = new int[mat.length][mat.length];

         for (int i = 0; i < mat.length; i++) {
             for (int j = 0; j < mat[i].length; j++) {
                 reverse[i][j] = mat[j][i];
             }
         }

         return reverse;
     }

     static boolean StronglyConntected(int[][] mat){
        boolean[] visited = new boolean[mat.length];

        DFS(mat,0 , visited);

         for(boolean v : visited){
             if(!v){
                 return false;
             }
         }

        int[][] reverse = reverseGraph(mat);
         //displayMatrix(reverse);
         Arrays.fill(visited , false);
         DFS(reverse,0 , visited);

         for(boolean v : visited){
             if(!v){
                 return false;
             }

         }
         return true;
     }


}
