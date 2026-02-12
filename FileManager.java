package Algorithms;

import java.util.PriorityQueue;

public class FileManager {

    public static void main(String[] args) {
        PriorityQueue<Integer> minheap = new PriorityQueue();
       int[] arr = {5 , 7 , 9 , 13};
        for (int i = 0; i < arr.length; i++) {
            minheap.add(arr[i]);
        }

        int compute = 0;
        int total_compute = 0;
        while(minheap.size() > 1){
              int first = minheap.poll();
              int second = minheap.poll();
               compute = first + second;

               total_compute += compute;
              minheap.add(compute);

        }

        System.out.println("Computations = "+ total_compute);
    }


}
