package dscapstone;
import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of parking slots: ");
        int n = sc.nextInt();
        sc.nextLine();
        ParkingSystem ps = new ParkingSystem();
        for (int i = 0; i < n; i++) {
            ps.addSlot();
        }
        while (true) {
            System.out.println("\n===== PARKING MENU =====");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Add Slot");
            System.out.println("3. Remove Slot");
            System.out.println("4. Remove Vehicle (Exit + Fee)");
            System.out.println("5. Display Slots");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter vehicle number: ");
                    ps.parkVehicle(sc.nextLine());
                    break;
                case 2:
                    ps.addSlot();
                    break;
                case 3:
                    ps.removeSlot();
                    break;
                case 4:
                    System.out.print("Enter vehicle number: ");
                    ps.removeVehicle(sc.nextLine());
                    break;
                case 5:
                    ps.display();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}