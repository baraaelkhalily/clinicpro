package Application_service__control_;

import Domain_model__entity_.Patient;

public class PatientService {

    public Patient createPatient(String name) {
        return new Patient(name);
    }

    public void showPatient(Patient patient) {
        System.out.println("Patient: " + patient.getName());
    }
}
