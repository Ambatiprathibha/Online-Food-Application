package com.tap.daoImp;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.connection.DBConnection;
import com.tap.dao.UserDAO;
import com.tap.model.User;

public class UserDAOImp implements UserDAO{

	private String INSERT = "INSERT into `user` (`userId`, `name`, `userName`, `password`,"
			+ "`email`, `phoneNumber`,`address`,`role`,`createDate`,`lastLoginDate`)"
			+ "values(?,?,?,?,?,?,?,?,?,?)";
	private String UPDATE = "UPDATE `user` SET `name` = ?, `username` = ?,`password`=?,`email`=?,`phoneNumber`=?,`address`=?"
			+ "WHERE `userId`=?";
	private String SELECT = "SELECT * FROM `user` WHERE `userID`=?";
	private String SELECTALL = "SELECT * FROM `user`";
	private String DELETE = "DELETE FROM `user` WHERE `userId` =?";
	@Override
	public List<User> getAllUsers(){
		User u = null;
		List<User> list = new ArrayList<>();
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement pstmt= connection.prepareStatement(SELECTALL);){
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				int id1 = res.getInt("userId");
				String name = res.getString("name");
				String userName = res.getString("username");
				String password = res.getString("password");
				String email = res.getString("email");
				String phoneNumber = res.getString("phoneNumber");
				String address = res.getString("address");
				String role = res.getString("role");
				Timestamp createDate = res.getTimestamp("createDate");
				Timestamp lastLoginDate = res.getTimestamp("lastLoginDate");
				
				u = new User(id1,name,userName,password,email,phoneNumber,address,role,null,null);
				list.add(u);
			}
		
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
		
	}
	
	@Override
	public User getUser(int id) {
		User u = null;
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement pstmt= connection.prepareStatement(SELECT);){
			pstmt.setInt(1, id);
			
			ResultSet res = pstmt.executeQuery();
			while(res.next()) {
				int id1 = res.getInt("userId");
				String name = res.getString("name");
				String userName = res.getString("username");
				String password = res.getString("password");
				String email = res.getString("email");
				String phoneNumber = res.getString("phoneNumber");
				String address = res.getString("address");
				String role = res.getString("role");
				Timestamp createDate = res.getTimestamp("createDate");
				Timestamp lastLoginDate = res.getTimestamp("lastLoginDate");
				
				u = new User(id1,name,userName,password,email,phoneNumber,address,role,null,null);
			}
		
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return u;
	}
	
	@Override
	public void addUser(User user) {
		try(Connection connection = DBConnection.getConnection();
			PreparedStatement pstmt= connection.prepareStatement(INSERT);) {
			
			pstmt.setInt(1,user.getUserId());
			pstmt.setString(2,user.getName());
			pstmt.setString(3, user.getUserName());
			pstmt.setString(4,user.getPassword());
			pstmt.setString(5,user.getEmail());
			pstmt.setString(6, user.getPhoneNumber());
			pstmt.setString(7,user.getAddress());
			pstmt.setString(8, user.getRole());
			pstmt.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(10, new Timestamp(System.currentTimeMillis()));
			
			int res = pstmt.executeUpdate();
			

	        if (res == 0) {
	            throw new SQLException("User insertion failed, no rows affected.");
	        }

	    } catch (SQLException e) {
	        throw new RuntimeException("Error adding user", e); 
	    }
	}
	
	@Override
	public void updateUser(User user) {
		
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement pstmt= connection.prepareStatement(UPDATE);) {
				
				pstmt.setString(1,user.getName());
				pstmt.setString(2, user.getUserName());
				pstmt.setString(3,user.getPassword());
				pstmt.setString(4,user.getEmail());
				pstmt.setString(5, user.getPhoneNumber());
				pstmt.setString(6,user.getAddress());
				pstmt.setInt(7, user.getUserId());
				
				int res = pstmt.executeUpdate();
				
				System.out.println(res);
			}catch(SQLException e) {
				e.printStackTrace();
			}
	}
	
	@Override
	public void deleteUser(User user) {
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement pstmt= connection.prepareStatement(DELETE);) {
				
				pstmt.setInt(1, user.getUserId());
				
				int res = pstmt.executeUpdate();
				
				System.out.println(res);
			}catch(SQLException e) {
				e.printStackTrace();
			}
	}

	public static User validateUser(String email, String password) {
	
		User user = null;

        String sql = "SELECT * FROM user WHERE email = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setUserId(rs.getInt("userid"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password")); // avoid sending this in session
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user; // null if not found
	}
}
