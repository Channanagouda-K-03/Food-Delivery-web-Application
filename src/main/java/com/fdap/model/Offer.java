
package com.fdap.model;

import java.math.BigDecimal;

public class Offer {
    private int offerId;
    private int restaurantId;
    private String code;
    private String description;
    private int discountPercent;
    private BigDecimal maxDiscount;
    private BigDecimal minOrderValue;
    private boolean active;
    private String title;
    private String validUntil;
    public Offer() {
		// TODO Auto-generated constructor stub
	}
    
    public Offer(int offerId, int restaurantId,String code, String description, int discountPercent, BigDecimal maxDiscount,
			BigDecimal minOrderValue, boolean active,String title,String validUntil) {
		super();
		this.offerId = offerId;
		this.restaurantId=restaurantId;
		this.code = code;
		this.description = description;
		this.discountPercent = discountPercent;
		this.maxDiscount = maxDiscount;
		this.minOrderValue = minOrderValue;
		this.active = active;
		this.title=title;
		this.validUntil=validUntil;
	}
	// Getters and Setters
    public int getOfferId() { return offerId; }
    public void setOfferId(int offerId) { this.offerId = offerId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(int discountPercent) { this.discountPercent = discountPercent; }

    public BigDecimal getMaxDiscount() { return maxDiscount; }
    public void setMaxDiscount(BigDecimal maxDiscount) { this.maxDiscount = maxDiscount; }

    public BigDecimal getMinOrderValue() { return minOrderValue; }
    public void setMinOrderValue(BigDecimal minOrderValue) { this.minOrderValue = minOrderValue; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    
    public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getValidUntil() {
		return validUntil;
	}

	public void setValidUntil(String validUntil) {
		this.validUntil = validUntil;
	}

	
	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	@Override
    public String toString() {
    	return offerId+" "+restaurantId+" "+code+" "+description+" "+discountPercent+" "+maxDiscount+" "+minOrderValue+" "+active+" "+title+" "+validUntil;
    }
}
