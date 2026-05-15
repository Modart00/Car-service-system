package menu;

import model.Customer;
import model.Vehicle;
import service.GarageService;

import java.util.List;
import java.util.Scanner;

public class VehicleMenu {

    private Scanner input = new Scanner(System.in);

    public void start(GarageService garageService){

        while (true){

            System.out.println("\n===== VEHICLE MENU =====");

            System.out.println("1. Add Vehicle");
            System.out.println("2. List Vehicles");
            System.out.println("3. Find Vehicle");
            System.out.println("4. Update Vehicle");
            System.out.println("5. Delete Vehicle");
            System.out.println("0. Exit");

            System.out.print("Choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice){

                case 1:
                    System.out.print("Plate: ");
                    String plate = input.nextLine();

                    System.out.print("Brand: ");
                    String brand = input.nextLine();

                    System.out.print("Model: ");
                    String model = input.nextLine();

                    System.out.print("Year: ");
                    int year = input.nextInt();

                    List<Customer> customers = garageService.customerInfo();

                    if (customers.isEmpty()) {
                        System.out.println("No customers found. Add customer first.");
                        break;
                    }

                    for (Customer customer : customers) {
                        System.out.println(customer);
                    }

                    System.out.print("Owner ID: ");
                    int ownerId = input.nextInt();

                    Customer owner = garageService.findCustomerById(ownerId);

                    if (owner == null) {
                        System.out.println("Customer not found!");
                        break;
                    }

                    Vehicle vehicle = new Vehicle(0, plate, brand, model, year, owner);
                    garageService.addVehicle(vehicle);

                    System.out.println("Vehicle added successfully!");
                    break;

                case 2:
                    List<Vehicle> vehicles = garageService.vehicleInfo();

                    if (vehicles.isEmpty()) {
                        System.out.println("No vehicles found.");
                    } else {
                        for (Vehicle vehicleFor : vehicles) {
                            System.out.println(vehicleFor);
                        }
                    }
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = input.nextInt();
                    garageService.findVehicleById(id);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int updateId = input.nextInt();
                    garageService.updateVehicle(garageService.findVehicleById(updateId));
                    System.out.println("Update is sucsesfull!");
                    break;

                case 5:
                    System.out.print("ID: ");
                    int deleteId = input.nextInt();
                    garageService.deleteVehicle(deleteId);
                    System.out.println("Vehicle deleted successfully!");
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
