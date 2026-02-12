package Algorithms;

import java.util.Arrays;
import java.util.Comparator;

import static javax.print.attribute.standard.MediaSizeName.A;

public class Cover {
    public static void main(String[] args) {
       interval1[] I = {
               new interval1(1 , 3),
               new interval1(2 , 5),
               new interval1(3 , 6),
               new interval1(5 , 7),
               new interval1(6 , 8)
       };

       int ans = minCover(I);
        System.out.println(ans);
    }

    static int minCover(interval1[] I){
        int n = I.length;
        int count = 0;

        Arrays.sort(I, Comparator.comparingInt((interval1 i) -> i.a)
                .thenComparingInt(i -> -i.b));

        int current = Integer.MIN_VALUE;
        int end = Integer.MIN_VALUE;
        int i = 0;

        while (i < n){
            if (I[i].a > current) {
               current = end;
               count++;
            }if(I[i].a > current) {
                current = I[i].b;
                count++;
            }
            end = Math.max(end , I[i].b);
            i++;
        }


        return count;
    }
}
