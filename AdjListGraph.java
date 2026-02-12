package Algorithms;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

class Node{
    int data;
    Node(int d){
        data = d;
    }
}
public class AdjListGraph {

    ArrayList<LinkedList<Node>> list;

    AdjListGraph(int numV) {
        list = new ArrayList<>(numV);
        for (int i = 0; i < numV; i++) {
            list.add(new LinkedList<>());
        }
    }

    void addNode(Node node) {
    int index = node.data;
    list.get(index).add(node);
    }

    void addEdgeUndirected(int u, int v) {
        Node v_index = list.get(v).get(0);
        Node u_index = list.get(u).get(0);
        list.get(u).add(v_index);
        list.get(v).add(u_index);
    }
    void addEdgeDirected(int u, int v) {
        Node v_index = list.get(v).get(0);
        list.get(u).add(v_index);
    }

    void displayList() {

       for(LinkedList<Node> current : list){
           for (Node node : current){
               System.out.print(node.data + "->");
           }
           System.out.println("null");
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

    public static void main(String[] args) {


        System.out.println("Enter number of nodes: ");
        Scanner in = new Scanner(System.in);
        int numV = in.nextInt();
        AdjListGraph graph = new AdjListGraph(numV);

        int count = 0;
        while (count != numV) {
            System.out.println("Add node: ");
            int u = in.nextInt();
            graph.addNode(new Node(u));
            count++;
        }
        while(true){
            System.out.println("Enter end vertices to add an edge: ");
            int u = in.nextInt();
            int v = in.nextInt();
            if(u == -1 || v == -1){
                break;
            }
            graph.addEdgeDirected(u ,v);
            //graph.addEdgeDirected(u , v);
        }

        graph.displayList();
    }
}
