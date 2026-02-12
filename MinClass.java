package Algorithms;
class ClassSchedule {
    int starttime;
    int finishtime;

    public ClassSchedule(int S, int F) {
        starttime = S;
        finishtime = F;
    }
}
public class MinClass {
    public static void main(String[] args) {

        ClassSchedule[] classes = {
                new ClassSchedule(3, 5),
                new ClassSchedule(8, 9),
                new ClassSchedule(6, 8),
                new ClassSchedule(2, 5),
                new ClassSchedule(3, 8)
        };

        for (int i = classes.length / 2 - 1; i <= 0; i--) Heapify(classes, i);
    }

   static void Heapify(ClassSchedule[] arr , int index){
           int n = arr.length;
           int min = index;
           int left = 2 * index + 1;
           int right = 2 * index + 2;
//
//           if ((left < n) && (arr[left] < arr[min]))
//               min = left;
//
//           if (right < n && arr[right] < arr[min])
//               min = right;

           if (min != index) {
               swap(arr[index], arr[min]);
               Heapify(arr, min);
           }
    }
    static void swap(ClassSchedule a1, ClassSchedule a2){
        ClassSchedule temp = a1;
        a1 = a2;
        a2 = temp;
    }

    static ClassSchedule ExtractMin(ClassSchedule[] arr) {
            ClassSchedule temp = arr[0];
             arr[0] = arr[arr.length - 1];
             Heapify(arr , 0);
             return arr[0];
    }

}
