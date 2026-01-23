package Application_service__control_;

import Domain_model__entity_.Appointment;
import Domain_model__entity_.ClinicData;
import Domain_model__entity_.Doctor;
import Domain_model__entity_.MedicalRecord;
import Domain_model__entity_.Patient;

public class ClinicProServiceFacade {

    private final PatientService patientService = new PatientService();
    private final AppointmentService appointmentService = new AppointmentService();
    private final ClinicDataService clinicDataService = new ClinicDataService();
    private final MedicalRecordService medicalRecordService = new MedicalRecordService();

    public void runDemo() {
        Patient patient = patientService.createPatient("Amara");
        Doctor doctor = new Doctor("Dr. Leen");
        Appointment appointment = appointmentService.createAppointment("13-1-2026");

        ClinicData clinicData = clinicDataService.createClinicData("ClinicPro");
        MedicalRecord record = medicalRecordService.createMedicalRecord("General checkup");

        clinicDataService.showClinicData(clinicData);
        patientService.showPatient(patient);
        System.out.println("Doctor: " + doctor.getName());
        medicalRecordService.showMedicalRecord(record);
        appointmentService.showAppointment(patient, doctor, appointment);
    }
}
