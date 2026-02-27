package com.fdap.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fdap.Interface.Paymentinterface;
import com.fdap.model.Payment;
import com.fdap.util.DB_Connections;

public class PaymentinterfaceImpl implements Paymentinterface {
    private Connection conn;

    public PaymentinterfaceImpl(Connection conn) {
        this.conn = DB_Connections.getConnection();
    }

    public void insertPayment(Payment payment) throws SQLException {
        String sql = "INSERT INTO payments(order_id, status, totalAmount, payment_method, txn_reference) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, payment.getOrderId());
            ps.setString(2, payment.getStatus());
            ps.setDouble(3, payment.getAmount());
            ps.setString(4, payment.getPaymentMethod());
            ps.setString(5, payment.getTxnReference());
            ps.executeUpdate();
        }
    }

    public void updatePaymentStatus(int orderID, String status) throws SQLException {
        String sql = "UPDATE payments SET status=? WHERE order_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, orderID);
            ps.executeUpdate();
        }
    }
    public void updatePaymentStatus(int orderID, String status, String method) {
        String sql = "UPDATE orders SET payment_status=?, payment_method=? WHERE orderID=?";
        try (Connection conn = DB_Connections.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setString(2, method);
            ps.setInt(3, orderID);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public List<Payment> getPaymentsCollectedByDeliveryBoy(int deliveryBoyId) throws SQLException {
        List<Payment> payments = new ArrayList<>();
        String sql = """
            SELECT p.payment_id, p.order_id, p.status, p.amount, p.payment_method, p.txn_reference, p.created_at
            FROM payments p
            JOIN orders o ON p.order_id = o.orderID
            WHERE o.deliveryBoyID = ?
        """;

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, deliveryBoyId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Payment payment = new Payment();
                    payment.setPaymentId(rs.getInt("payment_id"));
                    payment.setOrderId(rs.getInt("order_id"));
                    payment.setStatus(rs.getString("status"));
                    payment.setAmount(rs.getDouble("amount"));
                    payment.setPaymentMethod(rs.getString("payment_method"));
                    payment.setTxnReference(rs.getString("txn_reference"));
                    payment.setCreatedAt(rs.getTimestamp("created_at"));
                    payments.add(payment);
                }
            }
        }
        return payments;
    }



	@Override
	public Payment getPaymentByOrderId(int orderId) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	public List<Payment> getPaymentsCollectedBy(int deliveryBoyId) throws SQLException{
		// TODO Auto-generated method stub
		return null;
	}
}
