package Practice_Algo;

public class AllocateBooks {
    static int numStu(int[] arr, int maxPage){
        int Stu = 1;
        int page = 0;
       for(int i = 0 ; i < arr.length ; i++){
           if(page + arr[i] <= maxPage){
               page += arr[i];

           }else {
               page = arr[i];
               Stu++;
           }
       }
       return Stu;
    }
    static int Allocatebook(int[] arr, int stu){
        int low = 0;
        int high = 0;
        for (int i = 0; i < arr.length; i++) {
            low = Math.max(low, arr[i]);
            high += arr[i];
        }
        System.out.println(low + " " + high);
        int ans = high;
        while(low <= high){
            int mid = (low + high)/2;
            int minstu = numStu(arr, mid);

            if(minstu > stu){
                low = mid + 1;
            }else {
                ans = mid;
                high = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {25, 46, 28, 49, 24};
        int student = 4;

        int ans = Allocatebook(arr, student);
        System.out.println(ans);
    }
}
