package com.fdap.model;

import java.sql.Timestamp;

public class Payment {
    private int paymentId;
    private int orderId;
    private String status; // ENUM: INITIATED, PAID, FAILED, REFUNDED
    private double totalAmount;
    private String paymentMethod; // e.g., UPI, CARD
    private String txnReference;
    private Timestamp createdAt;

    public Payment() {
    	
    }
    
    public Payment(int orderId, String status, double amount) {
        this.orderId = orderId;
        this.status = status;
        this.totalAmount = amount;
    }
	public Payment(int paymentId, int orderId, String status, double amount, String paymentMethod, String txnReference,
			Timestamp createdAt) {
		super();
		this.paymentId = paymentId;
		this.orderId = orderId;
		this.status = status;
		this.totalAmount = amount;
		this.paymentMethod = paymentMethod;
		this.txnReference = txnReference;
		this.createdAt = createdAt;
	}

	public Payment(int orderID, String status, double amount, String paymentMethod, String string2) {
		// TODO Auto-generated constructor stub
		this.orderId = orderID;
		this.status = status;
		this.totalAmount = amount;
		this.paymentMethod = paymentMethod;
		
	}

	public int getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public double getAmount() {
		return totalAmount;
	}

	public void setAmount(double amount) {
		this.totalAmount = amount;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getTxnReference() {
		return txnReference;
	}

	public void setTxnReference(String txnReference) {
		this.txnReference = txnReference;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "Payment [paymentId=" + paymentId + ", orderId=" + orderId + ", status=" + status + ", amount=" + totalAmount
				+ ", paymentMethod=" + paymentMethod + ", txnReference=" + txnReference + ", createdAt=" + createdAt
				+ "]";
	}
	
	
   
}
