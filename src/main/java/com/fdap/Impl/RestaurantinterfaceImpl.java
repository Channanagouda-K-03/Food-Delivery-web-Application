package com.fdap.Impl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.fdap.Interface.Restaurantinterface;
import com.fdap.model.Restaurant;
import com.fdap.util.DB_Connections;

public class RestaurantinterfaceImpl implements Restaurantinterface {

	String INSERT = "INSERT into `Restaurant`(`restaurantID`,`name`,`address`,`phoneNumber`,`cuisineType`,`deliveryTime`,`adminUserID`,`rating`,`isActive`,`imagePath`)"
			+ "Values(?,?,?,?,?,?,?,?,?,?)";

	String UPDATE = "UPDATE Restaurant SET `name`=?,`address`=?,`phoneNumber`=?,`cuisineType`=?,`adminUserID`=?,`rating`=?,`isActive`=? WHERE `restaurantID`=?";
	String SELECT = "SELECT * FROM Restaurant WHERE name = ?";
	String SELECT1 = "SELECT * FROM Restaurant WHERE name = ?";
	String DELETE = "DELETE FROM Restaurant WHERE name = ?";
	String QUERY = "SELECT * FROM Restaurant";

	@Override
	public List<Restaurant> getAllRestaurants() {
		List<Restaurant> list = new ArrayList<>();
		Restaurant r = null;
		try (Connection connection = DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(QUERY);) {

			ResultSet res = preparedStatement.executeQuery();

			while (res.next()) {
				int restID = res.getInt("restaurantID");
				String name = res.getString("name");
				String address = res.getString("address");
				String phoneNumber = res.getString("phoneNumber");
				String cuisineType = res.getString("cuisineType");
				Timestamp deliveryTime = res.getTimestamp("deliveryTime");
				int adminUserID = res.getInt("adminUserID");
				int rating = res.getInt("rating");
				String isActive = res.getString("isActive");
				String imagePath =  res.getString("imagePath");

				r = new Restaurant(restID, name, address, phoneNumber, cuisineType, null, adminUserID, rating,
						isActive, imagePath);

				list.add(r);

			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return list;
	}

	@Override
	public Restaurant getRestaurant(String name) {
		Restaurant r = null;
		try (Connection connection = DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT);) {

			preparedStatement.setString(1, name);

			ResultSet res = preparedStatement.executeQuery();

			while (res.next()) {
				int restID = res.getInt("restaurantID");
				name = res.getString("name");
				String address = res.getString("address");
				String phoneNumber = res.getString("phoneNumber");
				String cuisineType = res.getString("cuisineType");
				Timestamp deliveryTime = res.getTimestamp("deliveryTime");
				int adminUserID = res.getInt("adminUserID");
				int rating = res.getInt("rating");
				String isActive = res.getString("isActive");
				String imagePath =  res.getString("imagePath");

				r = new Restaurant(restID, name, address, phoneNumber, cuisineType, null, adminUserID, rating,
						isActive, imagePath);

			}

		} catch (SQLException e) {

			e.printStackTrace();
		}
		return r;

	}
	
	@Override
	public Restaurant getRestaurant(int restaurantID) {
		Restaurant r = null;
		try (Connection connection = DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT);) {

			preparedStatement.setInt(1, restaurantID);

			ResultSet res = preparedStatement.executeQuery();

			while (res.next()) {
				restaurantID = res.getInt("restaurantID");
				String name = res.getString("name");
				String address = res.getString("address");
				String phoneNumber = res.getString("phoneNumber");
				String cuisineType = res.getString("cuisineType");
				Timestamp deliveryTime = res.getTimestamp("deliveryTime");
				int adminUserID = res.getInt("adminUserID");
				int rating = res.getInt("rating");
				String isActive = res.getString("isActive");
				String imagePath =  res.getString("imagePath");

				r = new Restaurant(restaurantID, name, address, phoneNumber, cuisineType, null, adminUserID, rating,
						isActive, imagePath);

			}

		} catch (SQLException e) {

			e.printStackTrace();
		}
		return r;

	}

	@Override
	public void addRestaurant(Restaurant restaurant) {
		try (Connection connection = DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT);) {

			preparedStatement.setInt(1, restaurant.getRestID());
			preparedStatement.setString(2, restaurant.getName());
			preparedStatement.setString(3, restaurant.getAddress());
			preparedStatement.setString(4, restaurant.getPhoneNumber());
			preparedStatement.setString(5, restaurant.getCuisineType());
			preparedStatement.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			preparedStatement.setInt(7, restaurant.getAdminUserID());
			preparedStatement.setInt(8, restaurant.getRating());
			preparedStatement.setString(9, restaurant.isActive());
			preparedStatement.setString(10, restaurant.getImagePath());

			int res = preparedStatement.executeUpdate();
			System.out.print(res);

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		try (Connection connection = DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE);) {

			preparedStatement.setString(1, restaurant.getName());
			preparedStatement.setString(2, restaurant.getAddress());
			preparedStatement.setString(3, restaurant.getPhoneNumber());
			preparedStatement.setString(4, restaurant.getCuisineType());
			preparedStatement.setInt(5, restaurant.getAdminUserID());
			preparedStatement.setInt(6, restaurant.getRating());
			preparedStatement.setString(7, restaurant.isActive());
			preparedStatement.setString(8, restaurant.getImagePath());

			preparedStatement.setInt(8, restaurant.getRestID());

			int res = preparedStatement.executeUpdate();
			System.out.print(res);

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void deleteRestaurant(String name) {
		Restaurant r = getRestaurant(name);
		try (Connection connection = DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DELETE);) {

			preparedStatement.setString(1, r.getAddress());

			int res = preparedStatement.executeUpdate();
			System.out.print(res);

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	public List<Restaurant> searchRestaurants(String name) throws SQLException {
    List<Restaurant> list = new ArrayList<>();
    StringBuilder sql = new StringBuilder(
        "SELECT DISTINCT r.restaurantID, r.name, r.address, r.phoneNumber " +
        "FROM restaurant r LEFT JOIN menu m ON r.restaurantID = m.restaurantID WHERE 1=1"
    );
    if (name != null && !name.isEmpty()) {
        sql.append(" AND r.name LIKE ?");
    }
   
    try (Connection conn = DB_Connections.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql.toString())) {

        int paramIndex = 1;
        if (name != null && !name.isEmpty()) {
            ps.setString(paramIndex++, "%" + name + "%");
        }
       
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Restaurant r = new Restaurant();
            r.setRestID(rs.getInt("restaurantID"));
            r.setName(rs.getString("name"));
            r.setAddress(rs.getString("address"));
            r.setPhoneNumber(rs.getString("phoneNumber"));
            list.add(r);
        }
    }
    return list;
}

	public void deleteRestaurant(int restaurantID) throws SQLException {
    String sql = "DELETE FROM restaurant WHERE restaurantID=?";
    try (Connection conn = DB_Connections.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, restaurantID);
        ps.executeUpdate();
    }
}

	@Override
	public int getRestaurantIdByAdminId(int adminId) throws SQLException {
	    String sql = "SELECT restaurantID FROM restaurant WHERE userID=?";
	    try (Connection conn = DB_Connections.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, adminId);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                return rs.getInt("restaurantID");
	            }
	        }
	    }
	    return -1; // or throw exception
	}


}
