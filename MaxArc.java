package Algorithms;

import java.util.Arrays;
import java.util.Comparator;

class Arc {
    int a1 , a2;

    public Arc(int angle1 , int angle2){
        a1 = angle1;
        a2 = angle2;
    }
}
public class MaxArc {
    public static void main(String[] args) {
        Arc[] arcs = {
                new Arc(0, 90),
                new Arc(30, 60),
                new Arc(45, 120),
                new Arc(60, 150),
                new Arc(120, 180),
                new Arc(180, 270)
        };

        System.out.println(maxNonOverlap(arcs));
    }

    static int maxNonOverlap(Arc[] arcs){
        Arrays.sort(arcs, Comparator.comparingInt(a -> a.a2));

        int count = 0;
        int finish = -1;

        for (Arc c : arcs) {
            if (c.a1 >= finish) {
                count++;
                finish = c.a2;
            }
        }
        return count;
    }

}
