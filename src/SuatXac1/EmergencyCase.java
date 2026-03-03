package SuatXac1;

import java.util.Stack;

public class EmergencyCase {
    Patient patient;

    Stack<TreatmentStep> steps = new Stack<>();

    public EmergencyCase(Patient patient) {
        this.patient = patient;
        this.steps = new Stack<>();
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    void addStep(TreatmentStep step){
        steps.push(step);
        System.out.println("Thêm thành công");
    }

    TreatmentStep undoStep(){
        if (steps.isEmpty()){
            System.out.println("Danh sách trống");
        }

        return steps.pop();
    }

    void displaySteps(){
        for (TreatmentStep treatmentStep : steps){
            System.out.println(treatmentStep.toString());
        }
    }

    @Override
    public String toString() {
        return "EmergencyCase : " +
                " | patient : " + patient +
                " |  steps : " + steps +
                '\n';
    }
}
