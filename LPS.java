package Algorithms;

import java.util.*;

public class LPS {
     static int Lps(int[] arr){
        int n=arr.length;
        int [][]dp=new int[n][n];
        for(int i=0;i<n;i++)
            dp[i][i]=1;
        for(int len=2;len<=n;len++){
            for(int k=0;k<=n-len;k++){
                int j=k+len-1;
                if(arr[k]==arr[j])
                    dp[k][j]=dp[k+1][j-1]+2;
                else
                    dp[k][j]=Math.max(dp[k+1][j],dp[k][j-1]);

            }
        }
        return dp[0][n-1];

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of elements: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("enter element "+ i +" ");
            arr[i]=sc.nextInt();
        }
        int length=Lps(arr);
        System.out.println("result : "+length);
    }
}
