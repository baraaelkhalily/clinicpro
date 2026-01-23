package UI_boundary_;

import java.util.Scanner;

public class PatientUI {

    public void showMenu() {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Patient Menu ===");
        System.out.println("1. Book Appointment");
        System.out.println("2. Exit");
        System.out.print("Choose: ");

        int choice = input.nextInt();

        if (choice == 1) {
            System.out.println("Appointment booked (demo).");
        } else {
            System.out.println("Exit Patient Menu.");
        }
    }
}
