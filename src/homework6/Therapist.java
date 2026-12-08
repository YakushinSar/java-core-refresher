package homework6;

public class Therapist extends Doctor {

    @Override
    public void treat() {
        System.out.println("Терапевт назначает лечение");
    }

    public void assignDoctor(Patient patient) {
        if (patient.getTreatmentPlan() == 1) {
            patient.setDoctor(new Surgeon());
        } else if (patient.getTreatmentPlan() == 2) {
            patient.setDoctor(new Dentist());
        } else {
            patient.setDoctor(new Therapist());
        }
        System.out.print("Пациент с планом лечения " + patient.getTreatmentPlan() + ": ");
        patient.getDoctor().treat();

    }
}
