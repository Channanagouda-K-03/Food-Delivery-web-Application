package com.fdap.Impl;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fdap.Interface.Menuinterface;
import com.fdap.model.Menu;
import com.fdap.model.Restaurant;
import com.fdap.util.DB_Connections;

public class MenuinterfaceImpl implements Menuinterface{

	String INSERT="INSERT INTO Menu(menuID,restaurantID,itemName,description,price,isAvailable,ratings,imagePath) values(?,?,?,?,?,?,?,?)";
	String UPDATE="UPDATE Menu SET itemName=?,price=?,isAvailable=?,ratings=? WHERE menuID=?";
	String SELECT="SELECT * FROM Menu WHERE itemName=?";
	String DELETE="DELETE FROM Menu WHERE itemName=?";
	String QUERY="SELECT * FROM Menu";
	String QUERY1="SELECT * FROM Menu WHERE restaurantID=?";
	String SELECT1="SELECT * FROM Menu WHERE menuID=?";
	String SELECT2="SELECT * FROM Menu WHERE restaurantID=?";
	
	@Override
	public List<Menu> getAllMenus() {
		List<Menu> list=new ArrayList<>();
		Menu m=null;
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(QUERY);) {
			
			ResultSet res=preparedStatement.executeQuery();
			
			while(res.next()) {
				int menuID=res.getInt("menuID");
				int restID=res.getInt("restaurantID");
				
				String itemName=res.getString("itemName");
				String description=res.getString("description");
				int price=res.getInt("price");
				boolean isAvailable=res.getBoolean("isAvailable");
				int ratings=res.getInt("ratings");
				String imagePath=(String) res.getString("imagePath");
				
				m=new Menu(menuID,restID,itemName,description,price,isAvailable,ratings,imagePath);
				list.add(m);
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
		return list;
		
	}
	
	
	@Override
	public Menu getMenu(int menuID) {
		Menu m=null;
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT);) {
			
			preparedStatement.setInt(1, menuID);
			
			ResultSet res=preparedStatement.executeQuery();
			
			while(res.next()) {
				int menuID1=res.getInt("menuID");
				int restID=res.getInt("restaurantID");
				String itemname=res.getString("itemName");
				String description=res.getString("description");
				int price=res.getInt("price");
				boolean isAvailable=res.getBoolean("isAvailable");
				int ratings=res.getInt("ratings");
				FileInputStream imagePath=(FileInputStream) res.getBinaryStream("imagePath");
				
				m=new Menu(menuID,restID,itemname,description,price,isAvailable,ratings,null);
				
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return m;
		
	}
	
	public Menu getMenuByRestaurantID(int restaurantID) throws SQLException{
		Menu m=null;
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT2);) {
			
			preparedStatement.setInt(1, restaurantID);
			
			ResultSet res=preparedStatement.executeQuery();
			
			while(res.next()) {
				int menuID1=res.getInt("menuID");
				int restID=res.getInt("restaurantID");
				String itemname=res.getString("itemName");
				String description=res.getString("description");
				int price=res.getInt("price");
				boolean isAvailable=res.getBoolean("isAvailable");
				int ratings=res.getInt("ratings");
				String imagePath= res.getString("imagePath");
				
				m=new Menu(restaurantID,restID,itemname,description,price,isAvailable,ratings,imagePath);
				
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return m;
		
	}
	
	@Override
	public Menu getMenu(String itemName) {
		Menu m=null;
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT);) {
			
			preparedStatement.setString(1, itemName);
			
			ResultSet res=preparedStatement.executeQuery();
			
			while(res.next()) {
				int menuID=res.getInt("menuID");
				int restID=res.getInt("restaurantID");
				itemName=res.getString("itemName");
				String description=res.getString("description");
				int price=res.getInt("price");
				boolean isAvailable=res.getBoolean("isAvailable");
				int ratings=res.getInt("ratings");
				String imagePath= res.getString("imagePath");
				
				m=new Menu(menuID,restID,itemName,description,price,isAvailable,ratings,imagePath);
				
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return m;
		
	}

	@Override
	public void addMenu(Menu menu) {
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT);){
			
			preparedStatement.setInt(1,menu.getMenuID());
			preparedStatement.setInt(2,menu.getRestaurantID());
			preparedStatement.setString(3, menu.getItemName());
			preparedStatement.setString(4, menu.getDescription());
			preparedStatement.setInt(5, menu.getPrice());
			preparedStatement.setBoolean(6, menu.isAvailable());
			preparedStatement.setInt(7, menu.getRatings());
			preparedStatement.setString(8, menu.getImagePath());
			
			int res=preparedStatement.executeUpdate();
			System.out.print(res);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateMenu(Menu menu) {
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE);){
			
			preparedStatement.setString(1, menu.getItemName());
			preparedStatement.setInt(2, menu.getPrice());
			preparedStatement.setBoolean(3, menu.isAvailable());
			preparedStatement.setInt(4, menu.getRatings());
			
			preparedStatement.setInt(5,menu.getMenuID());
			
			int res=preparedStatement.executeUpdate();
			System.out.print(res);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteMenu(String itemName) {
		Menu m=getMenu(itemName);
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DELETE);) {
			
			
			preparedStatement.setInt(1,m.getMenuID());

			int res=preparedStatement.executeUpdate();
			System.out.print(res);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Menu> getAllMenus(int restaurantID) {
		
		
		
		List<Menu> list=new ArrayList<>();
		Menu m=null;
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(QUERY1);) {
			
			preparedStatement.setInt(1, restaurantID);
			
			ResultSet res=preparedStatement.executeQuery();
			
			while(res.next()) {
				int menuID=res.getInt("menuID");
				int restID=res.getInt("restaurantID");
				
				String itemName=res.getString("itemName");
				String description=res.getString("description");
				int price=res.getInt("price");
				boolean isAvailable=res.getBoolean("isAvailable");
				int ratings=res.getInt("ratings");
				String imagePath=(String) res.getString("imagePath");
				
				m=new Menu(menuID,restID,itemName,description,price,isAvailable,ratings,imagePath);
				list.add(m);
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
		return list;
		
	}
	
	public List<Menu> getTopPicks() throws SQLException {
	    List<Menu> topPicks = new ArrayList<>();
	    String sql = "SELECT * FROM menu ORDER BY orders_count DESC LIMIT 10";

	    try (Connection connection =DB_Connections.getConnection();
	    		PreparedStatement ps = connection.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        while (rs.next()) {
	            Menu menu = new Menu();
	            menu.setMenuID(rs.getInt("menuID"));
	            menu.setRestaurantID(rs.getInt("restaurantID"));
	            menu.setItemName(rs.getString("itemName"));
	            menu.setPrice(rs.getInt("price"));
	            menu.setDescription(rs.getString("description"));
	            menu.setImagePath(rs.getString("imagePath"));
	            topPicks.add(menu);
	        }
	    }

	    return topPicks;
	}
	
	public List<Menu> searchMenus(String searchText) throws SQLException {
	    List<Menu> results = new ArrayList<>();
	    String sql = "SELECT m.menuID, m.itemName, m.price, m.description, m.imagePath, m.restaurantID "
	               + "FROM menu m "
	               + "JOIN restaurant r ON m.restaurantID = r.restaurantID "
	               + "WHERE m.itemName LIKE ? OR r.name LIKE ? OR m.description LIKE ? OR r.address LIKE ?";

	    try (Connection conn =DB_Connections.getConnection();
	    		PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setString(1, "%" + searchText + "%");
	        ps.setString(2, "%" + searchText + "%");
	        ps.setString(3, "%" + searchText + "%");
	        ps.setString(4, "%" + searchText + "%");
	      
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Menu menu = new Menu();
	            menu.setMenuID(rs.getInt("menuID"));
	            menu.setItemName(rs.getString("itemName"));
	            menu.setPrice(rs.getInt("price"));
	            menu.setDescription(rs.getString("description"));
	            menu.setImagePath(rs.getString("imagePath"));
	            menu.setRestaurantID(rs.getInt("restaurantID"));
	            results.add(menu);
	        }
	    }
	    return results;
	}
	
	




}
