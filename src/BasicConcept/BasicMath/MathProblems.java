package BasicConcept.BasicMath;

import java.util.ArrayList;
import java.util.Collections;

import static BasicConcept.BasicMath.GCD.GCDMethodIII;

public class MathProblems {
    public static void main(String[] args){
//        System.out.println(countAllDigit(473));
//        System.out.println(countOddDigit(25));
        System.out.println(largestDigit(99));
//        System.out.println(reverseNumber(536));
//        System.out.println(isPalindrome(104));
//        System.out.println(isArmstrong(153));
//        System.out.println(Arrays.toString(divisors(6)));
    }
    public static int countALlDigit(int n) {
        int count = 0;
        while(n > 0){
            count++;
            n = n / 10;
        }
        return count;
    }
    public static int countOddDigit(int n){
        int count = 0;
        while(n > 0){
            int lastDigit = n % 10;
            if((lastDigit & 1) == 1){
                count++;
            }
            n = n / 10;
        }
        return count;
    }
    static int reverseNumber(int n){
        int rev = 0;
        while(n > 0){
            int lastDigit = n % 10;
            rev = rev * 10 + lastDigit;
            n = n / 10;
        }
        return rev;
    }
    public static boolean isPalindrome(int n) {
        if(n < 0){
            return false;
        }
        int reverse = reverseNumber(n);
        return reverse == n;
    }
    public static int largestDigit(int n){
        int large = 0;
        while(n > 0){
            int lastDigit = n % 10;
            large = Math.max(large, lastDigit);
            n = n / 10;
        }
        return large;
    }
    public static int factorial(int n) {
        int fact = 1;
        if(n <= 1){
            return 1;
        }
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
    public static int factorialRec(int n) {
        if(n <= 1){
            return n;
        }
        return factorialRec(n - 1) + factorialRec(n - 2);
    }

    public static boolean isArmstrong(int n) {
        int get = check(n);
        if(get == n){
            return true;
        }
        return false;
    }
    public static int check(int n){
        int sum = 0;
        while(n > 0) {
            int lastDigit = n % 10;
            sum += lastDigit * lastDigit * lastDigit;
            n = n / 10;
        }
        return sum;
    }
    // Brute force
    public static boolean isPerfect(int n) {
        int sum = 0;
        if(n <= 1){
            return false;
        }
        for(int i = 1; i < n; i++){
            if(n % i == 0){
                sum += i;
            }
        }
        return sum == n;
    }
    // Optimal solution
    public static boolean isPerfect2(int n){
        int sum = 0;
        if(n <= 1){
            return false;
        }
        for(int i = 2; i * i < n; i++){
            if(n % i == 0){
                if(i * i == n){
                    sum += i;
                } else {
                    sum = i + (n / i);
                }
            }
        }
        return sum == n;
    }

    public static int LCMMethodI(int n1, int n2) {
        int max = Math.max(n1, n2);

        for (int i = max; i <= n1 * n2; i++) {
            if (i % n1 == 0 && i % n2 == 0) {
                return i;
            }
        }

        return -1;
    }
    public static int LCMMethodII(int n1, int n2) {
        return (n1 / GCDMethodIII(n1, n2)) * n2;
    }

    public int[] divisors(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i < Math.sqrt(n); i++) {
            if(n % i == 0){
                list.add(i);
                if(i != n / i){
                    list.add(n / i);
                }
            }
        }
        Collections.sort(list);
        int[] ans = new int[list.size()];
        for(int i = 0; i < list.size(); i++){
            ans[i] = list.get(i);
        }
        return ans;
    }
}
