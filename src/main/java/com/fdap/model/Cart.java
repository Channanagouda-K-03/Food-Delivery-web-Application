package com.fdap.model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Integer, CartItem> cartItems = new HashMap<>();
    private int restaurantId;

    public void addItemToCart(int currentRestaurantId, CartItem cartItem) {
        if (cartItems.isEmpty()) {
            this.restaurantId = currentRestaurantId;
            cartItems.put(cartItem.getMenuID(), cartItem);
            System.out.println("Cart created for restaurant " + currentRestaurantId + " and item added.");
        } else if (this.restaurantId == currentRestaurantId) {
            cartItems.merge(cartItem.getMenuID(), cartItem, (existing, newItem) -> {
                existing.setQuantity(existing.getQuantity() + newItem.getQuantity());
                return existing;
            });
            System.out.println("Item added to existing cart for restaurant " + currentRestaurantId);
        } else {
            cartItems.clear();
            this.restaurantId = currentRestaurantId;
            cartItems.put(cartItem.getMenuID(), cartItem);
            System.out.println("New cart created for restaurant " + currentRestaurantId + " and item added.");
        }
    }

    public void updateCartItem(int itemId, int quantity) {
        if (cartItems.containsKey(itemId)) {
            cartItems.get(itemId).setQuantity(quantity);
            System.out.println("Updated item " + itemId + " to quantity " + quantity);
        } else {
            System.out.println("Item " + itemId + " not found in cart.");
        }
    }

    public void deleteCartItem(int itemId) {
        if (cartItems.remove(itemId) != null) {
            System.out.println("Item " + itemId + " removed from cart.");
        } else {
            System.out.println("Item " + itemId + " not found in cart.");
        }
    }

    public double getTotalAmount() {
        return cartItems.values()
            .stream()
            .mapToDouble(item -> item.getPrice() * item.getQuantity())
            .sum();
    }

    public void showCart() {
        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty.");
        } else {
            System.out.println("Cart for restaurant: " + restaurantId);
            for (CartItem item : cartItems.values()) {
                System.out.println(" - " + item.getItemName() + " (Qty: " + item.getQuantity() + ", Price: " + item.getPrice() + ")");
            }
            System.out.println("Total: ₹" + getTotalAmount());
        }
    }

    // Getters
    public Map<Integer, CartItem> getCartItems() {
        return cartItems;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void removeItem(int itemId) {
        cartItems.remove(itemId);
    }

   

    public Collection<CartItem> getItems() {
        return cartItems.values();
    }

    public void clear() {
        cartItems.clear();
    }
}
