package com.fdap.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.fdap.Interface.Ordersinterface;
import com.fdap.model.Orders;
import com.fdap.util.DB_Connections;

public class OrdersinterfaceImpl implements Ordersinterface {
    private Connection conn;
    String INSERT="INSERT INTO Orders(orderID,restaurantID,userID,orderDate,totalAmount,status,paymentMode) VALUES(?,?,?,?,?,?,?)";
	String UPDATE="UPDATE Orders SET totalAmount=?,status=? WHERE orderID=?";
	String SELECT="SELECT * FROM Orders WHERE orderID=?";	
	String DELETE="DELETE FROM Orders WHERE orderID=?";
	String QUERY="SELECT * FROM Orders";


    public OrdersinterfaceImpl(Connection conn) {
        this.conn = conn;
    }

    public int insertOrder(Orders order) throws SQLException {
        String sql = "INSERT INTO orders(userID, restaurantID, orderDate, totalAmount, status, paymentMode, payment_status, created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, order.getUserID());
            ps.setInt(2, order.getRestaurantID());
            ps.setTimestamp(3,order.getOrderDate());
            ps.setDouble(4, order.getTotalAmount());
            ps.setString(5, order.getStatus());
            ps.setString(6, order.getPaymentMode());
            ps.setString(7, order.getPaymentStatus());
            ps.setTimestamp(8,order.getCreatedAt());
            ps.setTimestamp(9,order.getUpdatedAt());

            
            System.out.println("DEBUG Order Insert: userID=" + order.getUserID() +
                    " totalAmount=" + order.getTotalAmount() +
                    " status=" + order.getStatus());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next())
                    return rs.getInt(1);
            }
        }
        return -1;
    }

    public void updateOrderStatus(int orderID, String status) throws SQLException {
        String sql = "UPDATE orders SET status=? WHERE orderID=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, orderID);
            ps.executeUpdate();
        }
    }

    public void updatePaymentStatus(int orderID, String paymentStatus) throws SQLException {
        String sql = "UPDATE orders SET paymentStatus=? WHERE orderID=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, paymentStatus);
            ps.setInt(2, orderID);
            ps.executeUpdate();
        }
    }

    @Override
	public List<Orders> getAllOrders() {
		List<Orders> list=new ArrayList<>();
		Orders o=null;
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(QUERY);) {
			
			ResultSet res=preparedStatement.executeQuery();
			
			while(res.next()) {
				int orderID=res.getInt("orderID");
				int restID=res.getInt("restaurantID");
				int userID=res.getInt("userID");
				Timestamp orderDate=res.getTimestamp("orderDate");
				int amount=res.getInt("totalAmount");
				String status=res.getString("status");
				String paymentMode=res.getString("paymentMode");
				
				o=new Orders(orderID,restID,userID,null,amount,status,null);
				list.add(o);
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
		return list;
	}

	@Override
	public Orders getOrders(int ordersID) {
		Orders o=null;
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT);) {
			
			preparedStatement.setInt(1, ordersID);
			
			ResultSet res=preparedStatement.executeQuery();
			
			while(res.next()) {
				int orderID=res.getInt("orderID");
				int restID=res.getInt("restaurantID");
				int userID=res.getInt("userID");
				Timestamp orderDate=res.getTimestamp("orderDate");
				int amount=res.getInt("totalAmount");
				String status=res.getString("status");
				String paymentMode=res.getString("paymentMode");
				
				o=new Orders(orderID,restID,userID,null,amount,status,null);
				//System.out.print(res);
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return o;
	}
	
	public double getOrderAmount(int orderID) throws SQLException {
	    String sql = "SELECT totalAmount FROM orders WHERE orderID=?";
	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, orderID);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                return rs.getDouble("totalAmount");
	            } else {
	                throw new SQLException("Order not found for ID: " + orderID);
	            }
	        }
	    }
	}


	@Override
	public int addOrders(Orders orders) {
		int res=0;
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT);){
			
			preparedStatement.setInt(1,orders.getOrederID());
			preparedStatement.setInt(2,orders.getRestaurantID());
			preparedStatement.setInt(3, orders.getUserID());
			preparedStatement.setTimestamp(4, orders.getOrderDate());
			preparedStatement.setDouble(5, orders.getAmount());
			preparedStatement.setString(6, orders.getStatus());
			preparedStatement.setString(7, orders.getPaymentMode());
			
			 res=preparedStatement.executeUpdate();
			System.out.print(res);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public void updateOrders(Orders orders) {
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE);){
			
			preparedStatement.setDouble(1, orders.getAmount());
			preparedStatement.setString(2, orders.getStatus());
			preparedStatement.setString(3, orders.getPaymentMode());
			
			preparedStatement.setInt(4,orders.getOrederID());
			
			int res=preparedStatement.executeUpdate();
			System.out.print(res);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteOrders(int ordersID) {
		Orders o=getOrders(ordersID);
		try(Connection connection =DB_Connections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DELETE);) {
			
			
			preparedStatement.setInt(1,ordersID);

			int res=preparedStatement.executeUpdate();
			System.out.print(res);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public Orders getOrderById(int orderId) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}
	
	public List<Orders> getOrdersByUserId(int userID) throws SQLException {
	    List<Orders> orders = new ArrayList<>();
	    String sql = "SELECT * FROM orders WHERE userID=?";
	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, userID);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Orders o = new Orders();
	            o.setOrderID(rs.getInt("orderID"));
	            o.setUserID(rs.getInt("userID"));
	            o.setTotalAmount(rs.getDouble("totalAmount"));
	            o.setStatus(rs.getString("status"));
	            o.setPaymentStatus(rs.getString("payment_status"));
	            o.setCreatedAt(rs.getTimestamp("created_at"));
	            o.setUpdatedAt(rs.getTimestamp("updated_at"));
	            orders.add(o);
	        }
	    }
	    return orders;
	}

	public List<Orders> getOrdersAssignedTo(int deliveryBoyId) throws SQLException{
		// TODO Auto-generated method stub
		return null;
	}

	public void markDelivered(int orderID)  throws SQLException{
		// TODO Auto-generated method stub
		 String sql = "UPDATE orders SET status='Delivered' WHERE orderID=?";
	        try (PreparedStatement ps = conn.prepareStatement(sql)) {
	           
	            ps.setInt(1, orderID);
	            ps.executeUpdate();
	        } catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	}

	public List<Orders> getPaymentsCollectedByDeliveryBoy(int deliveryBoyId) throws SQLException{
		// TODO Auto-generated method stub
		return null;
	}
	
	

}
