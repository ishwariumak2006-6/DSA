package Algorithms;

public class Kth_element {

   public static void main(String[] args) {
    int[] arr1 = {1,2,4,6};
    int[] arr2 = {3,5,7,8,9,10};
    int k = 4;
    System.out.println(kthElement(arr1,arr2,arr1.length,arr2.length,k));
}
public static long kthElement( int[] arr1, int[] arr2, int n, int m, int k) {

    if(arr1.length > arr2.length){
        return kthElement(arr2,arr1,m,n,k);
    }

    int n1 = arr1.length;
    int n2 = arr2.length;

    int start = 0;
    int end = Math.min(k, n1);
    while (start<=end){

        int mid1 = start + (end - start)/2;
        int mid2 = k - mid1;

//
//                     (l1)    (r1)
//        arr1 --->   2 ,3 | 6 , 15
//        arr2 --->  1,3,4 |  7, 10 , 12
//                  (l2)   ^     (r2)
//                    (partition)


        int l1;
        if (mid1 == 0) l1 = Integer.MIN_VALUE;
        else l1 = arr1[mid1 - 1];
        int l2;
        if (mid2 == 0) l2 = Integer.MIN_VALUE;
        else l2 = arr2[mid2 - 1];
        int r1;
        if (mid1 == n1) r1 = Integer.MAX_VALUE;
        else r1 = arr1[mid1];
        int r2;
        if (mid2 == n2) r2 = Integer.MAX_VALUE;
        else r2 = arr2[mid2];


        if(l1 <= r2 && l2 <= r1){
            return Math.max(l1,l2);
        } else if (l1>r2) {
            end = mid1 -1;
        } else{
            start = mid1 +1;
        }
    }
return 0;

}
}
