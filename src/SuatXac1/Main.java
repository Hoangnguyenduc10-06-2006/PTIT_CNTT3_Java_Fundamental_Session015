package SuatXac1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        EmergencyCaseQueue caseQueue = new EmergencyCaseQueue();

        Patient p1 = new Patient("P01", "An",18);
        Patient p2 = new Patient("P02", "Bình",20);


        EmergencyCase case1 = new EmergencyCase(p1);
        EmergencyCase case2 = new EmergencyCase(p2);


        case1.addStep(new TreatmentStep("Tiếp nhận bệnh nhân", "08:00"));
        case1.addStep(new TreatmentStep("Chẩn đoán ban đầu", "08:05"));
        case1.addStep(new TreatmentStep("Điều trị khẩn cấp", "08:10"));


        case2.addStep(new TreatmentStep("Tiếp nhận bệnh nhân", "08:15"));
        case2.addStep(new TreatmentStep("Xét nghiệm", "08:20"));

        caseQueue.addCase(case1);
        caseQueue.addCase(case2);

        System.out.println("=== Lấy ca cấp cứu tiếp theo (Queue) ===");
        EmergencyCase currentCase = caseQueue.getNextCase();

        if (currentCase != null) {
            System.out.println("Đang xử lý bệnh nhân: " + currentCase.getPatient().getName());

            System.out.println("\n=== Danh sách bước xử lý (Stack) ===");
            currentCase.displaySteps();

            System.out.println("\n=== Undo bước xử lý gần nhất ===");
            System.out.println("Đã hoàn tác: " + currentCase.undoStep());

            System.out.println("\n=== Các bước còn lại ===");
            currentCase.displaySteps();
        }

        System.out.println("\n=== Lấy ca cấp cứu tiếp theo ===");
        EmergencyCase nextCase = caseQueue.getNextCase();
        if (nextCase != null) {
            System.out.println("Đang xử lý bệnh nhân: " + nextCase.getPatient().getName());
            nextCase.displaySteps();
        } else {
            System.out.println("Không còn ca cấp cứu nào!");
        }
    }
}