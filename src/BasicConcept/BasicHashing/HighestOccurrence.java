package BasicConcept.BasicHashing;

import java.util.Arrays;
import java.util.HashMap;

public class HighestOccurrence {
    public static void main(String[] args){
        int[] nums = {1, 2, 2, 3, 3, 3};
        int[] arr = {4, 1, 4, 2, 1};
        System.out.println(mostFrequentElementI(nums));
        System.out.println(mostFrequentElementII(arr));
        System.out.println(mostFrequentElementIII(arr));
    }

    // Brute Force
    public static int mostFrequentElementI(int[] nums) {
        if(nums.length == 0){
            return -1;
        }
        int hash = nums[0];
        int maxFreq = 0;
        for (int i = 0; i < nums.length; i++) {
            int currentFreq = 0;
            for (int j = 0; j < nums.length; j++) {
                if(nums[j] == nums[i]){
                    currentFreq++;
                }
            }
            if(currentFreq > maxFreq || (currentFreq == maxFreq) && nums[i] < hash){
                maxFreq = currentFreq;
                hash = nums[i];
            }
        }
        return hash;
    }

    // Better solution
    public static int mostFrequentElementII(int[] nums) {
        if(nums.length == 0){
            return -1;
        }
        Arrays.sort(nums);
        int ans = nums[0];
        int maxFreq = 0;
        int start = 0;
        while(start < nums.length){
            int end = start;
            while (end < nums.length && nums[start] == nums[end]){
                end++;
            }

            int currentFreq = end - start;
            int currentValue = nums[start];
            if(currentFreq > maxFreq || (currentFreq == maxFreq) && currentValue < ans){
                maxFreq = currentFreq;
                ans = currentValue;
            }
            start = end;
        }
        return ans;
    }


    public static int mostFrequentElementIII(int[] nums){
        if(nums.length == 0){
            return -1;
        }
        HashMap<Integer, Integer> map = new HashMap<>();
        int ans = nums[0];
        int maxFreq = 0;
        for(int val: nums){
            int currentFreq = map.getOrDefault(val, 0) + 1;
            map.put(val, currentFreq);

            if(currentFreq > maxFreq || (currentFreq == maxFreq && val < ans)){
                maxFreq = currentFreq;
                ans = val;
            }
        }
        return ans;
    }
}
