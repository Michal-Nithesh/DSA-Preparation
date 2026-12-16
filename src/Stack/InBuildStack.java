package Stack;

import java.util.Stack;

public class InBuildStack {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(6);
        stack.push(8);
        stack.push(10);
        stack.push(12);
        stack.push(14);

        // Last In First Out
        System.out.println(stack.pop()); // It will return the element
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
    }
}
