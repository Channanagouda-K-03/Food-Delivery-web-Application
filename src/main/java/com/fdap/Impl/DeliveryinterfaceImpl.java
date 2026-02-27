package com.fdap.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.fdap.Interface.Deliveryinterface;
import com.fdap.model.Delivery;
import com.fdap.util.DB_Connections;

public class DeliveryinterfaceImpl implements Deliveryinterface {
	private Connection conn;

	public DeliveryinterfaceImpl() {
		this.conn = DB_Connections.getConnection();
	}

	public void createDeliveryTracking(int orderId, String eta) throws SQLException {
		String sql = "INSERT INTO delivery(order_id, eta, delivery_status) VALUES(?,?,?)";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, orderId);
			ps.setString(2, eta);
			ps.setString(3, "WAITING");
			ps.executeUpdate();
		}
	}

	public void updateDeliveryStatus(int orderId, String status, String location, String eta) throws SQLException {
		String sql = "UPDATE delivery SET delivery_status = ?, current_location = ?, eta = ? WHERE order_id = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setString(1, status);
			ps.setString(2, location);
			ps.setString(3, eta);
			ps.setInt(4, orderId);
			ps.executeUpdate();
		}
	}

	public Delivery getDeliveryInfo(int orderId) throws SQLException {
		String sql = "SELECT * FROM delivery WHERE order_id = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, orderId);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				Delivery d = new Delivery();
				d.setDeliveryId(rs.getInt("delivery_id"));
				d.setOrderId(rs.getInt("order_id"));
				d.setCurrentLocation(rs.getString("current_location"));
				d.setEta(rs.getString("eta"));
				d.setDeliveryStatus(rs.getString("delivery_status"));
				d.setUpdatedAt(rs.getTimestamp("updated_at"));
				return d;
			}
		}
		return null;
	}
}
