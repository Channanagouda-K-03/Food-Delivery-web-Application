package com.fdap.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.fdap.util.DB_Connections;

public class TrendingMenusImpl {
    private Connection conn;

    public TrendingMenusImpl(Connection conn) {
        this.conn = DB_Connections.getConnection();
    }

    /**
     * Marks a menu item as trending by setting is_trending = true
     */
    public void addToTrending(int menuId) throws SQLException {
        String sql = "UPDATE TrendingMenu SET is_trending = TRUE WHERE menu_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, menuId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Menu item " + menuId + " marked as trending.");
            } else {
                System.out.println("⚠️ Menu item not found with id " + menuId);
            }
        }
    }

    /**
     * Removes a menu item from trending by setting is_trending = false
     */
    public void removeFromTrending(int menuId) throws SQLException {
        String sql = "UPDATE TrendingMenu SET is_trending = FALSE WHERE menu_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, menuId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Menu item " + menuId + " removed from trending.");
            } else {
                System.out.println("⚠️ Menu item not found with id " + menuId);
            }
        }
    }
}
