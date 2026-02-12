package Algorithms;
import java.util.Scanner;
public class LAS {

    public static int LAS(int arr[],int len){
        int[] inc = new int[len];
        int[] dec = new int[len];
        int result=1;
        for(int i=0;i<len;i++){
            inc[i]=dec[i]=1;
            for (int j = 0;j<i;j++) {
                if(arr[i]>arr[j])
                    inc[i]=Math.max(inc[i],dec[j]+1);
                else if(arr[i]<arr[j])
                    dec[i]=Math.max(dec[i],inc[i]+1);

            }
        }
        return Math.max(result,Math.max(inc[len-1],dec[len-1]));
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int length=LAS(arr,n);
        System.out.println("length"+length);
    }
    }


