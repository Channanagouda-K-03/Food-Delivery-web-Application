package com.fdap.model;

import java.sql.Timestamp;

public class Delivery {
    private int deliveryId;
    private int orderId;
    private String currentLocation;
    private String eta;
    private String deliveryStatus; // e.g., OUT_FOR_DELIVERY, DELIVERED
    private Timestamp updatedAt;

    // Constructors
    public Delivery() {}
    public Delivery(int orderId, String deliveryStatus, String eta) {
        this.orderId = orderId;
        this.deliveryStatus = deliveryStatus;
        this.eta = eta;
    }
	public Delivery(int deliveryId, int orderId, String currentLocation, String eta, String deliveryStatus,
			Timestamp updatedAt) {
		super();
		this.deliveryId = deliveryId;
		this.orderId = orderId;
		this.currentLocation = currentLocation;
		this.eta = eta;
		this.deliveryStatus = deliveryStatus;
		this.updatedAt = updatedAt;
	}
	public int getDeliveryId() {
		return deliveryId;
	}
	public void setDeliveryId(int deliveryId) {
		this.deliveryId = deliveryId;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public String getCurrentLocation() {
		return currentLocation;
	}
	public void setCurrentLocation(String currentLocation) {
		this.currentLocation = currentLocation;
	}
	public String getEta() {
		return eta;
	}
	public void setEta(String eta) {
		this.eta = eta;
	}
	public String getDeliveryStatus() {
		return deliveryStatus;
	}
	public void setDeliveryStatus(String deliveryStatus) {
		this.deliveryStatus = deliveryStatus;
	}
	public Timestamp getUpdatedAt() {
		return updatedAt;
	}
	public void setUpdatedAt(Timestamp updatedAt) {
		this.updatedAt = updatedAt;
	}
	@Override
	public String toString() {
		return "Delivery [deliveryId=" + deliveryId + ", orderId=" + orderId + ", currentLocation=" + currentLocation
				+ ", eta=" + eta + ", deliveryStatus=" + deliveryStatus + ", updatedAt=" + updatedAt + "]";
	}

    
}

