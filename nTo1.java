package Algorithms;

public class nTo1 {
    public static void main(String[] args) {
        System.out.println(reach(4));
    }

    static int reach(int n){
        int count = 0;
        int temp = n;
        while(temp != 1){

            if(temp% 2 == 1){
                temp--;
                count++;
            }
            if(temp % 2 == 0){
                temp /=2;
                count++;
            }

        }
        return count;
    }
}
