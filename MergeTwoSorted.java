package Algorithms;

import java.util.Arrays;
// this program also gives the no. of pairs of (i , j) s.t arr1[i] > arr2[j].
public class MergeTwoSorted {
    public static void main(String[] args) {
      int[] arr1 = {3,6,7,9};
      int[] arr2 = {1,2,5,8,10};
      int[] arr3 = new int[arr1.length + arr2.length];

      MergeTwo(arr1 , arr2 , arr3);
        System.out.println(Arrays.toString(arr3));
    }

    static void MergeTwo(int[] arr1 , int[] arr2 , int[] arr3){
        int i = 0 , j = 0 , k =  0;
       int count = 0;

        while(i < arr1.length && j < arr2.length){
            if(arr1[i] < arr2[j]){
                arr3[k] = arr1[i];
                k++;
                i++;
            }
            else{
                arr3[k] = arr2[j];
                k++;
                j++;
                count = count + arr1.length - i;
            }
        }

        while(i < arr1.length){
            arr3[k++] = arr1[i++];

        }
        while(j < arr2.length){
            arr3[k++] = arr2[j++];
        }
        System.out.println(count);
    }
}
