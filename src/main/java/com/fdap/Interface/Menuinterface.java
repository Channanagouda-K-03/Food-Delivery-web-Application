package com.fdap.Interface;

import java.util.List;

import com.fdap.model.Menu;

public interface Menuinterface {
	List<Menu> getAllMenus();
	List<Menu> getAllMenus(int restaurantID);
	Menu getMenu(String itemName);
	Menu getMenu(int menuID);
	void addMenu(Menu menu);
	void updateMenu(Menu menu);
	void deleteMenu(String itemName);
}
