package persistence__database;

import Domain_model__entity_.Patient;
import Domain_model__entity_.MedicalRecord;
import java.util.ArrayList;
import java.util.List;

public class Database {

    private List<Patient> patients = new ArrayList<>();
    private List<MedicalRecord> records = new ArrayList<>();

    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public void addMedicalRecord(MedicalRecord record) {
        records.add(record);
    }

    public List<MedicalRecord> getRecords() {
        return records;
    }
}
