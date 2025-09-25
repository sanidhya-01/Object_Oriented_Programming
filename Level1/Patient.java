import java.util.ArrayList;
import java.util.List;

// Patient Class
class Patient {
    private String name;
    private List<Doctor> consultedDoctors;

    public Patient(String name) {
        this.name = name;
        this.consultedDoctors = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // Add doctor to patient's list
    public void addDoctor(Doctor doctor) {
        if (!consultedDoctors.contains(doctor)) {
            consultedDoctors.add(doctor);
        }
    }

    // Show all doctors patient has consulted
    public void showDoctors() {
        System.out.println(name + " has consulted with:");
        for (Doctor d : consultedDoctors) {
            System.out.println("- Dr. " + d.getName());
        }
    }
}

// Doctor Class
class Doctor {
    private String name;
    private List<Patient> patients;

    public Doctor(String name) {
        this.name = name;
        this.patients = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // Doctor consults a patient (communication + association)
    public void consult(Patient patient) {
        if (!patients.contains(patient)) {
            patients.add(patient);
            patient.addDoctor(this); // maintain both sides
        }
        System.out.println("Dr. " + name + " is consulting " + patient.getName());
    }

    // Show all patients this doctor has consulted
    public void showPatients() {
        System.out.println("Dr. " + name + " has consulted with:");
        for (Patient p : patients) {
            System.out.println("- " + p.getName());
        }
    }
}

// Hospital Class (container for doctors and patients)
class Hospital {
    private String hospitalName;
    private List<Doctor> doctors;
    private List<Patient> patients;

    public Hospital(String hospitalName) {
        this.hospitalName = hospitalName;
        this.doctors = new ArrayList<>();
        this.patients = new ArrayList<>();
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
    }

    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    public void showHospitalDetails() {
        System.out.println("Hospital: " + hospitalName);
        System.out.println("Doctors:");
        for (Doctor d : doctors) {
            System.out.println("- Dr. " + d.getName());
        }
        System.out.println("Patients:");
        for (Patient p : patients) {
            System.out.println("- " + p.getName());
        }
    }
}

// Main Class for Demo
public class HospitalAssociationDemo {
    public static void main(String[] args) {
        // Create Hospital
        Hospital hospital = new Hospital("City Hospital");

        // Create Doctors
        Doctor d1 = new Doctor("Smith");
        Doctor d2 = new Doctor("Johnson");

        // Create Patients
        Patient p1 = new Patient("Alice");
        Patient p2 = new Patient("Bob");

        // Add doctors & patients to hospital
        hospital.addDoctor(d1);
        hospital.addDoctor(d2);
        hospital.addPatient(p1);
        hospital.addPatient(p2);

        // Consultations (communication)
        d1.consult(p1);
        d1.consult(p2);
        d2.consult(p1);

        System.out.println();

        // Show hospital details
        hospital.showHospitalDetails();

        System.out.println();

        // Show consultations
        d1.showPatients();
        d2.showPatients();
        p1.showDoctors();
        p2.showDoctors();
    }
}
