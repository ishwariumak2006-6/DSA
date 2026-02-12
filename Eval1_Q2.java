package Practice_Algo;

import java.util.Scanner;

public class Eval1_Q2 {
    static int MaxEle(int[] arr) {
        int n = arr.length;

        if (n == 1) return arr[0];
        if (arr[0] > arr[1]) return arr[0];
        if (arr[n - 1] > arr[n - 2]) return arr[n - 1];

        int low = 1, high = n - 2;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (arr[mid] >= arr[mid - 1] && arr[mid] >= arr[mid + 1]) {
                return arr[mid];
            }
            else if (arr[mid] < arr[mid + 1]) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        return -1;
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements = ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.print("Enter Elements: ");
        int i = 0 ;
        while( i < n){
            arr[i++] = sc.nextInt();
        }

        int max = MaxEle(arr);
        System.out.println("Peak Element is "+ max);
    }

}
