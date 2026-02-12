package Algorithms;

public class Rootfinding {
    public static void main(String[] args) {
     int n = 8;
     bisection(8);
    }
    static double func(double x){
        return (x*x - x - 12);
    }

      static void bisection(double n){
          double a = 0;
        if(func(a) * func(n) >= 0 ){
            System.out.println("root does not exist between this range");
            return;
        }

        double c = a;
        while((n - a) >= 0.01){
            c = (a + n)/2;

            if(func(c) == 0.0)
                break;

            else if (func(c)* func(a) < 0)
                n = c;
            else
                a = c;
        }

          System.out.println("The value of root is : " + c );

    }

}


