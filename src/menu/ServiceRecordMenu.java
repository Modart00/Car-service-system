package menu;

import model.Customer;
import model.ServiceRecord;
import service.GarageService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class ServiceRecordMenu {

    private Scanner input = new Scanner(System.in);

    public void start(GarageService garageService) {

        while (true) {

            System.out.println("\n===== SERVICE RECORD MENU =====");

            System.out.println("1. Add Record");
            System.out.println("2. List Records");
            System.out.println("3. Find Record");
            System.out.println("4. Update Record");
            System.out.println("5. Delete Record");
            System.out.println("0. Exit");

            System.out.print("Choice: ");
            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Customer ID: ");
                    int customerId = input.nextInt();
                    System.out.print("Vehicle ID: ");
                    int vehicleId = input.nextInt();
                    System.out.print("Mechanic ID: ");
                    int mechanicId = input.nextInt();
                    input.nextLine();
                    System.out.print("Problem: ");
                    String problem = input.nextLine();
                    System.out.print("Service Date(yyyy-MM-dd): ");
                    String dateInput = input.next();
                    LocalDate serviceDate = LocalDate.parse(dateInput);
                    input.nextLine();
                    ServiceRecord.ServiceStatus status = null;
                    while (status == null) {
                        try {
                            System.out.print("Status (PENDING, IN_PROGRESS, COMPLETED, CANCELLED): ");
                            String statusInput = input.nextLine().trim().toUpperCase();

                            status = ServiceRecord.ServiceStatus.valueOf(statusInput);

                        } catch (IllegalArgumentException e) {

                            System.out.println("Invalid status! Example: PENDING");
                        }
                    }
                    System.out.print("Total Price: ");
                    double price = input.nextDouble();
                    ServiceRecord serviceRecord = new ServiceRecord(0,garageService.findCustomerById(customerId),
                            garageService.findVehicleById(vehicleId),garageService.findMechanicById(mechanicId),
                            problem,serviceDate,status,price);
                    garageService.addServiceRecord(serviceRecord);
                    System.out.println("Record added sucsesfully!");
                    break;

                case 2:
                    List<ServiceRecord> records = garageService.serviceRecordsInfo();

                    if (records.isEmpty()) {
                        System.out.println("No records found.");
                    } else {
                        for (ServiceRecord recordFor : records) {
                            System.out.println(recordFor);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Record ID: ");
                    int id = input.nextInt();
                    garageService.findserviceRecordById(id);
                    break;

                case 4:
                    System.out.print("Record ID: ");
                    int updateId = input.nextInt();
                    garageService.updateServiceRecord(garageService.findserviceRecordById(updateId));
                    System.out.println("Update sucsesfull!");
                    break;

                case 5:
                    System.out.print("Record ID: ");
                    int deleteId = input.nextInt();
                    garageService.deleteServiceRecord(deleteId);
                    System.out.println("Record deleted sucsesfully!");
                    break;

                case 0:
                    System.out.println("System closed.");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }

        }
    }
}