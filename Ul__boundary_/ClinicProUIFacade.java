package UI_boundary_;

public class ClinicProUIFacade {

    private PatientUI patientUI = new PatientUI();
    private DoctorUI doctorUI = new DoctorUI();
    private AdminUI adminUI = new AdminUI();

    public void startSystem() {
        System.out.println("=== Welcome to ClinicPro ===");

        patientUI.showMenu();
        doctorUI.showMenu();
        adminUI.showMenu();

        System.out.println("=== ClinicPro Finished ===");
    }
}
