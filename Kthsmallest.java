package Practice_Algo;

public class Kthsmallest {
    public static int kthSmallest(int[] arr1, int[] arr2, int k){

        int m = arr1.length;
        int n = arr2.length;

        int i =0 ;
        int j = 0;

        while(true){
            if(i == m) return arr2[j+k -1];
            if(j == n) return arr1[i+k -1];
            if(k == 1) return Math.min(arr1[i], arr2[j]);

            int half = k/2;

            int newI = Math.min(i+half, m) - 1;
            int newJ = Math.min(j+half, n) - 1;

            if(arr1[newI] <= arr2[newJ]){
                k -= (newI - i + 1);
                i = newI + 1;
            }else {
                k -= (newJ - j + 1);
                j = newJ + 1;
            }
        }
    }
    public static void main(String[] args) {
        int[] A = {2, 3, 6, 7, 9};
        int[] B = {1, 4, 8, 10};
        int k = 6;
        System.out.println("The " + k + "-th smallest element is: " + kthSmallest(A, B, k));
    }
}
