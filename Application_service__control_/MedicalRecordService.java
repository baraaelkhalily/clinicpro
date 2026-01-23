package Application_service__control_;

import Domain_model__entity_.MedicalRecord;

public class MedicalRecordService {

    public MedicalRecord createMedicalRecord(String details) {
        return new MedicalRecord(details);
    }

    public void showMedicalRecord(MedicalRecord record) {
        System.out.println("Medical Record: " + record.getDetails());
    }
}
