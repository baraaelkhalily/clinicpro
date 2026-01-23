package UI_boundary_;

import java.util.Scanner;

public class DoctorUI {

    public void showMenu() {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Doctor Menu ===");
        System.out.println("1. View Appointments");
        System.out.println("2. Exit");
        System.out.print("Choose: ");

        int choice = input.nextInt();

        if (choice == 1) {
            System.out.println("No appointments to show right now.");
        } else {
            System.out.println("Exit Doctor Menu.");
        }
    }
}
