package Algorithms;


import java.util.Arrays;
import java.util.Comparator;

class Job {
    float time;
    float weight;
    float ratio;

    public Job(float p , float w){
        time = p;
        weight = w;
        ratio = weight/time;
    }

}
public class JobProcessing {
    public static void main(String[] args) {
        Job[] jobs = {
                new Job(5 ,1),
                new Job(10 , 1),
                new Job(4, 1),
        };

        System.out.println(Schedule(jobs));
    }

    static float Schedule(Job[] jobs) {
        int n = jobs.length;
        float sum = 0;
        float ProcessingTime = 0;

        Arrays.sort(jobs, Comparator.comparing((Job a) -> a.ratio).reversed());

        for (int i = 0; i < jobs.length; i++) {
            ProcessingTime += jobs[i].time;
                sum += ProcessingTime*jobs[i].weight;
        }
        return sum;
    }
}
