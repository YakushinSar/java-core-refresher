package homework6;

public class Patient {

    private int treatmentPlan;
    private Doctor doctor;

    public Doctor getDoctor() {
        return doctor;
    }

    public int getTreatmentPlan() {
        return treatmentPlan;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient(int treatmentPlan) {
        this.treatmentPlan = treatmentPlan;
    }
}
