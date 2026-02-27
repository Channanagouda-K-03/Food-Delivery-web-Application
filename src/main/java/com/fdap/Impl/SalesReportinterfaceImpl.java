package com.fdap.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fdap.Interface.SalesReportinterface;
import com.fdap.model.SalesRecord;
import com.fdap.util.DB_Connections;

public class SalesReportinterfaceImpl implements SalesReportinterface {

    @Override
    public List<SalesRecord> getDailySalesReport() throws SQLException {
        List<SalesRecord> records = new ArrayList<>();
        String sql = "SELECT DATE(orderDate) AS order_date, COUNT(*) AS total_orders, SUM(total_amount) AS total_sales "
                   + "FROM orders "
                   + "GROUP BY DATE(orderDate) "
                   + "ORDER BY order_date DESC";

        try (Connection conn = DB_Connections.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                SalesRecord record = new SalesRecord();
                record.setDate(rs.getDate("order_date"));
                record.setTotalOrders(rs.getInt("total_orders"));
                record.setTotalSales(rs.getDouble("total_sales"));
                records.add(record);
            }
        }
        return records;
    }
    
//    public List<SalesRecord> getSalesReport() {
//        List<SalesRecord> list = new ArrayList<>();
//        String sql = "SELECT o.orderID, p.amount, p.payment_method, p.status AS payment_status, o.created_at " +
//                     "FROM orders o JOIN payments p ON o.orderID = p.order_id " +
//                     "ORDER BY o.created_at DESC";
//        try (Connection conn = DB_Connections.getConnection();
//             PreparedStatement ps = conn.prepareStatement(sql)) {
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                SalesRecord s = new SalesRecord();
//                s.setOrderID(rs.getInt("orderID"));
//                s.setAmount(rs.getDouble("amount"));
//                s.setPaymentMethod(rs.getString("payment_method"));
//                s.setPaymentStatus(rs.getString("payment_status"));
//                s.setCreatedAt(rs.getString("created_at"));
//                list.add(s);
//            }
//        } catch (SQLException e) { e.printStackTrace(); }
//        return list;
//    }
}






