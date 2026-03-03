package SuatXac2;


import java.util.LinkedList;
import java.util.Queue;

public class PatientWaitingQueue {
    private Queue<Patient> waitingQueue = new LinkedList<>();
    private int totalPatients = 0;

    public void addPatient(Patient p) {
        waitingQueue.offer(p);
        totalPatients++;
        System.out.println("Đã thêm bệnh nhân vào hàng chờ: " + p.getName());
    }

    public Patient callNextPatient() {
        if (waitingQueue.isEmpty()) {
            System.out.println("Không có bệnh nhân nào đang chờ!");
            return null;
        }
        totalPatients--;
        return waitingQueue.poll();
    }

    public void displayQueue() {
        if (waitingQueue.isEmpty()) {
            System.out.println("Hàng chờ trống!");
            return;
        }
        System.out.println("=== Danh sách bệnh nhân chờ khám ===");
        for (Patient p : waitingQueue) {
            System.out.println(p);
        }
    }

    public int getTotalPatients() {
        return totalPatients;
    }
}