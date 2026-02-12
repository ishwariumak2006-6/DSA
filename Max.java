package Algorithms;

public class Max {
    public static void main(String[] args) {
     int[] arr = {1,5,6,4,2,7,6};
     int ans = Mergesort(arr , 0 , arr.length - 1);
        System.out.println(ans);

    }
    static void Merge(int a[], int l , int m, int r)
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
        while(i<n1 && j<n2){
            if(Left[i]<=Right[j]){
                a[k] = Left[i];
                i++;
            }
            else{
                a[k] = Right[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            a[k++] = Left[i++];

        }
        while(j<n2){
            a[k++] = Right[j++];

        }

    }
    static int Mergesort(int a[], int l, int r){
        if(l<r){
            int  m = l+(r-l)/2;
            Mergesort(a , l , m);
            Mergesort(a , m+1 , r);
            Merge(a , l, m , r);
        }
        return a[a.length - 1 ];
    }
}
