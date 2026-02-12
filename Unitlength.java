package Algorithms;

import java.util.Arrays;
import java.util.Comparator;

public class Unitlength {
    public static void main(String[] args) {
        float[] arr = {1.2f , 3.2f , 4 , 2.3f , 6};
        int ans = minInterval(arr);
        System.out.println(ans);
    }

    static int minInterval(float[] points){

        Arrays.sort(points);

        int  i = 0 , count = 1;
        for (int j = 0; j < points.length ; j++) {
            if((points[j] - points[i]) < 1){
                continue;
            }else{
                i = j;
                count++;
            }
        }
        return count;
    }
}
