package com.fdap.Impl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fdap.model.Offer;
import com.fdap.util.DB_Connections;

public class OffersImpl {
    private Connection conn;

    public OffersImpl() {
		// TODO Auto-generated constructor stub
	}
    
    public OffersImpl(Connection conn) {
        this.conn = DB_Connections.getConnection();
    }

    
    
    
    public void addOffer(Offer offer) throws SQLException {
        String sql = "INSERT INTO offers (code, description, discount_percent, max_discount, min_order_value, active) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, offer.getCode());
            ps.setString(2, offer.getDescription());
            ps.setInt(3, offer.getDiscountPercent());
            ps.setBigDecimal(4, offer.getMaxDiscount());
            ps.setBigDecimal(5, offer.getMinOrderValue());
            ps.setBoolean(6, offer.isActive());
            ps.executeUpdate();
        }
    }
    
    
    public void addOffer2(Offer offer) throws SQLException {
        String sql = "INSERT INTO offers (title, description, discount_percent, valid_until, restaurant_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DB_Connections.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, offer.getTitle());
            ps.setString(2, offer.getDescription());
            ps.setInt(3, offer.getDiscountPercent());
            ps.setString(4, offer.getValidUntil());
            ps.setInt(5, offer.getRestaurantId());
            ps.executeUpdate();
        }
    }
    
    public List<Offer> getActiveOffers() throws SQLException {
        List<Offer> offers = new ArrayList<>();
        String sql = "SELECT * FROM offers WHERE active = 1 AND min_order_value >= 500.00";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Offer offer = new Offer();
                offer.setOfferId(rs.getInt("offer_id"));
                offer.setCode(rs.getString("code"));
                offer.setDescription(rs.getString("description"));
                offer.setDiscountPercent(rs.getInt("discount_percent"));
                offer.setMaxDiscount(rs.getBigDecimal("max_discount"));
                offer.setMinOrderValue(rs.getBigDecimal("min_order_value"));
                offer.setActive(rs.getBoolean("active"));
                offers.add(offer);
            }
        }
        return offers;
    }

    public List<Offer> getActiveOffers(BigDecimal cartTotal) throws SQLException {
        List<Offer> offers = new ArrayList<>();
        String sql = "SELECT * FROM offers WHERE active = 1 AND min_order_value <= ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, cartTotal);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Offer offer = new Offer();
                offer.setOfferId(rs.getInt("offer_id"));
                offer.setCode(rs.getString("code"));
                offer.setDescription(rs.getString("description"));
                offer.setDiscountPercent(rs.getInt("discount_percent"));
                offer.setMaxDiscount(rs.getBigDecimal("max_discount"));
                offer.setMinOrderValue(rs.getBigDecimal("min_order_value"));
                offer.setActive(rs.getBoolean("active"));
                offers.add(offer);
            }
        }
        return offers;
    }
    
    public List<Offer> getOffersByRestaurantAdmin(int restaurantAdminId) {
        List<Offer> list = new ArrayList<>();
        String sql = "SELECT * FROM offers WHERE restaurant_id=?";
        try (Connection conn = DB_Connections.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, restaurantAdminId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Offer o = new Offer();
                o.setOfferId(rs.getInt("offer_id"));
                o.setTitle(rs.getString("title"));
                o.setDescription(rs.getString("description"));
                o.setDiscountPercent(rs.getInt("discount_percent"));
                o.setValidUntil(rs.getString("valid_until"));
                o.setRestaurantId(rs.getInt("restaurant_id"));
                list.add(o);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

	public List<Offer> getOffersByRestaurant(int restaurantId) throws SQLException{
		List<Offer> offers = new ArrayList<>();
		String sql = "SELECT * FROM offers WHERE restaurantId=?";
		try (PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, restaurantId);
			ResultSet rs = ps.executeQuery();
			 while (rs.next()) {
	                Offer offer = new Offer();
	                offer.setOfferId(rs.getInt("offer_id"));
	                offer.setCode(rs.getString("code"));
	                offer.setDescription(rs.getString("description"));
	                offer.setDiscountPercent(rs.getInt("discount_percent"));
	                offer.setMaxDiscount(rs.getBigDecimal("max_discount"));
	                offer.setMinOrderValue(rs.getBigDecimal("min_order_value"));
	                offer.setActive(rs.getBoolean("active"));
	                offers.add(offer);
	            }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
}



