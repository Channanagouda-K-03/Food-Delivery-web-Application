package com.fdap.model;

import java.sql.Timestamp;

public class Orders {
	private int orderID;
	private int restaurantID;
	private int userID;
	private Timestamp orderDate;
	private double totalAmount;
	private String status;
	private String paymentMode;
	private String paymentStatus;
    private Timestamp createdAt;
    private Timestamp updatedAt;
	
	public Orders() {
		
	}
	
	
	public Orders(int userID, int restaurantID, double totalAmount, String status) {
	    this.userID = userID;
	    this.restaurantID = restaurantID;
	    this.totalAmount = totalAmount;
	    this.status = status;
	}

	public Orders(int userId,int restaurantID,double totalAmount, String status,String paymentStatus) {
        this.userID = userId;
        this.restaurantID=restaurantID;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentStatus=paymentStatus;
    }

	public Orders(int orderID, int restaurantID, int userID, Timestamp orderDate, double totalAmount, String status,
			String paymentMode, String paymentStatus, Timestamp createdAt, Timestamp updatedAt) {
		super();
		this.orderID = orderID;
		this.restaurantID = restaurantID;
		this.userID = userID;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMode = paymentMode;
		this.paymentStatus = paymentStatus;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}


	public Orders(int orderID, int restaurantID, int userID, Timestamp orderDate, double totalAmount, String status,
			String paymentMode) {
		super();
		this.orderID = orderID;
		this.restaurantID = restaurantID;
		this.userID = userID;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMode = paymentMode;
	}

	public Orders(int orderID, int amount, String status, String paymentMode) {
		super();
		this.orderID = orderID;
		this.totalAmount = amount;
		this.status = status;
		this.paymentMode = paymentMode;
	}
	

    public Orders(int userID, double totalAmount, String status, String paymentStatus) {
        this.userID = userID;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentStatus = paymentStatus;
    }

	


	public int getOrederID() {
		return orderID;
	}

	public void setOrederID(int orederID) {
		this.orderID = orederID;
	}

	public int getRestaurantID() {
		return restaurantID;
	}

	public void setRestaurantID(int restaurantID) {
		this.restaurantID = restaurantID;
	}

	public int getUserID() {
		return userID;
	}

	public void setUserID(int userID) {
		this.userID = userID;
	}

	public Timestamp getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}

	public double getAmount() {
		return totalAmount;
	}

	public void setAmount(double amount) {
		this.totalAmount = amount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	
	public int getOrderID() {
		return orderID;
	}


	public void setOrderID(int orderID) {
		this.orderID = orderID;
	}


	public double getTotalAmount() {
		return totalAmount;
	}


	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}


	public String getPaymentStatus() {
		return paymentStatus;
	}


	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}


	public Timestamp getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}


	public Timestamp getUpdatedAt() {
		return updatedAt;
	}


	public void setUpdatedAt(Timestamp updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	
	@Override
	public String toString() {
		return orderID+" "+totalAmount+" "+status+" "+paymentMode;
	}
	
}
