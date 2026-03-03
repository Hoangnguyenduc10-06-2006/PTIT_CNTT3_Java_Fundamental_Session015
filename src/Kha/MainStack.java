package Kha;


import java.time.LocalDateTime;

public class MainStack {
    public static void main(String[] args) {
        MedicalRecordHistory history = new MedicalRecordHistory();


        history.addEdit(new EditAction(
                "Cập nhật chẩn đoán bệnh",
                LocalDateTime.now().toString()
        ));

        history.addEdit(new EditAction(
                "Thêm kết quả xét nghiệm máu",
                LocalDateTime.now().toString()
        ));

        history.addEdit(new EditAction(
                "Chỉnh sửa đơn thuốc",
                LocalDateTime.now().toString()
        ));

        history.displayHistory();

        System.out.println("\nChỉnh sửa gần nhất:");
        System.out.println(history.getLatestEdit());

        System.out.println("\nThực hiện Undo:");
        history.undoEdit();

        System.out.println("\nLịch sử sau khi Undo:");
        history.displayHistory();
    }
}