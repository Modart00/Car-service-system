package dao;

import model.Mechanic;
import util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MechanicDao {

    public void save(Mechanic mechanic){

        try(Connection conn = DatabaseConnection.getConnection()){

            String sql = "INSERT INTO mechanics(name,specialization,salary) VALUES(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, mechanic.getName());
            ps.setString(2, mechanic.getSpecialization());
            ps.setDouble(3, mechanic.getSalary());
            ps.executeUpdate();

        }catch (SQLException e){
            e.printStackTrace();
        }

    }
    public List<Mechanic> getAll() {

        List<Mechanic> mechanicList = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "SELECT * FROM mechanics";

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Mechanic mechanic = new Mechanic(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialization"),
                        rs.getDouble("salary"));
                mechanicList.add(mechanic);
            }

        } catch (SQLException e) {e.printStackTrace();}
        return mechanicList;
    }

    public Mechanic findById(int id){
        try(Connection conn = DatabaseConnection.getConnection()){
            String sql = "SELECT * FROM mechanics WHERE  id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                Mechanic mechanic = new Mechanic(rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialization"),
                        rs.getDouble("salary"));
                return mechanic;
            }


        } catch (SQLException e) {
            e.printStackTrace();
        } return null;
    }

    public void update(Mechanic mechanic){
        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "UPDATE mechanics SET name = ?,specialization = ?,salary = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, mechanic.getName());
            ps.setString(2, mechanic.getSpecialization());
            ps.setDouble(3, mechanic.getSalary());
            ps.setInt(4, mechanic.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteById(int id){

        try(Connection conn = DatabaseConnection.getConnection()){
            String sql = "DELETE FROM mechanics WHERE id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,id);
            ps.executeUpdate();

        }catch (SQLException e){e.printStackTrace();}

    }

}
