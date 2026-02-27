package com.fdap.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fdap.model.Menu;
import com.fdap.util.DB_Connections;

public class FavoritesDAOImpl {

    public boolean addFavorite(int userID, int menuID) {
        String sql = "INSERT IGNORE INTO favorites (userID, menuID) VALUES (?, ?)"; 
        // 'IGNORE' skips duplicate errors
        try (Connection conn = DB_Connections.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
             
            ps.setInt(1, userID);
            ps.setInt(2, menuID);
            
            int rows = ps.executeUpdate();
            return rows > 0; // true if inserted
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public List<Menu> getUserFavorites(int userID) {
        List<Menu> favorites = new ArrayList<>();
        String sql = "SELECT m.menuID, m.itemName, m.price, m.description, m.imagePath " +
                     "FROM favorites f JOIN menu m ON f.menuID = m.menuID " +
                     "WHERE f.userID = ? ORDER BY f.created_at DESC";
        try (Connection conn = DB_Connections.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Menu menu = new Menu();
                    menu.setMenuID(rs.getInt("menuID"));
                    menu.setItemName(rs.getString("itemName"));
                    menu.setPrice(rs.getInt("price"));
                    menu.setDescription(rs.getString("description"));
                    menu.setImagePath(rs.getString("imagePath"));
                    favorites.add(menu);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return favorites;
    }

}
