package model;

import java.time.LocalDate;
import java.util.Date;

public class ServiceRecord {
    private int id;
    private Customer customer;
    private Vehicle vehicle;
    private Mechanic mechanic;
    private String problemDescription;
    private LocalDate serviceDate;
    private ServiceStatus status;
    private double totalPrice;

    public ServiceRecord(int id, Customer customer,Vehicle vehicle, Mechanic mechanic, String problemDescription, LocalDate serviceDate, ServiceStatus status, double totalPrice) {
        this.id = id;
        this.customer = customer;
        this.vehicle = vehicle;
        this.mechanic = mechanic;
        this.problemDescription = problemDescription;
        this.serviceDate = serviceDate;
        this.status = status;
        this.totalPrice = totalPrice;
    }

    public enum ServiceStatus {

        PENDING,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public Mechanic getMechanic() {
        return mechanic;
    }

    public void setMechanic(Mechanic mechanic) {
        this.mechanic = mechanic;
    }

    public String getProblemDescription() {
        return problemDescription;
    }

    public void setProblemDescription(String problemDescription) {
        this.problemDescription = problemDescription;
    }

    public LocalDate getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(LocalDate serviceDate) {
        this.serviceDate = serviceDate;
    }

    public ServiceStatus getStatus() {
        return status;
    }

    public void setStatus(ServiceStatus status) {
        this.status = status;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    @Override
    public String toString() {
        String customerName = customer != null ? customer.getName() : "No Customer";
        String vehiclePlate = vehicle != null ? vehicle.getPlate() : "No Vehicle";
        String mechanicName = mechanic != null ? mechanic.getName() : "No Mechanic";

        return "\nService Record Information" +
                "\n----------------------" +
                "\nID: " + id +
                "\nCustomer: " + customerName +
                "\nVehicle Plate: " + vehiclePlate +
                "\nMechanic: " + mechanicName +
                "\nProblem: " + problemDescription +
                "\nService Date: " + serviceDate +
                "\nStatus: " + status +
                "\nTotal Price: " + totalPrice;
    }
}
