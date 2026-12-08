package homework6;

public class Main {

    public static void main(String[] args) {
        Patient p1 = new Patient(1);
        Patient p2 = new Patient(2);
        Patient p3 = new Patient(3);

        Therapist t = new Therapist();
        t.assignDoctor(p1);
        t.assignDoctor(p2);
        t.assignDoctor(p3);
    }
}
