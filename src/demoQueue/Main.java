package demoQueue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        // hàng đợi 1 chiều
        Queue<String> queue = new LinkedList<>();

        // thêm vào trong hàm đợi
        queue.add("Apple");
        queue.offer("Fruit");
        // lấy và xóa phần tử ở đầu
        queue.remove();
        queue.poll();
        // lấy và không xóa
        queue.peek();
        queue.element();

        // hàng đợi 2 chiều
        LinkedList<String> linkedList = new LinkedList<>();


        linkedList.addFirst("Hưng");
        linkedList.getFirst();

        linkedList.addLast("Lan");
        linkedList.getLast();
    }
}
