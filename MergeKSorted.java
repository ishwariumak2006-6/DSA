package Algorithms;

import java.util.Arrays;

class array{
    int[] arr;
    public array(int[] array){
        this.arr = array;
    }
    public int[] getArray(){
        return arr;
    }
}
public class MergeKSorted {
    public static void main(String[] args) {
        array[] arrays = {
                new array(new int[]{1, 4, 5}),
                new array(new int[]{1, 3, 4}),
                new array(new int[]{2, 6})
        };
        int[] ans = MergeK(arrays);
        System.out.println(Arrays.toString(ans));
    }

    static int[] MergeK(array[] arr){
          if(arr == null || arr.length == 0){
              return new int[0];
          }

          return mergeHelper(arr , 0 , arr.length-1);
    }

     static int[] mergeHelper(array[] arr, int start, int end) {
        if(start == end){
            return  arr[start].getArray();
        }

        int mid = (start + end)/2;
        int[] left = mergeHelper(arr , start , mid );
        int[] right = mergeHelper(arr , mid + 1 , end);

        return mergeTwoSorted(left , right);
    }

     static int[] mergeTwoSorted(int[] left, int[] right) {
        int n1 = left.length ;
        int n2 = right.length;

        int[] merged = new int[n1 + n2];

        int i = 0 , j = 0 ,k =0;

        while(i < n1 && j < n2){
            if(left[i] < right[j]){
                merged[k++] = left[i++];
            }else{
                merged[k++] = right[j++];
            }
        }

        while(i < n1){
            merged[k++] = left[i++];
        }
         while(j < n2){
             merged[k++] = right[j++];
         }

         return merged;
    }
}
