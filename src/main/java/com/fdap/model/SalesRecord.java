package com.fdap.model;

import java.sql.Date;

public class SalesRecord {
    private Date date;
    private int totalOrders;
    private double totalSales;
    private String restaurantName;

    public SalesRecord() {}

    
    
    public String getRestaurantName() {
		return restaurantName;
	}



	public void setRestaurantName(String restaurantName) {
		this.restaurantName = restaurantName;
	}



	public SalesRecord(Date date, int totalOrders, double totalSales, String restaurantName) {
		super();
		this.date = date;
		this.totalOrders = totalOrders;
		this.totalSales = totalSales;
		this.restaurantName = restaurantName;
	}



	public SalesRecord(Date date, int totalOrders, double totalSales) {
        this.date = date;
        this.totalOrders = totalOrders;
        this.totalSales = totalSales;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(int totalOrders) {
        this.totalOrders = totalOrders;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(double totalSales) {
        this.totalSales = totalSales;
    }

    @Override
	public String toString() {
		return "SalesRecord [date=" + date + ", totalOrders=" + totalOrders + ", totalSales=" + totalSales
				+ ", restaurantName=" + restaurantName + "]";
	}
}
