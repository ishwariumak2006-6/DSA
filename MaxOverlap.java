package Algorithms;

import java.util.Arrays;
import java.lang.Math;

class Intervals {
    int a ,b;

    public Intervals(int a, int b) {
        this.a = a;
        this.b = b;
    }
}
public class MaxOverlap {
    public static void main(String[] args) {
        intervals[] I = new intervals[]{
                new intervals(5, 8),
                new intervals(2, 3),
                new intervals(3, 9),
                new intervals(4, 6),
                new intervals(2, 5),
                new intervals(1, 2),
        };

        System.out.println(maxOverlap(I));
    }

    static int maxOverlap(intervals[] intervals) {
        int n = intervals.length;
        int[] startTimes = new int[n];
        int[] endTimes = new int[n];

        // Extract start and end times
        for (int i = 0; i < n; i++) {
            startTimes[i] = intervals[i].a;
            endTimes[i] = intervals[i].b;
        }

        // Sort the start and end times
        Arrays.sort(startTimes);
        Arrays.sort(endTimes);

        int i = 0, j = 0;
        int current = 0;
        int maxOverlap = 0;


        while (i < n && j < n) {
            if (startTimes[i] < endTimes[j]) {
                current++;
                maxOverlap = Math.max(maxOverlap, current);
                i++;
            } else {
                current--;
                j++;
            }
        }

        return maxOverlap;
    }
}

