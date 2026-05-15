package model;
public class Vehicle {
    private int id;
    private String plate;
    private String brand;
    private String model;
    private int year;
    private Customer owner;

    public Vehicle(int id, String plate, String brand, String model, int year, Customer owner) {
        this.id = id;
        this.plate = plate;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.owner = owner;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public Customer getOwner() {
        return owner;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {

        String ownerName = owner != null ? owner.getName() : "No Owner";

        return "\nVehicle Information" +
                "\n----------------------" +
                "\nID: " + id +
                "\nPlate: " + plate +
                "\nBrand: " + brand +
                "\nModel: " + model +
                "\nYear: " + year +
                "\nOwner: " + ownerName;
    }

}
