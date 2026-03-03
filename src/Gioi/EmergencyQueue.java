package Gioi;

import Kha.EditAction;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class EmergencyQueue {
    Queue<EmergencyPatient> queue = new PriorityQueue<>(
            (p1, p2) -> p2.getPriority() - p1.getPriority()
    );

    void addPatient(EmergencyPatient p){
        queue.offer(p);
        System.out.println("Thêm bệnh nhân thành công");
    }

    EmergencyPatient callNextPatient() {
        if (queue.isEmpty()){
            System.out.println("Không có bệnh nhân trong hàng đợi");
            return null;
        }
        return queue.poll();
    }

    boolean isEmpty(){
        return queue.isEmpty();
    }

    void displayQueue(){
        System.out.println("Danh sách bệnh nhân : ");
        for (EmergencyPatient emergencyPatient : queue){
            System.out.println(emergencyPatient.toString());
        }
    }
}
