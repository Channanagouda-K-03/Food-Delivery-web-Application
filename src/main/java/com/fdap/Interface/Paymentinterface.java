package com.fdap.Interface;

import java.sql.SQLException;

import com.fdap.model.Payment;

public interface Paymentinterface {
	void insertPayment(Payment payment) throws SQLException;

	void updatePaymentStatus(int orderId, String status) throws SQLException;

	Payment getPaymentByOrderId(int orderId) throws SQLException;
}
