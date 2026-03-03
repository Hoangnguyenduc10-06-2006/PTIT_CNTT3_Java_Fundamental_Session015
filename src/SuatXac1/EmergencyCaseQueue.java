package SuatXac1;

import Kha.Patient;

import java.util.LinkedList;
import java.util.Queue;

public class EmergencyCaseQueue {
    Queue<EmergencyCase> cases = new LinkedList<>();

    void addCase(EmergencyCase c){
        cases.offer(c);
        System.out.println("Thêm thành công");
    }

    EmergencyCase getNextCase(){
        if (cases.isEmpty()) {
            System.out.println("Không có bệnh nhân nào trong hàng đợi!");
            return null;
        }
        EmergencyCase next = cases.poll();
        System.out.println("Đang gọi bệnh nhân: " + next.toString());
        return next;
    }
}
