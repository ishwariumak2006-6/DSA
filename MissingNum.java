package Practice_Algo;

public class MissingNum {

    static int missingNumber(int[] arr){
        int low = 0;
        int high = arr.length - 1;
        int idx = 0;
        while(low <= high){
            int mid = (low + high)/2;

            if(arr[mid] == mid + 1){
                low = mid + 1;
            }else {
                high = mid - 1;

            }
        }
        return low + 1;
    }

    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6};
        int ans = missingNumber(arr);
        System.out.println(ans);
    }
}
