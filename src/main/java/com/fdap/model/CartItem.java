package com.fdap.model;

public class CartItem {
    private int menuID;
    private String itemName;
    private int quantity;
    private int price;

    public CartItem() {}

    public CartItem(int menuID, String itemName, int quantity, int price) {
        this.menuID = menuID;
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    public int getMenuID() {
        return menuID;
    }

    public void setMenuID(int menuID) {
        this.menuID = menuID;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return menuID + " " + itemName + " " + quantity + " ₹" + price;
    }
}
