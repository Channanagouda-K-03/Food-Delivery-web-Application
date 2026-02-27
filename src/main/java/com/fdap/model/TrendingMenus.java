package com.fdap.model;


import java.math.BigDecimal;

public class TrendingMenus {
    private int menuId;
    private int restaurantId;
    private String itemName;
    private BigDecimal price;
    private String description;
    private String imageUrl;

    
    public TrendingMenus() {
		// TODO Auto-generated constructor stub
	}
    
    
    public TrendingMenus(int menuId, int restaurantId, String itemName, BigDecimal price, String description,
			String imageUrl) {
		super();
		this.menuId = menuId;
		this.restaurantId = restaurantId;
		this.itemName = itemName;
		this.price = price;
		this.description = description;
		this.imageUrl = imageUrl;
	}


	// getters and setters
    public int getMenuId() { return menuId; }
    public void setMenuId(int menuId) { this.menuId = menuId; }

    public int getRestaurantId() { return restaurantId; }
    public void setRestaurantId(int restaurantId) { this.restaurantId = restaurantId; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}

