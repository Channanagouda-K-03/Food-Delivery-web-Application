package com.fdap.model;

public class OrderedItems {
	private int orderItemID;
	private int orderID;
	private int menuID;
	private String quantity;
	private double totalAmount;
	
	public OrderedItems() {
		
	}

	public OrderedItems(int orderItemID, int orderID, int menuID, String quantity, double totalAmount) {
		super();
		this.orderItemID = orderItemID;
		this.orderID = orderID;
		this.menuID = menuID;
		this.quantity = quantity;
		this.totalAmount = totalAmount;
	}

	public OrderedItems(int orderItemID,String quantity, double totalAmount) {
		super();
		this.orderItemID=orderItemID;
		this.quantity = quantity;
		this.totalAmount = totalAmount;
	}

	public int getOrderItemID() {
		return orderItemID;
	}

	public void setOrderItemID(int orderItemID) {
		this.orderItemID = orderItemID;
	}

	public int getOrderID() {
		return orderID;
	}

	public void setOrderID(int orderID) {
		this.orderID = orderID;
	}

	public int getMenuID() {
		return menuID;
	}

	public void setMenuID(int menuID) {
		this.menuID = menuID;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	@Override
	public String toString() {
		
		return orderItemID+" "+quantity+" "+totalAmount;
	}
	
	
}
