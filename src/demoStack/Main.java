package demoStack;

import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        int b = 20;
        demo();
        Stack<Integer> stack = new Stack<>();


        // thêm phần tử vào trong stack
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        System.out.println(stack);

        // lấy và xóa phần tử trên cùng
        System.out.println(stack.pop());
        System.out.println(stack);
        // lấy phần tử trên cùng mà không xóa

        System.out.println(stack.peek());
        System.out.println(stack);

        // duyệt Stack

        while (!stack.isEmpty()){
            Integer top = stack.pop();

            // sử lý top

            System.out.println("Top : " + top);
        }
    }

    public static void demo(){
        int a = 10;
        for (int i = 0; i < a; i++) {
            System.out.println(i);
        }
    }
}
