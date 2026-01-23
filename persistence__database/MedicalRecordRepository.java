package persistence__database;

import Domain_model__entity_.MedicalRecord;
import java.util.List;

public class MedicalRecordRepository {

    private Database database;

    public MedicalRecordRepository(Database database) {
        this.database = database;
    }

    public void save(MedicalRecord record) {
        database.addMedicalRecord(record);
    }

    public List<MedicalRecord> findAll() {
        return database.getRecords();
    }
}
