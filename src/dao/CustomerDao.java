package dao;

import model.Customer;
import util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerDao {

    public void save(Customer customer){

        try(Connection conn = DatabaseConnection.getConnection()){

            String sql = "INSERT INTO customers(name,phone,email) VALUES(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,customer.getName());
            ps.setString(2, customer.getPhoneNumber());
            ps.setString(3, customer.getEmail());
            ps.executeUpdate();

        }catch (SQLException e){
            e.printStackTrace();
        }

    }
    public List<Customer> getAll() {

        List<Customer> customerList = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "SELECT * FROM customers";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Customer customer = new Customer(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email"));
                customerList.add(customer);
            }

        } catch (SQLException e) {e.printStackTrace();}
        return customerList;
    }

    public Customer findById(int id){
        try(Connection conn = DatabaseConnection.getConnection()){
            String sql = "SELECT * FROM customers WHERE  id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                Customer customer = new Customer(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email"));
                return customer;
            }


        } catch (SQLException e) {
            e.printStackTrace();
        } return null;
    }

    public void update(Customer customer){
        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "UPDATE customers SET name = ?,phone = ?,email = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, customer.getName());
            ps.setString(2, customer.getPhoneNumber());
            ps.setString(3, customer.getEmail());
            ps.setInt(4,customer.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteById(int id){

        try(Connection conn = DatabaseConnection.getConnection()){
            String sql = "DELETE FROM customers WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,id);
            ps.executeUpdate();

        }catch (SQLException e){e.printStackTrace();}

    }

}
