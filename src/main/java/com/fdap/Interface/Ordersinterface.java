package com.fdap.Interface;

import java.sql.SQLException;
import java.util.List;

import com.fdap.model.Orders;

public interface Ordersinterface {
	List<Orders> getAllOrders();

	Orders getOrders(int ordersID);

	int addOrders(Orders orders);

	void updateOrders(Orders orders);

	void deleteOrders(int ordersID);

	int insertOrder(Orders order) throws SQLException;

	void updateOrderStatus(int orderId, String status) throws SQLException;

	void updatePaymentStatus(int orderId, String paymentStatus) throws SQLException;

	Orders getOrderById(int orderId) throws SQLException;
}
