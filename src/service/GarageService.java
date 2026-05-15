package service;

import dao.*;
import model.*;
import util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class GarageService {

    CustomerDao customerDao = new CustomerDao();
    VehicleDao vehicleDao = new VehicleDao();
    MechanicDao mechanicDao = new MechanicDao();
    ServiceRecordDao serviceRecordDao = new ServiceRecordDao();


    public void addCustomer(Customer customer){
        customerDao.save(customer);
    }

    public void addMechanic(Mechanic mechanic){
        mechanicDao.save(mechanic);
    }

    public void addVehicle(Vehicle vehicle){
        vehicleDao.save(vehicle);
    }

    public void addServiceRecord(ServiceRecord serviceRecord){
        serviceRecordDao.save(serviceRecord);
    }

    public List<Customer> customerInfo(){
        return customerDao.getAll();
    }

    public List<Vehicle> vehicleInfo(){
        return vehicleDao.getAll();
    }

    public List<Mechanic> mechanicInfo(){
        return mechanicDao.getAll();
    }

    public List<ServiceRecord> serviceRecordsInfo(){
        return serviceRecordDao.getAll();
    }

    public Mechanic findMechanicById(int id){
        return mechanicDao.findById(id);
    }

    public Vehicle findVehicleById(int id){
        return vehicleDao.findById(id);
    }

    public Customer findCustomerById(int id){
        return customerDao.findById(id);
    }

    public ServiceRecord findserviceRecordById(int id){
        return serviceRecordDao.findById(id);
    }

    public void updateCustomer(Customer customer){
        customerDao.update(customer);
    }

    public void updateVehicle(Vehicle vehicle){
        vehicleDao.update(vehicle);
    }

    public void updateMechanic(Mechanic mechanic){
        mechanicDao.update(mechanic);
    }

    public void updateServiceRecord(ServiceRecord serviceRecord){
        serviceRecordDao.update(serviceRecord);
    }

    public void deleteCustomer(int id){
        customerDao.deleteById(id);
    }

    public void deleteVehicle(int id){
        vehicleDao.deleteById(id);
    }

    public void deleteMechanic(int id){
        mechanicDao.deleteById(id);
    }

    public void deleteServiceRecord(int id){
        serviceRecordDao.deleteById(id);
    }

    public double getTotalCostByVehicle(int vehicleId){

        double totalCost = 0;

        try(Connection conn = DatabaseConnection.getConnection()){
            String sql = "SELECT * FROM service_records WHERE vehicle_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, vehicleId);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                totalCost += rs.getDouble("price");
            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return totalCost;
    }

}
