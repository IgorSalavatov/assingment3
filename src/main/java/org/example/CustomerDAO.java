package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {


    public void createTable() {
        String sql = """
        CREATE TABLE IF NOT EXISTS customer (
            id INT PRIMARY KEY,
            name VARCHAR(100),
            email VARCHAR(100),
            city VARCHAR(50)
        )
    """;

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement()) {

            st.execute(sql);
            System.out.println("TABLE customer created or already exists");

        } catch (Exception e) {
            System.out.println("ERROR creating table");
            e.printStackTrace();
        }
    }


    public void addCustomer(Customer cst) {
        String sql =
                "INSERT INTO customer (id, name, email, city) VALUES (?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, cst.getId());
            ps.setString(2, cst.getName());
            ps.setString(3, cst.getEmail());
            ps.setString(4, cst.getCity());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public List<Customer> getAllCustomers() {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customer";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Customer(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("city")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    public void updateCity(String oldCity, String newCity) {
        String sql = "UPDATE customer SET city = ? WHERE city = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, newCity);
            ps.setString(2, oldCity);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void updateCityById(int id, String newCity) {
        String sql = "UPDATE customer SET city = ? WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, newCity);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteCustomer(int id) {
        String sql = "DELETE FROM customer WHERE id = ?";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
