package com.tap.daoImp;

import java.util.HashMap;
import java.util.Map;

import com.tap.model.CartItem;

public class Cart{

	private Map<Integer,CartItem> items = new HashMap<>();
	
	
	public void addCartToItem(CartItem cartItem) {
		
		int itemId = cartItem.getId();
		if(items.containsKey(itemId))
		{
			CartItem existingCartItem = items.get(itemId);
			existingCartItem.setQuantity(existingCartItem.getQuantity() + cartItem.getQuantity());
		}
		else
		{
			items.put(itemId, cartItem);
		}
	}
	
	
	public void updateItem(int itemId, int quantity) {
		
		if(items.containsKey(itemId))
		{
			if(quantity<=0)
			{
				items.remove(itemId);
			}
			else
			{
				items.get(itemId).setQuantity(quantity);
			}
		}
		
	}
	
	public Map<Integer,CartItem> getAllItems()
	{
		return items;
	}
	
	public void removeItem(int id) {
		
		items.remove(id);
	}
	
	public double getTotalPrice()
	{
		 return items.values().stream()
	                .mapToDouble(CartItem::getTotalPrice)
	                .sum();
	}
}
