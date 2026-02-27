package com.fdap.model;

import java.sql.Timestamp;




public class OrderDelivery {
	private int delivery_id;
    private int order_id;
    private int customerID;
    private int restaurantID;
    private String eta;
    private int delivery_agent_id;
    private Timestamp updated_at;
    private String delivery_status;
    private String deliveryAddress;
    private double totalAmount;

    public OrderDelivery() {
		// TODO Auto-generated constructor stub
	}
    
    
    public OrderDelivery(int delivery_id, int order_id, int customerID, int restaurantID, String eta,
			int delivery_agent_id, Timestamp updated_at, String delivery_status, String deliveryAddress,
			double totalAmount) {
		super();
		this.delivery_id = delivery_id;
		this.order_id = order_id;
		this.customerID = customerID;
		this.restaurantID = restaurantID;
		this.eta = eta;
		this.delivery_agent_id = delivery_agent_id;
		this.updated_at = updated_at;
		this.delivery_status = delivery_status;
		this.deliveryAddress = deliveryAddress;
		this.totalAmount = totalAmount;
	}


	@Override
	public String toString() {
		return "OrderDelivery [orderId=" + order_id + ", customerId=" + customerID + ", restaurantId=" + restaurantID
				+ ", deliveryBoyId=" + delivery_agent_id + ", status=" + delivery_status + ", deliveryAddress=" + deliveryAddress
				+ ", totalAmount=" + totalAmount + "]";
	}
	public OrderDelivery(int orderId, int customerId, int restaurantId, int deliveryBoyId, String status,
			String deliveryAddress, double totalAmount) {
		super();
		this.order_id = orderId;
		this.customerID = customerId;
		this.restaurantID = restaurantId;
		this.delivery_agent_id = deliveryBoyId;
		this.delivery_status = status;
		this.deliveryAddress = deliveryAddress;
		this.totalAmount = totalAmount;
	}
	
	
	
	public int getDelivery_id() {
		return delivery_id;
	}


	public void setDelivery_id(int delivery_id) {
		this.delivery_id = delivery_id;
	}


	public int getOrder_id() {
		return order_id;
	}


	public void setOrder_id(int order_id) {
		this.order_id = order_id;
	}


	public int getCustomerID() {
		return customerID;
	}


	public void setCustomerID(int customerID) {
		this.customerID = customerID;
	}


	public int getRestaurantID() {
		return restaurantID;
	}


	public void setRestaurantID(int restaurantID) {
		this.restaurantID = restaurantID;
	}


	public String getEta() {
		return eta;
	}


	public void setEta(String eta) {
		this.eta = eta;
	}


	public int getDelivery_agent_id() {
		return delivery_agent_id;
	}


	public void setDelivery_agent_id(int delivery_agent_id) {
		this.delivery_agent_id = delivery_agent_id;
	}


	public Timestamp getUpdated_at() {
		return updated_at;
	}


	public void setUpdated_at(Timestamp updated_at) {
		this.updated_at = updated_at;
	}


	public String getDelivery_status() {
		return delivery_status;
	}


	public void setDelivery_status(String delivery_status) {
		this.delivery_status = delivery_status;
	}


	public int getOrderId() {
        return order_id;
    }
    public void setOrderId(int orderId) {
        this.order_id = orderId;
    }
    public int getCustomerId() {
        return customerID;
    }
    public void setCustomerId(int customerId) {
        this.customerID = customerId;
    }
    public int getRestaurantId() {
        return restaurantID;
    }
    public void setRestaurantId(int restaurantId) {
        this.restaurantID = restaurantId;
    }
    public int getDeliveryBoyId() {
        return delivery_agent_id;
    }
    public void setDeliveryBoyId(int deliveryBoyId) {
        this.delivery_agent_id = deliveryBoyId;
    }
    public String getStatus() {
        return delivery_status;
    }
    public void setStatus(String status) {
        this.delivery_status = status;
    }
    public String getDeliveryAddress() {
        return deliveryAddress;
    }
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }
    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
