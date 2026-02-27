package com.fdap.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fdap.Interface.OrderedItemsinterface;
import com.fdap.model.CartItem;
import com.fdap.model.OrderedItems;
import com.fdap.model.Orders;

public class OrderedItemsinterfaceImpl implements OrderedItemsinterface {
	private Connection conn;

	public OrderedItemsinterfaceImpl(Connection conn) {
		this.conn = conn;
	}

	public void insertOrderedItem(int orderID, int menuID, int quantity, double totalAmount) throws SQLException {
		String sql = "INSERT INTO orderedItems(orderID, menuID, quantity, totalAmount) VALUES (?, ?, ?, ?)";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, orderID);
			ps.setInt(2, menuID);
			ps.setInt(3, quantity);
			ps.setDouble(4, totalAmount);
			ps.executeUpdate();
			
			 incrementOrdersCount(menuID);
		}
	}
	
	private void incrementOrdersCount(int menuId) throws SQLException {
        String sql = "UPDATE menu SET orders_count = orders_count + 1 WHERE menuID = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, menuId);
            ps.executeUpdate();
        }
    }

	@Override
	public List<OrderedItems> getAllOrderItems() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public OrderedItems getOrderItems(int orderItemID) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void addOrderItems(OrderedItems orderItems) {
		// TODO Auto-generated method stub

	}

	@Override
	public void updateOrderItems(OrderedItems orderItems) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteOrderItems(int orderItemID) {
		// TODO Auto-generated method stub

	}
	
	public void insertOrderedItems(int orderID, List<CartItem> cartItems) throws SQLException {
	    String sql = "INSERT INTO orderedItems(orderID, menuID, quantity, totalAmount) VALUES (?, ?, ?, ?)";
	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        for (CartItem item : cartItems) {
	            ps.setInt(1, orderID);
	            ps.setInt(2, item.getMenuID());
	            ps.setInt(3, item.getQuantity());
	            ps.setDouble(4, item.getPrice());
	            ps.executeUpdate();

	           // incrementOrdersCount(item.getMenuID());
	        }
	    }
	}


	public List<OrderedItems> getOrderedItemsByOrderId(int orderID) throws SQLException {
		List<OrderedItems> list = new ArrayList<>();
		String sql = "SELECT * FROM ordered_items WHERE orderID = ?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, orderID);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					OrderedItems oi = new OrderedItems(rs.getInt("orderItemID"), rs.getInt("orderID"),
							rs.getInt("menuID"), rs.getString("quantity"), rs.getInt("totalAmount"));
					list.add(oi);
				}
			}
		}
		return list;
	}
	
	public List<OrderedItems> getOrderedItemsByOrderID(int orderID) throws SQLException {
	    List<OrderedItems> items = new ArrayList<>();
	    String sql = "SELECT orderItemID, orderID, menuID, quantity, totalAmount FROM orderedItems WHERE orderID = ?";
	    
	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, orderID);
	        
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                OrderedItems item = new OrderedItems();
	                item.setOrderItemID(rs.getInt("orderItemID"));
	                item.setOrderID(rs.getInt("orderID"));
	                item.setMenuID(rs.getInt("menuID"));
	                item.setQuantity(rs.getString("quantity"));
	                item.setTotalAmount(rs.getDouble("totalAmount"));
	                
	                items.add(item);
	            }
	        }
	    }
	    return items;
	}

	public List<Orders> getOrdersAssignedToDeliveryBoy(int deliveryBoyId) throws SQLException {
		
		return null;
	}


}
