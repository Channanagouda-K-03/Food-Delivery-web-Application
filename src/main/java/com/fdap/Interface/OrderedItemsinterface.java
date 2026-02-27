package com.fdap.Interface;

import java.sql.SQLException;
import java.util.List;

import com.fdap.model.OrderedItems;

public interface OrderedItemsinterface {
	List<OrderedItems> getAllOrderItems();
	OrderedItems getOrderItems(int orderItemID);
	void addOrderItems(OrderedItems orderItems);
	void updateOrderItems(OrderedItems orderItems);
	void deleteOrderItems(int orderItemID);
	void insertOrderedItem(int orderId, int menuItemId, int quantity, double price) throws SQLException;
    List<OrderedItems> getOrderedItemsByOrderId(int orderId) throws SQLException;
}
