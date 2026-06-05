package com.tap.dao;

import java.util.List;

import com.tap.model.OrderItem;

public interface OrderItemDAO {

	 void addOrderItem(OrderItem orderItem);

	 List<OrderItem> getOrderItemsByOrderId(int orderId);

	 void deleteOrderItemsByOrderId(int orderId);
}
