package Algorithms;

public class newInversion {
    public static void main(String[] args) {
        int[] arr = {1,20,6,4,5};
        int ans = countInv(arr , 0 , arr.length -1 );
        System.out.println(ans);
    }

    static int MergeCount(int[] arr3 , int s , int m ,int e){

        int n1 = m-s+1; int n2 = e - m;
        int[] arr1 = new int[n1];
        int[] arr2 = new int[n2];
        int k = 0;
        int mid = (arr3.length)/2;

        for(int i = 0; i < n1 ; i++) {
            arr1[i] = arr3[i + s];
        }

        for(int j = 0; j < n2 ; j++) {
            arr2[j] = arr3[m + 1 +j];
        }
        int count = 0;
        int i = 0 , j = 0 ;
        k = s;

        while(i < n1 && j < n2){
            if(arr1[i] < arr2[j]){
                arr3[k++] = arr1[i++];
            }
            else{
                arr3[k++] = arr2[j++];
                if(i < j && arr3[i] > 2*arr3[j]) {
                    count += n1 - i;
                }
            }
        }
        // arr1 remains(i<j not satisfied)
        while(i < n1){
            arr3[k++] = arr1[i++];

        }
        while(j < n2){
            arr3[k++] = arr2[j++];
            if(2*arr3[k]  < arr3[k - 1] && k < arr3.length){
                count += n2 - k;
            }
        }
        return count;

    }
    static int countInv(int[] arr , int s, int e){
        int count = 0;
        if(s < e){
            int m = (e + s) /2;

            count += countInv(arr , s , m);
            count += countInv(arr , m + 1 , e);

            count += MergeCount(arr , s ,m , e );
        }
        return  count;
    }
}
