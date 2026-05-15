package dao;

import model.*;
import util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServiceRecordDao {

    public void save(ServiceRecord serviceRecord){

        try(Connection conn = DatabaseConnection.getConnection()){

            String sql = "INSERT INTO service_records(customer_id,vehicle_id,mechanic_id,problem,service_date,status,price) VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,serviceRecord.getCustomer().getId());
            ps.setInt(2,serviceRecord.getVehicle().getId());
            ps.setInt(3,serviceRecord.getMechanic().getId());
            ps.setString(4,serviceRecord.getProblemDescription());
            ps.setDate(5, java.sql.Date.valueOf(serviceRecord.getServiceDate()));
            ps.setString(6,serviceRecord.getStatus().name());
            ps.setDouble(7,serviceRecord.getTotalPrice());
            ps.executeUpdate();


        }catch (SQLException e){e.printStackTrace();}

    }

    public List<ServiceRecord> getAll(){
        ArrayList<ServiceRecord> serviceRecordsList = new ArrayList<>();
        MechanicDao mechanicDao = new MechanicDao();
        VehicleDao vehicleDao = new VehicleDao();
        CustomerDao customerDao = new CustomerDao();

        try(Connection conn = DatabaseConnection.getConnection()){

            String sql = "SELECT * FROM service_records";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                int vehicleId = rs.getInt("vehicle_id");
                Vehicle vehicle = vehicleDao.findById(vehicleId);

                int customerId = rs.getInt("customer_id");
                Customer customer = customerDao.findById(customerId);

                int mechanicId = rs.getInt("mechanic_id");
                Mechanic mechanic = mechanicDao.findById(mechanicId);

                ServiceRecord.ServiceStatus status = ServiceRecord.ServiceStatus.valueOf(rs.getString("status"));

                ServiceRecord serviceRecord = new ServiceRecord(rs.getInt("id"),
                        customer,
                        vehicle,
                        mechanic,
                        rs.getString("problem"),
                        rs.getDate("service_date").toLocalDate(),
                        status,
                        rs.getDouble("price"));

                serviceRecordsList.add(serviceRecord);
            }


        }catch(SQLException e){e.printStackTrace();}

        return serviceRecordsList;
    }

    public ServiceRecord findById(int id){
        MechanicDao mechanicDao = new MechanicDao();
        VehicleDao vehicleDao = new VehicleDao();
        CustomerDao customerDao = new CustomerDao();

        try(Connection conn = DatabaseConnection.getConnection()){
            String sql = "SELECT * FROM service_records WHERE  id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()){
                int vehicleId = rs.getInt("vehicle_id");
                Vehicle vehicle = vehicleDao.findById(vehicleId);

                int customerId = rs.getInt("customer_id");
                Customer customer = customerDao.findById(customerId);

                int mechanicId = rs.getInt("mechanic_id");
                Mechanic mechanic = mechanicDao.findById(mechanicId);

                ServiceRecord.ServiceStatus status = ServiceRecord.ServiceStatus.valueOf(rs.getString("status"));

                ServiceRecord serviceRecord = new ServiceRecord(rs.getInt("id"),
                        customer,
                        vehicle,
                        mechanic,
                        rs.getString("problem"),
                        rs.getDate("service_date").toLocalDate(),
                        status,
                        rs.getDouble("price"));
                return serviceRecord;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } return null;
    }

    public void update(ServiceRecord serviceRecord){

        try(Connection conn = DatabaseConnection.getConnection()){
            String sql = "UPDATE service_records SET customer_id = ?, vehicle_id = ?, mechanic_id = ?, problem = ?," +
                    " service_date = ?, status = ?, price = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,serviceRecord.getCustomer().getId());
            ps.setInt(2,serviceRecord.getVehicle().getId());
            ps.setInt(3,serviceRecord.getMechanic().getId());
            ps.setString(4,serviceRecord.getProblemDescription());
            ps.setDate(5, java.sql.Date.valueOf(serviceRecord.getServiceDate()));
            ps.setString(6,serviceRecord.getStatus().name());
            ps.setDouble(7,serviceRecord.getTotalPrice());
            ps.setInt(8,serviceRecord.getId());
            ps.executeUpdate();


        }catch (SQLException e){e.printStackTrace();}

    }

    public void deleteById(int id){
        try(Connection conn = DatabaseConnection.getConnection()){
            String sql = "DELETE FROM service_records WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,id);
            ps.executeUpdate();

        }catch (SQLException e){e.printStackTrace();}
    }

}
