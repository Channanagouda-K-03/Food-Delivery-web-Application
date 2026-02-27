package com.fdap.model;

import java.security.Timestamp;

public class Restaurant {
	private int restaurantID;
	private String name;
	private String address;
	private String phoneNumber;
	private String cuisineType;
	private Timestamp deliveryTime;
	private int adminUserID;
	private int rating;
	private String isActive;
	private String imagePath;

	public Restaurant() {

	}

	public Restaurant(int restaurantID, String name, String address, String phoneNumber, String cuisineType,
			Timestamp deliveryTime, int adminUserID, int rating, String isActive, String imagePath) {
		super();
		this.restaurantID = restaurantID;
		this.name = name;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.cuisineType = cuisineType;
		this.deliveryTime = deliveryTime;
		this.adminUserID = adminUserID;
		this.rating = rating;
		this.isActive = isActive;
		this.imagePath = imagePath;
	}

	public Restaurant(int restaurantID, String name, String address, String phoneNumber, String cuisineType,
			int adminUserID, int rating, String isActive) {
		super();
		this.restaurantID = restaurantID;
		this.name = name;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.cuisineType = cuisineType;
		this.adminUserID = adminUserID;
		this.rating = rating;
		this.isActive = isActive;
	}

	public Restaurant(String name, String address, String contact,String cuisineType,String isActive) {
		
		this.name = name;
		this.address = address;
		this.phoneNumber = contact;
		this.cuisineType=cuisineType;
		this.isActive=isActive;
	}

	public int getRestID() {
		return restaurantID;
	}

	public void setRestID(int restID) {
		this.restaurantID = restID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getCuisineType() {
		return cuisineType;
	}

	public void setCuisineType(String cuisineType) {
		this.cuisineType = cuisineType;
	}

	public Timestamp getDeliveryTime() {
		return deliveryTime;
	}

	public void setDeliveryTime(Timestamp deliveryTime) {
		this.deliveryTime = deliveryTime;
	}

	public int getAdminUserID() {
		return adminUserID;
	}

	public void setAdminUserID(int adminUserID) {
		this.adminUserID = adminUserID;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public String isActive() {
		return isActive;
	}

	public void setActive(String isActive) {
		this.isActive = isActive;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}


	@Override
	public String toString() {

		return restaurantID + " "+name+ " " + address + " " + phoneNumber+" "+cuisineType+" "+deliveryTime+" "+adminUserID+" "+rating+" "+isActive+" "+imagePath;
	}

}
