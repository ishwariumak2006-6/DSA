package Algorithms;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class GraphRepUndir {
    public static void main(String[] args) {
        int n = 3;

        int[][] mat = {
                {0 , 1 , 1},
                {1 , 0 , 1},
                {1 , 1 , 0}
        };


        ArrayList<ArrayList<Integer>> adj = new ArrayList<ArrayList<Integer>>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<Integer>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if(mat[i][j] == 1){
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }

        System.out.println("Adjacency List :");
        for (int i = 0; i < n; i++) {
            System.out.print(i + "->");
            for (int j = 0; j < adj.get(i).size(); j++) {
                System.out.print(adj.get(i).get(j) + "->");
            }
            System.out.print("null\n");
            //System.out.println();
        }

        int ans[][] = new int[n][n];

        for (int i = 0; i < n; i++) {
            for(int neighbor : adj.get(i)) {
                ans[i][neighbor] = 1;
                ans[neighbor][i] = 1;
            }
        }

        System.out.println("Adjacency Matrix :");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(ans[i][j] + " ");
            }
            System.out.println();
        }
    }
}