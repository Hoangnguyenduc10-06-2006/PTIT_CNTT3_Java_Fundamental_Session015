package Gioi;

public class Gioi1 {
    public static void main(String[] args) {
        MedicationProcessChecker checker = new MedicationProcessChecker();

        String[] process1 = {"PUSH", "PUSH", "POP", "POP"};
        checker.checkProcess(process1);

        System.out.println("-----");

        String[] process2 = {"POP"};
        checker.checkProcess(process2);

        System.out.println("-----");

        String[] process3 = {"PUSH", "PUSH"};
        checker.checkProcess(process3);
    }
}
