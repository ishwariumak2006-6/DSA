package Practice_Algo;

import java.util.Arrays;

public class SearchinSorted2D {

    static int[] search(int[][] arr, int k){

        int n = arr.length;
        int i = 0;
        int j = n - 1;

        while(i < n && j >= 0){
            if(arr[i][j] == k){
                return new int[]{i,j};
            }else if(arr[i][j] > k){
                j--;
            }else{
                i++;
            }
        }
        return new int[]{-1,-1};
    }

    public static void main(String[] args) {
        int[][] arr = { {1, 4, 7, 11},
                {2 ,5 ,8 ,12},
                {3, 6, 9, 16},
                {10 ,13 ,14 ,17}};
        int target = 13;
        int[] ans = search(arr, target);
        System.out.println(Arrays.toString(ans));
    }
}
