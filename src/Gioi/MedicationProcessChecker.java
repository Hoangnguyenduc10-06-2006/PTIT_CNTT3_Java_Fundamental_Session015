package Gioi;

import java.util.Stack;

public class MedicationProcessChecker {
    Stack<String> stack = new Stack<>();

    boolean checkProcess(String[] actions){
        for (int i = 0; i < actions.length; i++) {
            String action = actions[i];

            if (action == null){
                System.out.println("Sai tại bước " + (i + 1) + ": hành động null");
                return false;
            }

            action = action.trim().toUpperCase();

            if (action.equals("PUSH")){
                stack.push("STEP");
                System.out.println("Bước " + (i + 1) + ": PUSH");
            }else if (action.equals("POP")) {
                if (stack.isEmpty()) {
                    System.out.println("Sai tại bước " + (i + 1) + ": POP khi Stack rỗng");
                    return false;
                }
                stack.pop();
                System.out.println("Bước " + (i + 1) + ": POP");
            }else {
                System.out.println("Sai tại bước " + (i + 1) + ": hành động không hợp lệ - " + action);
                return false;
            }
        }

        if (!stack.isEmpty()) {
            System.out.println("Sai: kết thúc ca trực nhưng Stack chưa rỗng, còn " + stack.size() + " bước chưa hoàn tất");
            return false;
        }

        System.out.println("Quy trình hợp lệ");
        return true;
    }

    public void reset() {
        stack.clear();
    }
}
