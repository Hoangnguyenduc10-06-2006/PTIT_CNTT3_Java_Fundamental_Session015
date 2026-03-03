package Kha;

import java.util.LinkedList;
import java.util.Queue;

public class PatientQueue {
    Queue<Patient> queue = new LinkedList<>();

    void addPatient(Patient p){
        queue.offer(p);
        System.out.println("Thêm phần tử thành công");
    }

    Patient callNextPatient(){
        if (queue.isEmpty()) {
            System.out.println("Không có bệnh nhân nào trong hàng đợi!");
            return null;
        }
        Patient next = queue.poll();
        System.out.println("Đang gọi bệnh nhân: " + next.toString());
        return next;
    }


    Patient peekNextPatient(){
        if (queue.isEmpty()) {
            System.out.println("Hàng đợi trống!");
            return null;
        }
        return queue.peek();
    }

    void displayQueue(){
        if (queue.isEmpty()) {
            System.out.println("Lịch sử chỉnh sửa trống!");
            return;
        }

        System.out.println("===== DANH SÁCH BỆNH NHÂN ĐANG CHỜ =====");
        for (Patient p : queue) {
            System.out.println(p.toString());
        }
    }
}
