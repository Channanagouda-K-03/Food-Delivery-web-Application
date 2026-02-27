package com.fdap.Interface;

import java.sql.SQLException;
import java.util.List;

import com.fdap.model.Restaurant;

public interface Restaurantinterface {
	List<Restaurant> getAllRestaurants();
	Restaurant getRestaurant(String name);
	Restaurant getRestaurant(int restaurantID);
	void addRestaurant(Restaurant restaurant);
	void updateRestaurant(Restaurant restaurant);
	void deleteRestaurant(String name);
	public int getRestaurantIdByAdminId(int userID) throws SQLException;

	
}
