package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemDAO {



    public void addItem(Item item) {
        String sql = "INSERT INTO item (id, name, price) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, item.getId());
            stmt.setString(2, item.getName());
            stmt.setDouble(3, item.getPrice());
            stmt.executeUpdate();

            System.out.println("Item added to DB");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Item> getAllItems() {
        List<Item> items = new ArrayList<>();
        String sql = "SELECT * FROM item";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                items.add(new Item(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }

    public void updatePrice(int id, double newPrice) {
        String sql = "UPDATE item SET price = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, newPrice);
            stmt.setInt(2, id);
            stmt.executeUpdate();

            System.out.println("Item updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void deleteItem(int id) {
        String sql = "DELETE FROM item WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

            System.out.println("Item deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void AddNewColumn(){};
}
