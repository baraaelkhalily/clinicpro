package persistence__database;

import Domain_model__entity_.Patient;
import java.util.List;

public class PatientRepository {

    private Database database;

    public PatientRepository(Database database) {
        this.database = database;
    }

    public void save(Patient patient) {
        database.addPatient(patient);
    }

    public List<Patient> findAll() {
        return database.getPatients();
    }
}
