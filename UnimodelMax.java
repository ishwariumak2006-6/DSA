package Algorithms;

public class UnimodelMax {

        public static void main(String[] args) {
            int[] nums = {1 , 2 , 3 , 5 , 7 , 4 , 2 , 0};
            int ans = peakIndex(nums);
            System.out.println(ans);

        }static int peakIndex(int[] arr){
            int start = 0;
            int end = arr.length -1;
            while(start < end ){
                int mid = start + (end - start) / 2;
                if(arr[mid] > arr[mid + 1]){
                    // Dec part of array.
                    //may be the answer but check.
                    end = mid;
                }
                else {
                    start = mid + 1;
                    // becoz we know that mid +1 element > mid element
                }
            }
            // in the end start == end and pointing to largest number because of the 2 checks above.
            return arr[start];
        }
    }

