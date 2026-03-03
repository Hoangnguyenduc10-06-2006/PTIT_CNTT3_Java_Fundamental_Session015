package SuatXac2;

import java.util.Stack;

public class UndoManager {
    private Stack<InputAction> undoStack = new Stack<>();
    private int maxUndoSteps;

    public UndoManager(int maxUndoSteps) {
        this.maxUndoSteps = maxUndoSteps;
    }

    public void addAction(InputAction action) {
        if (undoStack.size() >= maxUndoSteps) {
            undoStack.remove(0);
        }
        undoStack.push(action);
        System.out.println("Đã lưu thao tác nhập liệu");
    }

    public InputAction undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Không có thao tác để Undo!");
            return null;
        }
        return undoStack.pop();
    }

    public void displayUndoHistory() {
        if (undoStack.isEmpty()) {
            System.out.println("Không có lịch sử Undo");
            return;
        }
        System.out.println("=== Lịch sử Undo ===");
        for (InputAction action : undoStack) {
            System.out.println(action);
        }
    }
}