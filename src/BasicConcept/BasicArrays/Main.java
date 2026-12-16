package BasicConcept.BasicArrays;

import Recursion.Array;

import java.util.Arrays;

public class Main {
    public static void main(String[] args){
        int n=5;
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(sum(arr, n));
        System.out.println(arraySortedOrNot(arr, n));
        reverse(arr, 0, 4);
        System.out.println(Arrays.toString(arr));
    }
    public static int sum(int arr[], int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        return sum;
    }
    public static int countOdd(int[] arr, int n) {
        int count  = 0;
        for(int i = 0; i < n; i++){
            if((arr[i] & 1) == 1){
                count++;
            }
        }
        return count;
    }
    public static boolean arraySortedOrNot(int[] arr, int n) {
         for(int i = 1; i < n; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }
    public static void reverse(int[] arr, int left, int right) {
        if(left >= right){
            return;
        }
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        reverse(arr, left + 1, right - 1);
    }
}
