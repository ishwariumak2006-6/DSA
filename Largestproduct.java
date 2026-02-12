package Algorithms;

public class Largestproduct {
    public static void main(String[] args) {
        int[] arr = {-1, 2, -3, -4, 5};


    }

    static void Merge(int a[], int l , int m, int r)
    {   int Lpro = 1, Rpro = 1;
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
      int curr = 1;
       for( i = 0 ; i <n1 ; i++){
            curr *= Left[i];
           if(curr > Lpro){
               Lpro *= curr;
           }
       }
        for( i = 0 ; i <n2 ; i++){
            curr *= Right[i];
            if(curr > Rpro){
                Rpro *= curr;
            }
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
    static int productmid(int element , int start , int end){
       return 0;

        }
    }


