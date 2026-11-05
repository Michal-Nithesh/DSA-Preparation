package Recursion;

import java.util.ArrayList;
import java.util.List;

public class Permutations {
    public static void main(String[] args){
        int[] arr = {1, 2, 3};
        System.out.println("Method I: ");
        System.out.println(permute(arr));
        List<List<Integer>> result = new ArrayList<>();
        permutationMethodII(arr, 0, result);
        System.out.println("Method II: ");
        System.out.println(result);
    }
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] freq = new boolean[nums.length];
        permutationMethodI(nums, new ArrayList<>(), result, freq);
        return result;
    }
    public static void permutationMethodI(int[] arr, List<Integer> current, List<List<Integer>> result, boolean[] freq){
        if(current.size() == arr.length){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i = 0; i < arr.length; i++){
            if(!freq[i]){
                freq[i] = true;
                current.add(arr[i]);
                permutationMethodI(arr, current, result, freq);
                current.remove(current.size() - 1);
                freq[i] = false;
            }
        }
    }
    // Swap Method
    public static void permutationMethodII(int[] arr, int idx, List<List<Integer>> result){
        if(idx == arr.length){
            List<Integer> list = new ArrayList<>();
            for(int i = 0; i < arr.length; i++){
                list.add(arr[i]);
            }
            result.add(new ArrayList<>(list));
            return;
        }
        for(int i = idx; i < arr.length; i++){
            swap(arr, i, idx);
            permutationMethodII(arr, idx + 1, result);
            swap(arr, i, idx);
        }
    }
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
