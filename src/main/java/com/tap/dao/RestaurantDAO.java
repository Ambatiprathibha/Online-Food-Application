package com.tap.dao;

import java.util.List;

import com.tap.model.Restaurant;

public interface RestaurantDAO {

	List<Restaurant> getAllRestaurants();
	
	Restaurant getRestaurant(int id);
	
	void addRestaurant(Restaurant restaurant);
	
	void updateRestaurant(Restaurant restaurant);
	
	void deleteRestaurant(Restaurant restaurant);
}
