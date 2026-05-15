package menu;

import model.Customer;
import model.Mechanic;
import service.GarageService;

import java.util.List;
import java.util.Scanner;

public class CustomerMenu {

    private Scanner input = new Scanner(System.in);

    public void start(GarageService garageService){

        while (true){

            System.out.println("\n===== CUSTOMER MENU =====");

            System.out.println("1. Add Customer");
            System.out.println("2. List Customers");
            System.out.println("3. Find Customer");
            System.out.println("4. Update Customer");
            System.out.println("5. Delete Customer");
            System.out.println("0. Exit");

            System.out.print("Choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice){

                case 1:
                    System.out.print("Name: ");
                    String name = input.nextLine();
                    System.out.print("Phone: ");
                    String phone = input.nextLine();
                    System.out.print("Email: ");
                    String email = input.nextLine();
                    Customer customer = new Customer(0,name,phone,email);
                    garageService.addCustomer(customer);
                    System.out.println("Customer added sucsessfully!");
                    break;

                case 2:
                    List<Customer> customers = garageService.customerInfo();

                    if (customers.isEmpty()) {
                        System.out.println("No customers found.");
                    } else {
                        for (Customer customerFor : customers) {
                            System.out.println(customerFor);
                        }
                    }
                    break;

                case 3:
                    System.out.print("ID: ");
                    int id = input.nextInt();
                    garageService.findCustomerById(id);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int updateId = input.nextInt();
                    garageService.updateCustomer(garageService.findCustomerById(updateId));
                    System.out.println("Update is sucsesfull!");
                    break;

                case 5:
                    System.out.print("ID: ");
                    int deleteId = input.nextInt();
                    garageService.deleteCustomer(deleteId);
                    System.out.println("Customer deleted sucsesfully!");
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
