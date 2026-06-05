package com.tap.daoImp;

import com.tap.connection.DBConnection;
import com.tap.dao.OrderItemDAO;
import com.tap.model.OrderItem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderItemDAOImp implements OrderItemDAO {

    private final String INSERT = "INSERT INTO orderitem (orderId, menuId, quantity, totalAmount) VALUES (?, ?, ?, ?)";
    private final String SELECT_BY_ORDER_ID = "SELECT * FROM orderitem WHERE orderId = ?";
    private final String DELETE_BY_ORDER_ID = "DELETE FROM orderitem WHERE orderId = ?";

    @Override
    public void addOrderItem(OrderItem orderItem) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(INSERT)) {

            pstmt.setInt(1, orderItem.getOrderId());
            pstmt.setInt(2, orderItem.getMenuId());
            pstmt.setInt(3, orderItem.getQuantity());
            pstmt.setDouble(4, orderItem.getTotalAmount());

            int result = pstmt.executeUpdate();
            System.out.println("Inserted OrderItem Result: " + result);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<OrderItem> getOrderItemsByOrderId(int orderId) {
        List<OrderItem> orderItemList = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(SELECT_BY_ORDER_ID)) {

            pstmt.setInt(1, orderId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                OrderItem item = new OrderItem();
                item.setOrderItemId(rs.getInt("orderItemId"));
                item.setOrderId(rs.getInt("orderId"));
                item.setMenuId(rs.getInt("menuId"));
                item.setQuantity(rs.getInt("quantity"));
                item.setTotalAmount(rs.getInt("totalAmount"));

                orderItemList.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orderItemList;
    }

    @Override
    public void deleteOrderItemsByOrderId(int orderId) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(DELETE_BY_ORDER_ID)) {

            pstmt.setInt(1, orderId);
            int result = pstmt.executeUpdate();
            System.out.println("Deleted OrderItems for Order ID " + orderId + ": " + result);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
