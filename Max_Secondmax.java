package Algorithms;

import java.util.Arrays;

public class Max_Secondmax {
    public static void main(String[] args) {
        int[] arr = {1,5,6,4,2,7,6};
        int[] ans = MaxSecondMax(arr , 0 , arr.length - 1);
        System.out.println(Arrays.toString(ans));

    }
    static int[] MaxSecondMax(int[] arr , int start , int end){
        int[] result = new int[2];

        if(start == end){
            result[0] = arr[start];
            result[1] = Integer.MIN_VALUE;
            return result;
        }

        if(end ==  start + 1){
            if(arr[start] > arr[end]){
                result[0] = arr[start];
                result[1] = arr[end];
            }
            else {
                result[0] = arr[end];
                result[1] = arr[start];
            }
            return result;
        }

        int mid = (start+ end)/2;
        int[] left = MaxSecondMax(arr , start , mid);
        int[] right = MaxSecondMax(arr , mid + 1 , end);

         if(left[0] > right[0]) {
             result[0] = left[0];
             result[1] = Math.max(left[1], right[0]);
         }
         else {
             result[0] = right[0];
             result[1] = Math.max(left[0], right[1]);
         }
        return result;
    }
}
