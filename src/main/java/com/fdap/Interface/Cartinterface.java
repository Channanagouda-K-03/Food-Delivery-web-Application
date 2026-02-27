package com.fdap.Interface;

import com.fdap.model.CartItem;

public interface Cartinterface {
	void addItemToCart(CartItem cartItem);
	void updateCartItem(int menuID,int quantity);
	void deleteCartItem(int menuID);
}
