package com.fdap.Interface;

import java.sql.SQLException;

import com.fdap.model.Delivery;

public interface Deliveryinterface {
	void createDeliveryTracking(int orderId, String eta) throws SQLException;

	void updateDeliveryStatus(int orderId, String status, String location, String eta) throws SQLException;

	Delivery getDeliveryInfo(int orderId) throws SQLException;
}
