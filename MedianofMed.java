package Algorithms;

import java.util.Arrays;

public class MedianofMed {
    public static void main(String[] args) {
        int[] arr = {4 , 8 , 7 , 9 , 8 , 25 , 45, 61 , 21 , 56};
        int k = 3;
        int ans = Select(arr , k);
        System.out.println(ans);
    }

    static int Select(int[] arr , int k){

        if(k <= 5){
            Arrays.sort(arr);
            return arr[k-1];
        }

        int n = (int) Math.ceil((double)arr.length/5);
        int[] medians = new int[n];
        for (int i = 0; i < n; i++) {
            int start = i * 5;
            int end = Math.min(start + 5, arr.length);
            int[] group = Arrays.copyOfRange(arr, start, end);
            Arrays.sort(group);
            medians[i] = group[group.length / 2]; // Get the median of the group
        }


        int pivot = Select(medians, (medians.length + 1) / 2);

        // Step 3: Partition the array around the pivot
        int leftCount = 0, rightCount = 0;
        for (int value : arr) {
            if (value < pivot) leftCount++;
            else if (value > pivot) rightCount++;
        }

        int[] Left = new int[leftCount];
        int[] Right = new int[rightCount];
        int l = 0, r = 0;

        for (int value : arr) {
            if (value < pivot) {
                Left[l++] = value;
            } else if (value > pivot) {
                Right[r++] = value;
            }
        }

        int L = leftCount + 1; // Pivot itself is at position L

        // Step 4: Recur based on the position of k
        if (k == L) {
            return pivot;
        } else if (k < L) {
            return Select(Left, k);
        } else {
            return Select(Right, k - L);
        }

    }

}
