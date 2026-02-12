package Practice_Algo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Eval1Q11 {
    static class Interval {
        int start;
        int end;

        Interval(int a, int b) {
            start = a;
            end = b;
        }

        public String toString() {
            return "[" + start + ", " + end + "]";
        }
    }

    static Interval[] nonOverlap(Interval[] in) {
        Arrays.sort(in, Comparator.comparing(i -> i.start));
        return Merge(in, 0, in.length - 1);
    }

    static Interval[] Merge(Interval[] arr, int low, int high) {

        if (low == high) {
            return new Interval[]{arr[low]};
        }

        int mid = (low + high) / 2;
        Interval[] left = Merge(arr, low, mid);
        Interval[] right = Merge(arr, mid + 1, high);

        return mergeIntervals(left, right);
    }

    static Interval[] mergeIntervals(Interval[] a, Interval[] b) {

        List<Interval> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < a.length) {
            result.add(a[i]);
            i++;
        }



        while (j < b.length) {
            result.add(b[j]);
            j++;
        }

        result.sort(Comparator.comparing(i1 -> i1.start));

        List<Interval> merged = new ArrayList<>();
        Interval prev = result.get(0);

        for (int k = 1; k < result.size(); k++) {
            Interval curr = result.get(k);
            if (prev.end >= curr.start) {
                prev.end = Math.max(prev.end, curr.end);
            } else {
                merged.add(prev);
                prev = curr;
            }
        }
        merged.add(prev);

        return merged.toArray(new Interval[0]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Intervals:");
        int n = sc.nextInt();

        Interval[] in = new Interval[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Interval " + (i + 1) + ":");
            System.out.print("Start = ");
            int start = sc.nextInt();
            System.out.print("End = ");
            int end = sc.nextInt();
            in[i] = new Interval(start, end);
        }

        Interval[] merged = nonOverlap(in);

        System.out.println("Merged Intervals:");
        for (Interval interval : merged) {
            System.out.println(interval);
        }
    }
}
