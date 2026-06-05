package com.tap.dao;

import com.tap.model.User;

import java.util.List;
public interface UserDAO {

	List<User> getAllUsers();
	
	User getUser(int id);
	
	void addUser(User user);
	
	void updateUser(User user);
	
	void deleteUser(User user);
}
