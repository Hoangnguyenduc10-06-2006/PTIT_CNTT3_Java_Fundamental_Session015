package Kha;

import Kha.EditAction;

import java.util.Stack;

public class MedicalRecordHistory {
    private Stack<EditAction> history = new Stack<>();

    public void addEdit(EditAction action) {
        history.push(action);
        System.out.println("Đã lưu chỉnh sửa vào lịch sử!");
    }


    public EditAction undoEdit() {
        if (history.isEmpty()) {
            System.out.println("Không có chỉnh sửa nào để hoàn tác!");
            return null;
        }
        EditAction lastEdit = history.pop();
        System.out.println("Đã hoàn tác chỉnh sửa: " + lastEdit.getDescription());
        return lastEdit;
    }


    public EditAction getLatestEdit() {
        if (history.isEmpty()) {
            System.out.println("Chưa có chỉnh sửa nào!");
            return null;
        }
        return history.peek();
    }


    public boolean isEmpty() {
        return history.isEmpty();
    }


    public void displayHistory() {
        if (history.isEmpty()) {
            System.out.println("Lịch sử chỉnh sửa trống!");
            return;
        }

        System.out.println("===== Lịch sử hồ sơ =====");
        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }
}