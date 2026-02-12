package Algorithms;


import java.util.ArrayList;
import java.util.Scanner;

public class examDP {
    static String LongestCommonSubsequence( String A , String B){
        int n = A.length();
        int m = B.length();
        String lcs = "";
//        String s1 = "";
//        if(i <= 0 || j <= 0) return lcs;
//        if(A.charAt(i) == B.charAt(j)){
//                    char c = A.charAt(i);
//                    lcs = lcs + c;
//                    i--;
//                    j--;
//             s1 = LongestCommonSubsequence(i - 1, j - 1 , A , B);
//            }
//
//
//            String s2 = LongestCommonSubsequence(i - 1 , j ,A ,B);
//            String s3 = LongestCommonSubsequence(i , j - 1 , A , B);
//
//            int anslen = Math.max(s1.length() ,Math.max(s2.length() , s3.length()));
//            if(anslen == s1.length()) lcs = s1;
//            if(anslen == s2.length()) lcs = s2;
//            if(anslen == s3.length()) lcs = s3;

        for (int i = 0; i < n; i++){
            for (int j = 0; j < m; j++) {
                if(A.charAt(i) == B.charAt(j)){
                    char c = A.charAt(i);
                    lcs += c;
                    j++;
                }
            }

        }



        return lcs;
    }

    static int MinCost(String A , String B , int[] CA , int[] CB){
        int cost = 0;
        if(A.equals(B)) return 0;
        if(B.isEmpty()){
            for (int i = 0; i < CA.length; i++) {
                cost += CA[i];
            }
            return cost;
        }
        if(A.isEmpty()){
            for (int i = 0; i < CB.length; i++) {
                cost += CB[i];
            }
            return cost;
        }

        String lcs = LongestCommonSubsequence( A , B);
        int k = 0 , i = 0;

        while(k <= A.length()) {
          if(lcs.charAt(i) == A.charAt(k) && lcs.length() !=0){
              k++;
              i++;
              continue;
          }
          cost += CA[k];
          k++;
        }

        k = 0 ; i = 0;
        while(k <= B.length()) {
            if(lcs.charAt(i) == B.charAt(k) && lcs.length() != 0){
                k++;
                i++;
                continue;
            }
            cost += CB[k];
            k++;
        }
        return cost;
    }


    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
        System.out.println("Enter String A: ");
        String A = in.nextLine();
        int n = A.length();

        System.out.println("Enter String B: ");
        String B = in.nextLine();
        int m = B.length();

        int[] CostA = new int[n];
        int[] CostB = new int[m];

        System.out.println("Enter CostA Array");
        for (int i = 0; i < n; i++) {
            CostA[i] = in.nextInt();
        }

        System.out.println("Enter CostB Array");
        for (int i = 0; i < m; i++) {
            CostB[i] = in.nextInt();
        }

        String ans = LongestCommonSubsequence(A, B);
        System.out.println(ans);

        System.out.print("Minimum cost required: ");
        int mincost = MinCost(A , B , CostA , CostB);
        System.out.println(mincost);
    }

}
