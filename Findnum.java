package Algorithms;

public class Findnum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 6, 7, 8};
        int ans = Findnumber(arr);
        System.out.println(ans);
    }

    static int Findnumber(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
       // int pivot = (end - start)/2;
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == mid + 1) {
                //if (arr[mid] > mid) {
                start = mid + 1;
            }
                 else {
                    end = mid - 1;
                }



        }
        return start + 1;
    }
}
