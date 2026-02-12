package Algorithms;

public class MajorEle {
    public static void main(String[] args) {
        int[] arr = {};

    }
    static void Merge(int a[], int l , int m, int r, int target)
    {
        int i,j,k;
        int n1 = m-l+1;
        int n2 = r-m;

        int[] Left = new int[n1];
        int[] Right = new int[n2];

        for(i=0; i<n1 ; i++){
            Left[i] =  a[i+l];
        }
        for(j=0; j<n2 ; j++){
            Right[j] = a[m+1+j];
        }

        i=0;
        j=0;
        k=l;
       int count = 0;
        while(i<n1){
           // a[k++] = Left[i++];
            if(target == Left[i])
            count++;

        }
        while(j<n2){
            if(target == Right[j])
                count++;

        }

    }
    static int Mergesort(int a[], int l, int r , int target){
        if(l<r){
            int  m = l+(r-l)/2;
            Mergesort(a , l , m , target);
            Mergesort(a , m+1 , r , target);
            Merge(a , l, m , r , target);
        }
        return a[a.length - 1 ];
    }
}
