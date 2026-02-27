package com.fdap.Interface;

import java.util.List;

import com.fdap.model.User;

public interface Userinterface {
	User getUser(String userName);
	int addUser(User user);
	
	List<User> getAllUsers();
	User getUser(int userID);
	void updateUser(User user);
	void deleteUser(int userID);
}
