package com.tap.daoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.connection.DBConnection;
import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;

public class RestaurantDAOImp implements RestaurantDAO{
	
	private String INSERT = "INSERT into `restaurant`(`restaurantId`,`name`,`address`,`phoneNumber`,`cuisineType`,`deliveryTime`,`adminUserId`,"
			+ "`rating`,`isActive`,`imagePath`)"
			+ "values(?,?,?,?,?,?,?,?,?,?)";
	private String CHECK_QUERY = "SELECT 1 FROM `user` WHERE `userId`=?";
	private String UPDATE = "UPDATE `restaurant` SET `name` =?,`address` = ?,`phoneNumber`=?,`cuisineType`=?,`rating`=?,`isActive`=?"
			+ " WHERE `restaurantId` = ?";
	private String SELECT = "SELECT * FROM `restaurant` WHERE `restaurantId` = ?";
	private String SELECTALL = "SELECT * FROM `restaurant`";
	private String DELETE_QUERY = "DELETE FROM `restaurant` WHERE `restaurantId` = ?";
    @Override
    public List<Restaurant> getAllRestaurants() {
    	
    	Restaurant restaurant = null;
    	List<Restaurant> list = new ArrayList<>();
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement pstmt= connection.prepareStatement(SELECTALL);){
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				int id1 = res.getInt("restaurantId");
				String name = res.getString("name");
				String userName = res.getString("address");
				String phoneNumber = res.getString("phoneNumber");
				String email = res.getString("cuisineType");
				String deliveryTime = res.getString("deliveryTime");
				int adminUserId = res.getInt("adminUserId");
				double rating = res.getDouble("rating");
				boolean isActive = res.getBoolean("isActive");
				String imagePath = res.getString("imagePath");
				
				
				restaurant = new Restaurant(id1,name,userName,phoneNumber,email,deliveryTime,adminUserId,rating,isActive,imagePath);
				list.add(restaurant);
			}
		
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
    	return list;
    }
    
    @Override
    public Restaurant getRestaurant(int id) {
    	
    	Restaurant restaurant = null;
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement pstmt= connection.prepareStatement(SELECT );){
			pstmt.setInt(1, id);
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				int id1 = res.getInt("restaurantId");
				String name = res.getString("name");
				String userName = res.getString("address");
				String password = res.getString("phoneNumber");
				String email = res.getString("cuisineType");
				String deliveryTime = res.getString("deliveryTime");
				int adminUserId = res.getInt("adminUserId");
				double rating = res.getDouble("rating");
				boolean isActive = res.getBoolean("isActive");
				String imagePath = res.getString("imagePath");
				
				
				restaurant = new Restaurant(id1,name,userName,password,email,deliveryTime,adminUserId,rating,isActive,imagePath);
			}
		
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
    	return restaurant;
    }
	
	@Override
       public void addRestaurant(Restaurant restaurant) {
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement check_pstmt= connection.prepareStatement(CHECK_QUERY );) {
				
			
			    check_pstmt.setInt(1, restaurant.getAdminUserId());
			    try (ResultSet rs = check_pstmt.executeQuery()) {
	                if (!rs.next()) {
	                    System.out.println("USER ID " + restaurant.getAdminUserId() + " not found. Cannot insert restaurant.");
	                    return;
	                }
	            }
			    
			    
			    try(PreparedStatement pstmt = connection.prepareStatement(INSERT);){
				pstmt.setInt(1, restaurant.getRestaurantId());
				pstmt.setString(2, restaurant.getName());
				pstmt.setString(3, restaurant.getAddress());
				pstmt.setString(4, restaurant.getPhoneNumber());
				pstmt.setString(5, restaurant.getCuisineType());
				pstmt.setString(6, restaurant.getDeliveryTime());
				pstmt.setInt(7, restaurant.getAdminUserId());
				pstmt.setDouble(8, restaurant.getRating());
				pstmt.setBoolean(9, restaurant.isActive());
				pstmt.setString(10, restaurant.getImagePath());
				
				int res = pstmt.executeUpdate();
				
				System.out.println(res);
			    }
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
	@Override
	public void updateRestaurant(Restaurant restaurant) {
		
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement check_pstmt= connection.prepareStatement(CHECK_QUERY );) {
				
			
			    check_pstmt.setInt(1, restaurant.getAdminUserId());
			    try (ResultSet rs = check_pstmt.executeQuery()) {
	                if (!rs.next()) {
	                    System.out.println("USER ID " + restaurant.getAdminUserId() + " not found. Cannot insert restaurant.");
	                    return;
	                }
	            }
			    
			    
			    try(PreparedStatement pstmt = connection.prepareStatement(UPDATE);){
				
				pstmt.setString(1, restaurant.getName());
				pstmt.setString(2, restaurant.getAddress());
				pstmt.setString(3, restaurant.getPhoneNumber());
				pstmt.setString(4, restaurant.getCuisineType());
				pstmt.setDouble(5, restaurant.getRating());
				pstmt.setBoolean(6, restaurant.isActive());
				pstmt.setInt(7, restaurant.getRestaurantId());
				
				int res = pstmt.executeUpdate();
				
				System.out.println(res);
			    }
			}catch(SQLException e) {
				e.printStackTrace();
			}
	}
	@Override
	public void deleteRestaurant(Restaurant restaurant) {
		
		try (Connection connection = DBConnection.getConnection();
		         PreparedStatement pstmt = connection.prepareStatement(DELETE_QUERY )) {

		        pstmt.setInt(1, restaurant.getRestaurantId());

		        int res = pstmt.executeUpdate();

		        if (res > 0) {
		            System.out.println("Restaurant with ID " + restaurant.getRestaurantId() + " deleted successfully.");
		        } else {
		            System.out.println("No restaurant found with ID " + restaurant.getRestaurantId());
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		}
}


