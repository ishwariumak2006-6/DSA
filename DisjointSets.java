package Algorithms;

import java.util.ArrayList;
import java.util.List;

class DisjointSet{
    List<Integer> rank = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();
    List<Integer> size = new ArrayList<>();

    public DisjointSet(int n){
        for (int i = 0; i <= n ; i++) {
            rank.add(0);
            parent.add(i);
            size.add(1);
        }
    }

    public int findParent(int u){
        if(u == parent.get(u)){
            return u;
        }
        int Pu = findParent(parent.get(u));
        parent.set(u , Pu);
        return parent.get(u);
    }

    public void unionByRank(int u , int v){
        int UltPu = findParent(u);
        int UltPv = findParent(v);

        if(UltPu == UltPv) return;
        if(rank.get(UltPu) > rank.get(UltPv)){
            parent.set(UltPv, UltPu);
        }else if (rank.get(UltPu) < rank.get(UltPv)) {
            parent.set(UltPu, UltPv);
        }
        else {
            parent.set(UltPv, UltPu);
            int rankU = rank.get(UltPu);
            rank.set(UltPu, rankU++);
            }
        }

        public void unionbySize(int u , int v){
                int UltPu = findParent(u);
                int UltPv = findParent(v);

                if(UltPu == UltPv) return;
                if(size.get(u) > size.get(v)){
                    parent.set(UltPv , UltPu);
                    size.set(UltPv , size.get(UltPv) + size.get(UltPu));
                }
                else {
                    parent.set(UltPv , UltPu);
                    size.set(UltPu , size.get(UltPu) + size.get(UltPv));
                }
        }
    }
public class DisjointSets {
    public static void main(String[] args) {
       DisjointSet ds = new DisjointSet(7);
        ds.unionbySize(1 , 2);
        ds.unionbySize(2 , 3);
        ds.unionbySize(4 , 5);
        ds.unionbySize(6 ,7);
        ds.unionbySize(5, 6);
        // check if 3 and 7 are in same component.
        if(ds.findParent(3) == ds.findParent(7)) System.out.println("Same!");
        else System.out.println("not same");
        ds.unionbySize(3 , 7);
        if(ds.findParent(3) == ds.findParent(7)) System.out.println("Same!");
        else System.out.println("not same");


    }
}

