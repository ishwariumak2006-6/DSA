package Algorithms;

public class Karatsuba {
    public static void main(String[] args) {
        long num1 = 7499;
        long num2 = 5282;

        long result1 = Multiply(num1, num2);
        long result = computeProduct(num2, num1);

        System.out.println("Product of " + num1 + " and " + num2 + " is " + result1);
        System.out.println("Product of " + num1 + " and " + num2 + " is " + result);
    }

    public static long Multiply(long num1, long num2) {

        if (num1 < 10 || num2 < 10) {
            return num1 * num2;
        }

        int length = Math.max(Long.toString(num1).length(), Long.toString(num2).length());
        int halfLength = length / 2;


        long A1 = num1 / (long) Math.pow(10, halfLength);
        long A2 = num1 % (long) Math.pow(10, halfLength);
        long max2 = num2 / (long) Math.pow(10, halfLength);
        long min2 = num2 % (long) Math.pow(10, halfLength);


        long A12 = Multiply(A1, max2);

        long B12 = Multiply(A2, min2);

        long A12_B12 = Multiply(A1 + A2, max2 + min2) -A12 - B12;

        return (A12 * (long) Math.pow(10, 2 * halfLength)) + (A12_B12 * (long) Math.pow(10, halfLength)) + B12;
    }

//    public static long traditionalMul(long x , long y){
//         long product = 0;
//         int m = 0;
//        while(y > 0){
//            while(x > 0){
//                product+= (long) ((y%10)*(x%10)*Math.pow(10 , m));
//                m++;
//                x/=10;
//            }
//            y/=10;
//        }
//        return product;
//    }

    public static long computeProduct(long x, long y) {
        if (x < 10 || y < 10) {
            return x * y;
        }
        long product = 0;
        int yp = 0;

        while (y > 0) {
            long digitY = y % 10;
            long X = x;
            int xp = 0;
            while (X > 0) {
                product += (long) (digitY * (X%10) * Math.pow(10, xp+yp));
                X /= 10;
                xp++;
            }
            y /= 10;
            yp++;
        }

        return product;
    }

}
