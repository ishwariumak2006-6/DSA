package Algorithms;

public class Apower_n {
    public static void main(String[] args) {
        int a = 2;
        int n = 10;

        int ans  = Power(a , n);
        System.out.println(ans);
    }

     static int Power(int a, int n) {
        if(n == 0){
            return 1;
        }
        int temp = 1;

            temp = Power(a, n / 2);
            if ((n%2) == 0) {
                return temp * temp;
            } else {
                return (a * temp * temp);
        }
    }

}
