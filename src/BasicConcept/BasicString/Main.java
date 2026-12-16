package BasicConcept.BasicString;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args){
//        char[] s = {'h', 'e', 'l', 'l', 'o'};
//        reverseStringI(s);
//        List<Character> list = new ArrayList<>();
//        list.add('h');
//        list.add('e');
//        list.add('l');
//        list.add('l');
//        list.add('o');
//        reverseStringII(list);
//        System.out.println(Arrays.toString(s));
//        System.out.println(list);
        String str = "aabbaaa";
        System.out.println(palindromeCheck(str));
    }
    public static void reverseStringI(char[] s) {
        int left = 0;
        int right = s.length - 1;
        while(left <= right){
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            left++;
            right--;
        }
    }
    public static void reverseStringII(List<Character> s) {
        int left = 0;
        int right = s.size() - 1;
        while(left < right){
            char temp = s.get(left);
            s.set(left, s.get(right));
            s.set(right, temp);
            left++;
            right--;
        }
    }
    public static boolean palindromeCheck(String s) {
        int left = 0;
        int right = s.length() - 1;
        while(left <= right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
