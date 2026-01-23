package Domain_model__entity_;

public class Patient_Appointment_Doctor_MedicalRecord_ClinicData {

    private Patient patient;
    private Doctor doctor;
    private MedicalRecord medicalRecord;
    private ClinicData clinicData;
    private Appointment appointment;

    public Patient_Appointment_Doctor_MedicalRecord_ClinicData(
            Patient patient,
            Doctor doctor,
            MedicalRecord medicalRecord,
            ClinicData clinicData,
            Appointment appointment
    ) {
        this.patient = patient;
        this.doctor = doctor;
        this.medicalRecord = medicalRecord;
        this.clinicData = clinicData;
        this.appointment = appointment;
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public MedicalRecord getMedicalRecord() { return medicalRecord; }
    public ClinicData getClinicData() { return clinicData; }
    public Appointment getAppointment() { return appointment; }
}
