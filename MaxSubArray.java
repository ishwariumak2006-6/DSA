package Practice_Algo;

public class MaxSubArray {

    static int maxCrossSum(int[] arr, int low, int mid, int high){

        int leftSum = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = mid; i >= low ; i--) {
            sum += arr[i];
            if(sum > leftSum) leftSum = sum;
        }

        int rightSum = Integer.MIN_VALUE;
        sum = 0;
        for (int i = mid + 1; i <= high ; i++) {
            sum += arr[i];
            if(sum> rightSum) rightSum = sum;
        }
              return leftSum+rightSum;
    }

    static int maxSum(int[] arr, int low, int high){

        if(low == high) return arr[low];

        int mid = (low + high)/2;

        int leftMax = maxSum(arr,low,mid);
        int rightMax = maxSum(arr, mid + 1, high);
        int crossMax = maxCrossSum(arr, low, mid, high);

        return Math.max(Math.max(leftMax, rightMax), crossMax);
    }
    public static void main(String[] args) {
        int[] arr = {-3, 1, 3, -3, 4, -7};
        int n = arr.length;
        int maxSum = maxSum(arr, 0, n - 1);
        System.out.println("Maximum Contiguous Subsequence Sum = " + maxSum);
    }
}
