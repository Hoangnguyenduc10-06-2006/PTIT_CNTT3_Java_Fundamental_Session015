package SuatXac2;

import java.util.Stack;

public class MedicalRecordHistory {
    private Stack<EditAction> editStack = new Stack<>();
    private String recordId;

    public MedicalRecordHistory(String recordId) {
        this.recordId = recordId;
    }

    public void addEdit(EditAction action) {
        editStack.push(action);
        System.out.println("Đã lưu chỉnh sửa bệnh án");
    }

    public EditAction undoEdit() {
        if (editStack.isEmpty()) {
            System.out.println("Không có chỉnh sửa để hoàn tác!");
            return null;
        }
        return editStack.pop();
    }

    public void displayHistory() {
        if (editStack.isEmpty()) {
            System.out.println("Lịch sử chỉnh sửa trống!");
            return;
        }
        System.out.println("=== Lịch sử chỉnh sửa bệnh án ===");
        for (EditAction action : editStack) {
            System.out.println(action);
        }
    }
}