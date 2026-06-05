package com.tap.dao;

import java.util.List;

import com.tap.model.Order;

public interface OrderDAO {

	int addOrder(Order order);
	
	Order getOrder(int id);
	
    List<Order> getAllOrders();
    
    void updateOrder(Order order);
    
    void deleteOrder(Order order);
    
    List<Order> getOrdersByUserId(int userId);
}
