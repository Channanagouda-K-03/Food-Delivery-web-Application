package com.fdap.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fdap.model.OrderDelivery;
import com.fdap.model.Payment;
import com.fdap.util.DB_Connections;

public class OrderDeliveryImpl {
    private Connection conn;

    public OrderDeliveryImpl(Connection conn) {
        this.conn = conn;
    }

    // 1️⃣ Add a new delivery record
    public void addDelivery(OrderDelivery delivery) throws SQLException {
        String sql = "INSERT INTO delivery (order_id, customerID, restaurantID, eta, delivery_agent_id, updated_at, delivery_status, deliveryAddress) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, delivery.getOrder_id());
            ps.setInt(2, delivery.getCustomerID());
            ps.setInt(3, delivery.getRestaurantID());
            ps.setString(4, delivery.getEta());
            ps.setInt(5, delivery.getDelivery_agent_id());
            ps.setTimestamp(6, delivery.getUpdated_at());
            ps.setString(7, delivery.getDelivery_status());
            ps.setString(8, delivery.getDeliveryAddress());
            ps.executeUpdate();
        }
    }

    // 2️⃣ Get delivery by ID
    public OrderDelivery getDeliveryById(int deliveryId) throws SQLException {
        String sql = "SELECT * FROM delivery WHERE delivery_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, deliveryId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapDelivery(rs);
            }
        }
        return null;
    }

    // 3️⃣ Get all deliveries assigned to a delivery agent
    public List<OrderDelivery> getDeliveriesByAgent(int agentId) throws SQLException {
        List<OrderDelivery> list = new ArrayList<>();
        String sql = "SELECT * FROM delivery WHERE delivery_agent_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, agentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapDelivery(rs));
            }
        }
        return list;
    }

    // 4️⃣ Update delivery status
    public void updateDeliveryStatus(int deliveryId, String status) throws SQLException {
        String sql = "UPDATE delivery SET delivery_status=?, updated_at=NOW() WHERE delivery_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, deliveryId);
            ps.executeUpdate();
        }
    }

    // 5️⃣ Delete delivery by ID
    public void deleteDelivery(int deliveryId) throws SQLException {
        String sql = "DELETE FROM delivery WHERE delivery_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, deliveryId);
            ps.executeUpdate();
        }
    }
    
    public void confirmDelivery(int orderId, int deliveryAgentId) throws SQLException {
        String sql = "UPDATE delivery SET delivery_status = 'Delivered', updated_at = NOW() " +
                     "WHERE order_id = ? AND delivery_agent_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ps.setInt(2, deliveryAgentId);
            int rowsUpdated = ps.executeUpdate();
            if (rowsUpdated == 0) {
                throw new SQLException("No delivery found with order_id=" + orderId + " and delivery_agent_id=" + deliveryAgentId);
            }
        }
    }

    
    public List<Payment> getPaymentsCollectedByDeliveryBoy(int deliveryAgentId) {
        List<Payment> payments = new ArrayList<>();
        String sql = "SELECT p.payment_id, p.order_id, p.totalAmount, p.status, p.created_at " +
                     "FROM payments p " +
                     "JOIN delivery od ON p.order_id = od.order_id " +
                     "WHERE od.delivery_agent_id = ? AND p.status = 'collected'";

        try (Connection conn = DB_Connections.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, deliveryAgentId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Payment payment = new Payment();
                    payment.setPaymentId(rs.getInt("payment_id"));
                    payment.setOrderId(rs.getInt("order_id"));
                    payment.setAmount(rs.getDouble("amount"));
                    payment.setStatus(rs.getString("status"));
                    payment.setCreatedAt(rs.getTimestamp("created_at"));
                    payments.add(payment);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return payments;
    }


    // 🔄 Helper to map ResultSet to OrderDelivery object
    private OrderDelivery mapDelivery(ResultSet rs) throws SQLException {
        OrderDelivery o = new OrderDelivery();
        o.setDelivery_id(rs.getInt("delivery_id"));
        o.setOrder_id(rs.getInt("order_id"));
        o.setCustomerID(rs.getInt("customerID"));
        o.setRestaurantID(rs.getInt("restaurantID"));
        o.setEta(rs.getString("eta"));
        o.setDelivery_agent_id(rs.getInt("delivery_agent_id"));
        o.setUpdated_at(rs.getTimestamp("updated_at"));
        o.setDelivery_status(rs.getString("delivery_status"));
        o.setDeliveryAddress(rs.getString("deliveryAddress"));
        o.setTotalAmount(rs.getDouble("totalAmount"));
        return o;
    }
}
