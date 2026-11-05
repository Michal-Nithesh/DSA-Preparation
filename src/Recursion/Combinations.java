package Recursion;

import java.util.ArrayList;
import java.util.List;

public class Combinations {
    public static void main(String[] args){
        int[] arr = {1, 2, 3};
        System.out.println("Method I: ");
        methodI(arr, 0, new ArrayList<>());
        System.out.println("Method II: ");
        methodII(arr, 0, new ArrayList<>());
    }
    public static void methodI(int[] arr, int idx, List<Integer> ds) {
        if (idx == arr.length) {
            System.out.println(ds);
            return;
        }
        ds.add(arr[idx]); // Pick
        methodI(arr, idx + 1, ds);
        ds.remove(ds.size() - 1); // Backtrack
        methodI(arr, idx + 1, ds); // Not Pick
    }
    public static void methodII(int[] arr, int idx, List<Integer> ds) {
        System.out.println(ds);

        for (int i = idx; i < arr.length; i++) {
            ds.add(arr[i]); // Pick element
            methodII(arr, i + 1, ds);    // Recursive call
            ds.remove(ds.size() - 1);   // Backtrack
        }
    }
}
