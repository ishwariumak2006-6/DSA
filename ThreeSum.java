package Practice_Algo;

import java.util.*;

public class ThreeSum {
    // Better TC-> O(N^2LogM) SC-> O(N)+O(no.of triplets)
    public static List<List<Integer>> triplet(int n, int[] num) {
        Set<List<Integer>> ansSet = new HashSet<>();  // to store unique triplets

        for (int i = 0; i < n; i++) {
            Set<Integer> seen = new HashSet<>();  // numbers seen for this i
            for (int j = i + 1; j < n; j++) {
                int third = -(num[i] + num[j]);

                if (seen.contains(third)) {
                    // Found a triplet
                    int[] temp = {num[i], num[j], third};
                    Arrays.sort(temp); // sort triplet so [a,b,c] is always in order

                    ansSet.add(Arrays.asList(temp[0], temp[1], temp[2]));
                }
                seen.add(num[j]);
            }
        }

        // Convert Set to List
        return new ArrayList<>(ansSet);
    }
// Optimal TC-> O(nlogn) + O(N^2)  SC-> O(no. of triplets)
    public static List<List<Integer>> triplet1(int n, int[] num) {
        Arrays.sort(num);
        List<List<Integer>> ans = new ArrayList<>();
         for(int i = 0; i < n ; i++){
            if(i>0 && num[i] == num[i-1]) continue;
            int j = i+1;
            int k = n-1;

            while(j < k){
                int sum = num[i] + num[j] + num[k];
                if(sum>0){
                    k--;
                }else if(sum < 0){
                    j++;
                }else {
                    List<Integer> temp = Arrays.asList(num[i], num[j], num[k]);
                    ans.add(temp);
                    j++;
                    k--;
                }
            }
        }
         return ans;
    }

    // Quick test
    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> res = triplet1(nums.length, nums);
        System.out.println(res);
    }
}
