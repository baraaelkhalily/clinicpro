package Application_service__control_;

import Domain_model__entity_.Appointment;
import Domain_model__entity_.Patient;
import Domain_model__entity_.Doctor;

public class AppointmentService {

    public Appointment createAppointment(String date) {
        return new Appointment(date);
    }

    public void showAppointment(Patient patient, Doctor doctor, Appointment appointment) {
        System.out.println("Appointment booked:");
        System.out.println("Patient: " + patient.getName());
        System.out.println("Doctor: " + doctor.getName());
        System.out.println("Date: " + appointment.getDate());
    }
}
