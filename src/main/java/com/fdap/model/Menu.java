package com.fdap.model;

import java.io.FileInputStream;

public class Menu {
	private int menuID;
	private int restaurantID;
	private String itemName;
	private String description;
	private int price;
	private boolean isAvailable;
	private int ratings;
	private String imagePath;
	
	public Menu() {
		
	}
	
	public Menu(int menuID, int restaurantID, String itemName, String description, int price, boolean isAvailable,
			int ratings, String imagePath) {
		super();
		this.menuID = menuID;
		this.restaurantID = restaurantID;
		this.itemName = itemName;
		this.description = description;
		this.price = price;
		this.isAvailable = isAvailable;
		this.ratings = ratings;
		this.imagePath = imagePath;
	}

	public Menu(int menuID, String itemName,  int price, boolean isAvailable,
			int ratings) {
		super();
		this.menuID = menuID;
		this.itemName = itemName;
		
		this.price = price;
		this.isAvailable = isAvailable;
		this.ratings = ratings;
	}

	public int getMenuID() {
		return menuID;
	}

	public void setMenuID(int menuID) {
		this.menuID = menuID;
	}

	public int getRestaurantID() {
		return restaurantID;
	}

	public void setRestaurantID(int restaurantID) {
		this.restaurantID = restaurantID;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	public int getRatings() {
		return ratings;
	}

	public void setRatings(int ratings) {
		this.ratings = ratings;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	@Override
	public String toString() {
		
		return menuID+" "+restaurantID+" "+itemName+" "+description+" "+price+" "+isAvailable+" "+ratings+" "+imagePath;
	}
	
}
