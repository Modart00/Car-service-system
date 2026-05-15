package menu;

import model.Customer;
import model.Mechanic;
import service.GarageService;

import java.util.List;
import java.util.Scanner;

public class MechanicMenu {

    private Scanner input = new Scanner(System.in);

    public void start(GarageService garageService){

        while (true){

            System.out.println("\n===== MECHANIC MENU =====");

            System.out.println("1. Add Mechanic");
            System.out.println("2. List Mechanics");
            System.out.println("3. Find Mechanic");
            System.out.println("4. Update Mechanic");
            System.out.println("5. Delete Mechanic");
            System.out.println("0. Exit");

            System.out.print("Choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice){

                case 1:
                    System.out.print("Name: ");
                    String name = input.nextLine();
                    System.out.print("Specialization: ");
                    String specialization = input.nextLine();
                    System.out.print("Salary: ");
                    Double salary = input.nextDouble();
                    Mechanic mechanic = new Mechanic(0,name,specialization,salary);
                    garageService.addMechanic(mechanic);
                    System.out.println("Mechanic added sucsesfully");
                    break;

                case 2:
                    List<Mechanic> mechanics = garageService.mechanicInfo();

                    if (mechanics.isEmpty()) {
                        System.out.println("No mechanics found.");
                    } else {
                        for (Mechanic mechanicFor : mechanics) {
                            System.out.println(mechanicFor);
                        }
                    }
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = input.nextInt();
                    garageService.findMechanicById(id);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int updateId = input.nextInt();
                    garageService.updateMechanic(garageService.findMechanicById(updateId));
                    System.out.println("Update is sucsesfull!");
                    break;

                case 5:
                    System.out.print("ID: ");
                    int deleteId = input.nextInt();
                    garageService.deleteMechanic(deleteId);
                    System.out.println("Mechanic deleted sucsesfully!");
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
