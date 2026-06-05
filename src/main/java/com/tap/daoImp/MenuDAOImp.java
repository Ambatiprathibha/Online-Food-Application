package com.tap.daoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.connection.DBConnection;
import com.tap.dao.MenuDAO;
import com.tap.model.Menu;

public class MenuDAOImp implements MenuDAO {

	private String CHECK_QUERY = "SELECT 1 FROM `restaurant` WHERE `restaurantId` = ?";
	private String INSERT ="INSERT into `menu`(`menuId`,`restaurantId`,`itemName`,`description`,`price`,`isAvailable`,`ratings`,`imagePath`)"
			+ " values(?,?,?,?,?,?,?,?)";
	private String SELECT = "SELECT * FROM `menu` WHERE `menuId` = ?";
	private String SELECTALL = "SELECT * FROM `menu`";
	private String UPDATE = "UPDATE `menu` SET `itemName` = ?,`description` = ?,`price`= ?,`isAvailable` = ?,`ratings` = ?,`imagePath`=?"
			+ " WHERE `menuId`=?";
	private String DELETE_QUERY = "DELETE FROM `menu` WHERE `menuId` = ?";
	private String query = "SELECT * FROM menu WHERE restaurantId = ?";
	
	@Override
	public List<Menu> getAllMenus() {
		
		Menu menu = null;
		List<Menu> list = new ArrayList<>();
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement pstmt= connection.prepareStatement(SELECTALL );){
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				int id1 = res.getInt("menuId");
				int restaurantId = res.getInt("restaurantId");
				String itemName = res.getString("itemName");
				String description = res.getString("description");
				Double price = res.getDouble("price");
				boolean isActive = res.getBoolean("isAvailable");
				Double ratings = res.getDouble("ratings");
				String imagePath = res.getString("imagePath");
				
				menu = new Menu(id1,restaurantId,itemName,description,price,isActive,ratings,imagePath);
				list.add(menu);
			}
		
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
    	return list;
	}
	
	@Override
	public Menu getMenu(int id) {
	
		Menu menu = null;
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement pstmt= connection.prepareStatement(SELECT);){
			pstmt.setInt(1, id);
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				int id1 = res.getInt("menuId");
				int restaurantId = res.getInt("restaurantId");
				String itemName = res.getString("itemName");
				String description = res.getString("description");
				Double price = res.getDouble("price");
				boolean isActive = res.getBoolean("isAvailable");
				Double ratings = res.getDouble("ratings");
				String imagePath = res.getString("imagePath");
				
				menu = new Menu(id1,restaurantId,itemName,description,price,isActive,ratings,imagePath);
				
			}
		
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
    	return menu;
	}
	
	@Override
	public void addMenu(Menu menu) {
		
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement check_pstmt= connection.prepareStatement(CHECK_QUERY);) {
				
			
			    check_pstmt.setInt(1, menu.getRestaurantId());
			    try (ResultSet rs = check_pstmt.executeQuery()) {
	                if (!rs.next()) {
	                    System.out.println("RESTAURANT ID " +  menu.getRestaurantId() + " not found. Cannot insert menu.");
	                    return;
	                }
	            }
			    
			    
			    try(PreparedStatement pstmt = connection.prepareStatement(INSERT );){
				pstmt.setInt(1, menu.getMenuId());
				pstmt.setInt(2, menu.getRestaurantId());
				pstmt.setString(3, menu.getItemName());
				pstmt.setString(4, menu.getDescription());
				pstmt.setDouble(5, menu.getPrice());
				pstmt.setBoolean(6, menu.isAvailable());
				pstmt.setDouble(7, menu.getRatings());
				pstmt.setString(8, menu.getImagePath());
				
				int res = pstmt.executeUpdate();
				
				System.out.println(res);
			    }
			}catch(SQLException e) {
				e.printStackTrace();
			}
	}
	
	@Override
	public void updateMenu(Menu menu) {
		
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement check_pstmt= connection.prepareStatement(CHECK_QUERY );) {
				
			
			    check_pstmt.setInt(1, menu.getRestaurantId());
			    try (ResultSet rs = check_pstmt.executeQuery()) {
	                if (!rs.next()) {
	                    System.out.println("RESTAURANT ID " + menu.getRestaurantId() + " not found. Cannot insert menu.");
	                    return;
	                }
	            }
			    
			    
			    try(PreparedStatement pstmt = connection.prepareStatement(UPDATE );){
				
				pstmt.setString(1,menu.getItemName());
				pstmt.setString(2,menu.getDescription());
				pstmt.setDouble(3, menu.getPrice());
				pstmt.setBoolean(4, menu.isAvailable());
				pstmt.setDouble(5, menu.getRatings());
				pstmt.setString(6,menu.getImagePath());
				pstmt.setInt(7, menu.getMenuId());
				
				int res = pstmt.executeUpdate();
				
				System.out.println(res);
			    }
			}catch(SQLException e) {
				e.printStackTrace();
			}
	}	
		
	
	
	@Override
	public void deleteMenu(Menu menu) {
		
		try (Connection connection = DBConnection.getConnection();
		         PreparedStatement pstmt = connection.prepareStatement(DELETE_QUERY  )) {

		        pstmt.setInt(1, menu.getMenuId());

		        int res = pstmt.executeUpdate();

		        if (res > 0) {
		            System.out.println("Menu with ID " + menu.getMenuId() + " deleted successfully.");
		        } else {
		            System.out.println("No menu found with ID " + menu.getMenuId());
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
	}
	
	@Override
	public List<Menu> getMenuByRestaurantId(int restaurantId) {
	    List<Menu> menuList = new ArrayList<>();
	    
	    
	    try (Connection connection = DBConnection.getConnection();
	         PreparedStatement pstmt = connection.prepareStatement(query)) {
	        
	        pstmt.setInt(1, restaurantId);
	        ResultSet res = pstmt.executeQuery();
	        
	        while (res.next()) {
	            int menuId = res.getInt("menuId");
	            String itemName = res.getString("itemName");
	            String description = res.getString("description");
	            double price = res.getDouble("price");
	             boolean isAvailable = res.getBoolean("isAvailable");
	            double ratings = res.getDouble("ratings");
	            String imagePath = res.getString("imagePath");

	            Menu menu = new Menu(menuId, restaurantId, itemName, description, price, isAvailable, ratings, imagePath);
	            menuList.add(menu);
	        }
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    
	    return menuList;
	}

}
