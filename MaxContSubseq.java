package Algorithms;

import static Algorithms.MaxPro.maxSubArraySum;

public class MaxContSubseq {

    public static void main(String[] args) {
        int[] arr = {-3, 1, 3, -3, 4, -7,};
        int n = arr.length;
        int max_sum = maxSubArraySum(arr, 0, n - 1);

       System.out.println(max_sum);
    }

    public static int maxSubArray(int[] arr, int left, int right) {
        // Base case: if only one element
        if (left == right) {
            return arr[left];
        }

        int mid = (left + right) / 2;

        int leftSum = maxSubArray(arr, left, mid);
        int rightSum = maxSubArray(arr, mid + 1, right);
        int crossSum = maxCrossingSubArray(arr, left, mid, right);

        // Return the maximum of the three
        return Math.max(Math.max(leftSum, rightSum), crossSum);
    }

    public static int maxCrossingSubArray(int[] arr, int left, int mid, int right) {
        // Find the maximum sum starting from mid and going left
        int leftMaxSum = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = mid; i >= left; i--) {
            sum += arr[i];
            leftMaxSum = Math.max(leftMaxSum, sum);
        }

        // Find the maximum sum starting from mid+1 and going right
        int rightMaxSum = Integer.MIN_VALUE;
        sum = 0;
        for (int i = mid + 1; i <= right; i++) {
            sum += arr[i];
            rightMaxSum = Math.max(rightMaxSum, sum);
        }
        return leftMaxSum + rightMaxSum;
    }
}
