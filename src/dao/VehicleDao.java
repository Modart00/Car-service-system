package dao;
import model.Customer;
import model.Mechanic;
import model.Vehicle;
import util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehicleDao {

    public void save(Vehicle vehicle){

        try(Connection conn = DatabaseConnection.getConnection()){
            String sql = "INSERT INTO vehicles(plate,brand,model,production_year,customer_id) VALUES(?,?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, vehicle.getPlate());
            ps.setString(2, vehicle.getBrand());
            ps.setString(3, vehicle.getModel());
            ps.setInt(4,vehicle.getYear());
            ps.setInt(5,vehicle.getOwner().getId());
            ps.executeUpdate();

        }catch (SQLException e){e.printStackTrace();}

    }

    public List<Vehicle> getAll() {

        List<Vehicle> vehicleList = new ArrayList<>();

        CustomerDao customerDao = new CustomerDao();

        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "SELECT * FROM vehicles";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                int customerId = rs.getInt("customer_id");
                Customer owner = customerDao.findById(customerId);

                Vehicle vehicle= new Vehicle(rs.getInt("id"),
                        rs.getString("plate"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("production_year"),
                        owner);
                vehicleList.add(vehicle);
            }

        } catch (SQLException e) {e.printStackTrace();}
        return vehicleList;
    }

    public Vehicle findById(int id){

        CustomerDao customerDao = new CustomerDao();

        try(Connection conn = DatabaseConnection.getConnection()){
            String sql = "SELECT * FROM vehicles WHERE  id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                int customerId = rs.getInt("customer_id");
                Customer owner = customerDao.findById(customerId);

                Vehicle vehicle = new Vehicle(rs.getInt("id"),
                        rs.getString("plate"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("production_year"),
                        owner);

                return vehicle;
            }


        } catch (SQLException e) {
            e.printStackTrace();
        } return null;
    }

    public void update(Vehicle vehicle){

        try(Connection conn = DatabaseConnection.getConnection()){

            String sql = "UPDATE vehicles SET plate = ?, brand = ?, model = ?, production_year = ?, customer_id = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, vehicle.getPlate());
            ps.setString(2, vehicle.getBrand());
            ps.setString(3, vehicle.getModel());
            ps.setInt(4, vehicle.getYear());
            ps.setInt(5, vehicle.getOwner().getId());
            ps.setInt(6, vehicle.getId());

            ps.executeUpdate();

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void deleteById(int id){

        try(Connection conn = DatabaseConnection.getConnection()){
            String sql = "DELETE FROM vehicles WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,id);
            ps.executeUpdate();

        }catch (SQLException e){e.printStackTrace();}
    }


}
