package Algorithms;

import java.util.Arrays;
import java.util.Comparator;

class Points {
    int x, y;

    Points(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

public class ClosestPair {

    public static void main(String[] args) {
        Points[] points = {
                new Points(2, 3),
                new Points(12, 30),
                new Points(40, 50),
                new Points(5, 1),
                new Points(12, 10),
                new Points(3, 4)
        };

        double result = ClosestPair(points);
        System.out.println("The smallest distance is " + result);

    }


    // Main function to find the smallest distance
    static double ClosestPair(Points[] points) {
        Points[] SortX = points.clone();
        Points[] SortY = points.clone();

        Arrays.sort(SortX, Comparator.comparingInt(point -> point.x));
        Arrays.sort(SortY, Comparator.comparingInt(point -> point.y));

        return ClosestPairRecursive(SortX, SortY, points.length);
    }

    static double Distance(Points p1, Points p2) {
        return Math.sqrt((p1.x - p2.x) * (p1.x - p2.x) + (p1.y - p2.y) * (p1.y - p2.y));
    }

    static double ClosestPairRecursive(Points[] sortX, Points[] sortY, int n) {
        if (n <= 3) {
            return Brute(sortX, n);
        }

        int mid = n / 2;
        Points MP = sortX[mid];

        Points[] leftSubArrayY = new Points[mid];
        Points[] rightSubArrayY = new Points[n - mid];

        int Lindex = 0, Rindex = 0;
        for (int i = 0; i < n; i++) {
            if (sortY[i].x <= MP.x && Lindex < mid) {
                leftSubArrayY[Lindex++] = sortY[i];
            } else {
                rightSubArrayY[Rindex++] = sortY[i];
            }
        }

        double leftMinDist = ClosestPairRecursive(Arrays.copyOfRange(sortX, 0, mid), leftSubArrayY, mid);
        double rightMinDist = ClosestPairRecursive(Arrays.copyOfRange(sortX, mid, n), rightSubArrayY, n - mid);

        double minDist = Math.min(leftMinDist, rightMinDist);

        Points[] strip = new Points[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (Math.abs(sortY[i].x - MP.x) < minDist) {
                strip[j++] = sortY[i];
            }
        }

        return Math.min(minDist, ClosestStrip(strip, j, minDist));
    }

    static double Brute(Points[] points, int n) {
        double minDist = Double.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double dist = Distance(points[i], points[j]);
                if (dist < minDist) {
                    minDist = dist;
                }
            }
        }
        return minDist;
    }

    static double ClosestStrip(Points[] strip, int size, double d) {
        double min = d;

        for (int i = 0; i < size; ++i) {
            for (int j = i + 1; j < size && (strip[j].y - strip[i].y) < min; ++j) {
                double dist = Distance(strip[i], strip[j]);
                if (dist < min) {
                    min = dist;
                }
            }
        }
        return min;
    }


}