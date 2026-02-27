package com.fdap.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.fdap.util.DB_Connections;
import com.fdap.Interface.Userinterface;
import com.fdap.model.User;

public class UserinterfaceImpl implements Userinterface{
	
	User u;
	
	String INSERT="INSERT into `User` (`userID`, `name`,`userName`,`password`,`email`,`phoneNumber`,`address`,`role`,`createDate`,`lastLoginDate`) "
			+ "values(?,?,?,?,?,?,?,?,?,?)";
	String SELECT="SELECT * FROM User WHERE userName=?";
	String UPDATE="UPDATE `User` SET `name`=?,`userName`=?,`password`=?,`email`=?,`phoneNumber`=?,`address`=? WHERE `userID`=?";
	
	String SELECT1="SELECT* FROM `User` WHERE userID=?";
	String DELETE="DELETE from `User` WHERE `userID`=? ";
	String QUERY="SELECT * FROM `User`";
	
	
	
	@Override
	public int addUser(User user) {
		
		int result=0;
		
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT);)
			 {
			preparedStatement.setInt(1, user.getUserID());
			preparedStatement.setString(2,user.getName());
			preparedStatement.setString(3,user.getUserName());
			preparedStatement.setString(4,user.getPassword());
			preparedStatement.setString(5,user.getEmail());
			preparedStatement.setString(6,user.getPhoneNumber());
			preparedStatement.setString(7,user.getAddress());
			preparedStatement.setString(8,user.getRole());
			preparedStatement.setTimestamp(9,new Timestamp(System.currentTimeMillis()));
			preparedStatement.setTimestamp(10,new Timestamp(System.currentTimeMillis()));
			
			
			 result=preparedStatement.executeUpdate();
			System.out.print(result);
			
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public User getUser(String userName) {
		
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT);){
			
			preparedStatement.setString(1, userName);
			ResultSet res=preparedStatement.executeQuery();
			
			while(res.next()) {
				int id=res.getInt("userID");
				String name=res.getString("name");
				userName=res.getString("userName");
				String password=res.getString("password");
				String email=res.getString("email");
				String phoneNumber=res.getString("phoneNumber");
				String address=res.getString("address");
				String role=res.getString("role");
				Timestamp currentDate=res.getTimestamp("createDate");
				Timestamp lastLoginDate=res.getTimestamp("lastLoginDate");
				
				u=new User(id,name,userName,password,email,phoneNumber,address,role,null,null);
				//System.out.println(u);
				
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return u;
	}

	

	@Override
	public User getUser(int userID) {
		User u=null;
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT1);) {
			
			preparedStatement.setInt(1, userID);
			
			ResultSet res=preparedStatement.executeQuery();
			while(res.next()) {
				int id=res.getInt("userID");
				String name=res.getString("name");
				String userName=res.getString("userName");
				String password=res.getString("password");
				String email=res.getString("email");
				String phoneNumber=res.getString("phoneNumber");
				String address=res.getString("address");
				String role=res.getString("role");
				Timestamp currentDate=res.getTimestamp("createDate");
				Timestamp lastLoginDate=res.getTimestamp("lastLoginDate");
				
				u=new User(id,name,userName,password,email,phoneNumber,address,role,null,null);
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return u;
			
	}

	
	@Override
	public void updateUser(User user) {
		
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE);) {
			
			preparedStatement.setString(1,user.getName());
			preparedStatement.setString(2,user.getUserName());
			preparedStatement.setString(3,user.getPassword());
			preparedStatement.setString(4,user.getEmail());
			preparedStatement.setString(5,user.getPhoneNumber());
			preparedStatement.setString(6,user.getAddress());
			
			preparedStatement.setInt(7, user.getUserID());
			
			int res=preparedStatement.executeUpdate();
			System.out.print(res);
			
		}catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	@Override
	public void deleteUser(int userID) {
		 User user=getUser(userID);
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DELETE);) {
			
			
			preparedStatement.setInt(1,user.getUserID());

			int res=preparedStatement.executeUpdate();
			System.out.print(res);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public List<User> getAllUsers() {
		List<User> list=new ArrayList<>();
		User user=null;
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(QUERY);) {
			
			
			
			ResultSet res=preparedStatement.executeQuery();
			while(res.next()) {
				int id=res.getInt("userID");
				String name=res.getString("name");
				String userName=res.getString("userName");
				String password=res.getString("password");
				String email=res.getString("email");
				String phoneNumber=res.getString("phoneNumber");
				String address=res.getString("address");
				String role=res.getString("role");
				Timestamp currentDate=res.getTimestamp("createDate");
				Timestamp lastLoginDate=res.getTimestamp("lastLoginDate");
				
				user=new User(id,name,userName,password,email,phoneNumber,address,role,null,null);
				list.add(user);
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return list;
			
		
	}

	public void updateProfile(int userID, String name, String email, String phone, String address, String location) {
	    String sql = "UPDATE users SET name = ?, email = ?, phone = ?, address = ?, location = ? WHERE userID = ?";
	    
	    try (Connection connection =DB_Connections.getConnection();
				PreparedStatement ps = connection.prepareStatement(sql);) {
	        ps.setString(1, name);
	        ps.setString(2, email);
	        ps.setString(3, phone);
	        ps.setString(4, address);
	        ps.setString(5, location);
	        ps.setInt(6, userID);

	        ps.executeUpdate();

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
	public User findUserByUsernameOrEmail(String usernameOrEmail) {
	    try (Connection conn = DB_Connections.getConnection()) {
	        String sql = "SELECT * FROM user WHERE userName=? OR email=?";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setString(1, usernameOrEmail);
	        ps.setString(2, usernameOrEmail);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            User user = new User();
	            user.setUserID(rs.getInt("userID"));
	            user.setUserName(rs.getString("userName"));
	            user.setEmail(rs.getString("email"));
	            return user;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}

	public boolean updatePassword(int userId, String newPassword) {
	    try (Connection conn = DB_Connections.getConnection()) {
	        String sql = "UPDATE user SET password=? WHERE userID=?";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setString(1, newPassword);
	        ps.setInt(2, userId);
	        return ps.executeUpdate() > 0;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}


	
}
