package Gioi;

public class Gioi2 {
    public static void main(String[] args) {
        EmergencyQueue emergencyQueue = new EmergencyQueue();

        EmergencyPatient p1 = new EmergencyPatient("E01", "An", 1);
        EmergencyPatient p2 = new EmergencyPatient("E02", "Bình", 2);
        EmergencyPatient p3 = new EmergencyPatient("E03", "Chi", 1);
        EmergencyPatient p4 = new EmergencyPatient("E04", "Dũng", 2);

        emergencyQueue.addPatient(p1);
        emergencyQueue.addPatient(p2);
        emergencyQueue.addPatient(p3);
        emergencyQueue.addPatient(p4);

        System.out.println("\n=== Danh sách trong hàng đợi ===");
        emergencyQueue.displayQueue();

        System.out.println("\n=== Gọi bệnh nhân tiếp theo ===");
        System.out.println("Đang gọi: " + emergencyQueue.callNextPatient());

        System.out.println("\n=== Gọi bệnh nhân tiếp theo ===");
        System.out.println("Đang gọi: " + emergencyQueue.callNextPatient());

        System.out.println("\n=== Danh sách còn lại ===");
        emergencyQueue.displayQueue();
    }
}
