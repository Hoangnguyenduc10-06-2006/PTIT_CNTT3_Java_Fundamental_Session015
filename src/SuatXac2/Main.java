package SuatXac2;

public class Main {
    public static void main(String[] args) {

        PatientWaitingQueue waitingQueue = new PatientWaitingQueue();
        waitingQueue.addPatient(new Patient("P01", "An", 20, "Nam"));
        waitingQueue.addPatient(new Patient("P02", "Bình", 25, "Nữ"));
        waitingQueue.addPatient(new Patient("P03", "Cường", 30, "Nam"));

        waitingQueue.displayQueue();
        System.out.println("Gọi khám: " + waitingQueue.callNextPatient());


        MedicalRecordHistory history = new MedicalRecordHistory("MR001");
        history.addEdit(new EditAction("Sửa chẩn đoán", "Dr.A", "08:00"));
        history.addEdit(new EditAction("Cập nhật thuốc", "Dr.B", "08:10"));
        history.addEdit(new EditAction("Thêm xét nghiệm", "Dr.C", "08:20"));

        history.displayHistory();
        System.out.println("Undo chỉnh sửa: " + history.undoEdit());


        TicketSystem ticketSystem = new TicketSystem();
        ticketSystem.issueTicket("09:00");
        ticketSystem.issueTicket("09:01");
        ticketSystem.issueTicket("09:02");

        System.out.println("Gọi số: " + ticketSystem.callNextTicket());


        UndoManager undoManager = new UndoManager(5);
        undoManager.addAction(new InputAction("Tên", "An", "Anh", "10:00"));
        undoManager.addAction(new InputAction("Tuổi", "20", "21", "10:05"));
        undoManager.addAction(new InputAction("Địa chỉ", "HN", "HCM", "10:10"));

        undoManager.displayUndoHistory();
        System.out.println("Undo thao tác: " + undoManager.undo());
    }
}