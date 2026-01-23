package UI_boundary_;

import java.util.Scanner;

public class AdminUI {

    public void showMenu() {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Admin Menu ===");
        System.out.println("1. View System Info");
        System.out.println("2. Exit");
        System.out.print("Choose: ");

        int choice = input.nextInt();

        if (choice == 1) {
            System.out.println("ClinicPro System is running...");
        } else {
            System.out.println("Exit Admin Menu.");
        }
    }
}
