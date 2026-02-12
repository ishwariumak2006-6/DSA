package Algorithms;

public class Q7 {
    public static double multi(long x,int y){

        if(x<10)
            return x*y;

        // sum+=(x%10)*y;
        // x= (x - x%10)/10;
        // multi(x, y, sum);

        // return sum;

        int n = Long.toString(x).length();
        int m = n/2;

        long hi = x/(long) Math.pow(10, m);
        long lo = x% (long) Math.pow(10, m);

        double z0 = multi(hi, y);
        double z1 = multi(lo, y);
        return z0*Math.pow(10, m) + z1;
    }

    public static void main(String[] args) {

        int n1= 1234;
        int n2 = 5;
        double sum = multi(n2, n1);
        System.out.println(sum);
}

}
