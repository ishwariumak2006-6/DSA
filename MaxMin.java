package Algorithms;

import java.util.Arrays;

public class MaxMin {
    public static void main(String[] args) {
        int[] arr = {4,8,3,6,4,5,2,7,9};
        int[] ans = Maxmin(arr , 0 , arr.length - 1);
        System.out.println(Arrays.toString(ans));
    }
   static int[] Maxmin(int[] arr , int start , int end){
        int[] result = new int[2];

        if(start == end){
            result[0] = arr[start];
            result[1] = arr[start];
            return result;
        }

        if(end ==  start + 1){
            if(arr[start] < arr[end]){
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
        int[] left = Maxmin(arr , start , mid);
        int[] right = Maxmin(arr , mid + 1 , end);

        result[0] = Math.min(left[0] , right[0]);
       result[1] = Math.max(left[1] , right[1]);
       return result;
   }
}
