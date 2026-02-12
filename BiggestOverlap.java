package Algorithms;

import java.util.Arrays;

class intervals {
    int a , b;
    public intervals(int a , int b){
        this.a = a;
        this.b = b;
    }
}
public class BiggestOverlap {
    public static void main(String[] args) {
        intervals[] I = {
                new intervals(1, 7),
                new intervals(3, 9),
                new intervals(5, 8),
                new intervals(10, 12),
                new intervals(13, 17),
                new intervals(15, 19)
        };

        System.out.println("Maximum Overlap: " + Overlap(I));
    }

    static int Overlap(intervals[] I){
        Arrays.sort(I, (i1, i2) -> Integer.compare(i1.a, i2.a));
        return Overlaphelper(I, 0, I.length - 1);
    }

    static int Overlaphelper(intervals[] I , int left , int right){

        if(left >= right) return 0;

       int mid = (left + right)/2;
       int LeftMax = Overlaphelper(I , left , mid);
       int RightMax = Overlaphelper(I , mid + 1 , right);
       int CrossMax = CrossOverlap(I , left , mid , right);

       return (Math.max(LeftMax ,Math.max(RightMax , CrossMax)));
    }

    static int CrossOverlap(intervals[] I, int left, int mid, int right) {
       int LeftEnd = Integer.MIN_VALUE;
        for (int i = left; i <=  mid; i++) {
            LeftEnd = Math.max(LeftEnd, I[i].b);
        }

        int RightStart = Integer.MAX_VALUE;
        for (int i = mid + 1; i <=  right; i++) {
            RightStart = Math.min(RightStart, I[i].b);
        }

        if (RightStart > LeftEnd) {
            return 0;
        }

        return LeftEnd - RightStart + 1;
    }
}
