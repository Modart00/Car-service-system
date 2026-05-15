package menu;

import service.GarageService;

import java.util.Scanner;

public class MainMenu {

    private Scanner input = new Scanner(System.in);

    public void start(GarageService garageService){

        CustomerMenu customerMenu =
                new CustomerMenu();

        VehicleMenu vehicleMenu =
                new VehicleMenu();

        MechanicMenu mechanicMenu =
                new MechanicMenu();

        ServiceRecordMenu serviceRecordMenu =
                new ServiceRecordMenu();

        while (true){

            System.out.println("\n===== CAR SERVICE SYSTEM =====");

            System.out.println("1. Customer Operations");
            System.out.println("2. Vehicle Operations");
            System.out.println("3. Mechanic Operations");
            System.out.println("4. Service Record Operations");
            System.out.println("0. Exit");

            System.out.print("Choice: ");
            int choice = input.nextInt();

            switch (choice){

                case 1:
                    customerMenu.start(
                            garageService
                    );
                    break;

                case 2:
                    vehicleMenu.start(
                            garageService
                    );
                    break;

                case 3:
                    mechanicMenu.start(
                            garageService
                    );
                    break;

                case 4:
                    serviceRecordMenu.start(
                            garageService
                    );
                    break;

                case 0:
                    System.out.println(
                            "System closed."
                    );
                    return;

                default:
                    System.out.println(
                            "Invalid choice!"
                    );
            }
        }
    }
}