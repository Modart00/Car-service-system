package model;

public class Mechanic {
    private int id;
    private String name;
    private String specialization;
    private double salary;

    public Mechanic(int id, String name, String specialization, double salary) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "\nMechanic Information" +
                "\n----------------------" +
                "\nID: " + id +
                "\nName: " + name +
                "\nSpecialization: " + specialization +
                "\nSalary: " + salary;
    }

}
