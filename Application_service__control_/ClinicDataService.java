package Application_service__control_;

import Domain_model__entity_.ClinicData;

public class ClinicDataService {

    public ClinicData createClinicData(String clinicName) {
        return new ClinicData(clinicName);
    }

    public void showClinicData(ClinicData clinicData) {
        System.out.println("Clinic: " + clinicData.getClinicName());
    }
}
