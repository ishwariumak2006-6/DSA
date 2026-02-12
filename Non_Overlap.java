package Algorithms;


import java.util.Arrays;
import java.util.Comparator;

class Class {
    int starttime;
    int finishtime;

    public Class(int S, int F) {
        starttime = S;
        finishtime = F;
    }
}
public class Non_Overlap {

    public static void main(String[] args) {

        Class[] classes = {
                 new Class(9, 10),
                 new Class(9, 12),
                 new Class(10, 11),
                 new Class(11, 13),
                 new Class(12, 13)
        };
        int maxClasses = overlap(classes);
        System.out.println("Maximum number of non-overlapping classes: " + maxClasses);
    }

        public static int overlap(Class[] classes) {

            Arrays.sort(classes, Comparator.comparingInt(a -> a.finishtime));

            int count = 0;
            int lastFinishTime = Integer.MIN_VALUE;

            // Step 3: Iterate through the sorted list and select classes
            for (int i = 0; i < classes.length; i++) {
                Class c = classes[i];
                if (c.starttime >= lastFinishTime) {
                    count++;
                    lastFinishTime = c.finishtime;
                }
            }



            return count;
        }
}

