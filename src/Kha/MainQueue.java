package Kha;

public class MainQueue {
    public static void main(String[] args) {
        PatientQueue pq = new PatientQueue();

        pq.addPatient(new Patient("P01", "Hưng",18));
        pq.addPatient(new Patient("P02", "Bình",15));
        pq.addPatient(new Patient("P03", "Hoàn",36));

        pq.displayQueue();


        pq.callNextPatient();

        pq.peekNextPatient();

    }
}
