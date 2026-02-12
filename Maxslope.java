package Algorithms;

import java.util.Arrays;
import java.util.Comparator;

class interval {
    int x;
    int y;

    public interval(int x , int y){
        this.x =x;
        this.y = y;

    }
}
 class slope implements Comparable<slope> {
    double value;

    // Constructor to initialize the slope value
    slope(double value) {
        this.value = value;
    }

    @Override
    public int compareTo(slope other) {
        return Double.compare(this.value, other.value);
    }
     @Override
     public String toString() {
         return String.valueOf(this.value);  // Ensure that slope is printed correctly
     }
}


public class Maxslope {
    public static void main(String[] args) {
        interval[] points = new interval[]{
                new interval(5, 8),
                new interval(2, 3),
                new interval(6, 9),
                new interval(4, 6),
                new interval(3, 5),
                new interval(1, 2),
        };

            maxslop(points);

    }

    static void maxslop(interval[] point){

        Arrays.sort(point, Comparator.comparingInt(a -> a.x));

        slope[] slopes = new slope[point.length - 1];

        for (int i = 0; i < point.length - 1; i++) {
            double   s = (double)((point[i + 1].y - point[i].y) / (point[i + 1].x - point[i].x));
            slopes[i] = new slope(s);
        }

        slope maxslope = Mergesort(slopes , 0 , slopes.length - 1 );
        System.out.println(maxslope);

    }
    static void Merge(slope[] a, int l , int m, int r) {
        int i,j,k;
        int n1 = m-l+1;
        int n2 = r-m;

        slope[] Left = new slope[n1];
        slope[] Right = new slope[n2];

        for(i=0; i<n1 ; i++){
            Left[i] =  a[i+l];
        }
        for(j=0; j<n2 ; j++){
            Right[j] = a[m+1+j];
        }

        i=0;
        j=0;
        k=l;

        while(i<n1 && j<n2){
            if(Left[i].compareTo(Right[j]) <= 0){
                a[k] = Left[i];
                i++;
            }
            else{
                a[k] = Right[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            a[k++] = Left[i++];

        }
        while(j<n2){
            a[k++] = Right[j++];

        }

    }
    static slope Mergesort(slope[] a, int l, int r){
        if(l<r){
            int  m = l+(r-l)/2;
            Mergesort(a , l , m);
            Mergesort(a , m+1 , r);
            Merge(a , l, m , r);
        }
        return a[r];
    }
}
