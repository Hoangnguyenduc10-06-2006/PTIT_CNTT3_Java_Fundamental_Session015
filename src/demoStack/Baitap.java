package demoStack;

import java.util.Stack;

public class Baitap {
    public static void main(String[] args) {
        String string = "Hello các bạn";

        String[] strings = string.split(" ");
        Stack<String> stack = new Stack<>();

        for (int i = 0; i < strings.length; i++) {
            stack.push(strings[i]);
        }

        while (!stack.isEmpty()){
            String element = stack.pop();

            System.out.printf(element + " ");
        }
    }
}
