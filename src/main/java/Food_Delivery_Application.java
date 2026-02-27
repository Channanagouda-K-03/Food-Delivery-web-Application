import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.fdap.Impl.RestaurantinterfaceImpl;
import com.fdap.model.Restaurant;

public class Food_Delivery_Application {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the userID");
//		int userID=sc.nextInt();
//		System.out.println("Enter the name");
//		String name=sc.next();
//		System.out.println("Enter the username");
//		String userName=sc.next();
//		System.out.println("Enter the password");
//		String password=sc.next();
//		System.out.println("Enter the email");
//		String email=sc.next();
//		System.out.println("Enter the phone number");
//		String phoneNumber=sc.next();
//		System.out.println("Enter the address");
//		String address=sc.next();
//		System.out.println("Enter the role");
//		String role=sc.next();
//		
//		User user=new User(userID,name,userName,password,email,phoneNumber,address,role,null,null);
		// UserinterfaceImpl impl=new UserinterfaceImpl();
//		int res=impl.addUser(user);
//		System.out.println(res);
//		
//		User user=impl.getUser(userName);
//		System.out.println(user);
//		

//		DB_Connections db=new DB_Connections();
//		db.getConnection();

//		System.out.print("Enter the id");
//		int restaurantID = sc.nextInt();
//		System.out.print("Enter the name");
//		String Name = sc.next();
//		System.out.print("Enter the addressRestaurant");
//		String address = sc.next();
//		System.out.print("Enter the phoneNumber");
//		String phoneNumber = sc.next();
//		System.out.print("Enter the cuisineType");
//		String cuisineType = sc.next();
//		sc.nextLine();
//		System.out.print("Enter the adminUserID");
//		int adminUserID = sc.nextInt();
//		System.out.print("Enter the rating");
//		int rating = sc.nextInt();
//		System.out.print("Active or Not");
//		boolean isActive = sc.nextBoolean();

//		Restaurant restaurant = new Restaurant(restaurantID, Name, address, phoneNumber, cuisineType,
//				adminUserID, rating, isActive);
		
		
		RestaurantinterfaceImpl impl1 = new RestaurantinterfaceImpl();
		try {
			List<Restaurant> list=impl1.searchRestaurants("Shanti Sagara");
			for (Restaurant restaurant : list) {
				System.out.println(restaurant);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//impl1.addRestaurant(restaurant);
		//String Name="Truffles";
//		Restaurant rest = impl1.getRestaurant(Name);
//		System.out.println(rest);
//		
//		String url=rest.getImagePath();
//		System.out.println(url);
//
		//rest.setAddressRes("pavada");
		//impl1.updateRestaurant(rest);
		//System.out.print(rest);
		//impl1.deleteRestaurant(restaurantID);
//		List<Restaurant> rests = impl1.getAllRestaurants();
//		for (Restaurant r : rests) {
//			System.out.println(r);
//		}
		
		
//		System.out.print("Enter the menuid");
//		int mid=sc.nextInt();
		
//		
//		System.out.print("Enter the itemname");
//		String itemname=sc.next();
//		
		
		
//		System.out.print("Enter the price");
//		int price=sc.nextInt();
//		System.out.print("Available or Not");
//		boolean available=sc.nextBoolean();
//		System.out.print("Enter the ratings");
//		int ratings=sc.nextInt();
		
		//Menu menu=new Menu(mid,itemname,price,available,ratings);
		
		
		//MenuinterfaceImpl impl2=new MenuinterfaceImpl();
		
		
		//impl2.addMenu(menu);
		
		//String itemName="Cheeseburger";
		//Menu res=impl2.getMenu(itemName);
//		res.setPrice(80);
		//System.out.print(res);
//		int restID=1;
//		
//		List<Menu> res=impl2.getAllMenus(restID);
//		for(Menu i:res) {
//			System.out.println(i);
//		}
//	
		//Menu menu=new Menu();
//		try {
//			List<Menu> lists=impl2.getTopPicks();
//			
//			for(Menu list:lists) {
//				System.out.println(list);
//			}
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		Connection conn = DB_Connections.getConnection();
//		OffersImpl off=new OffersImpl(conn);
//		try {
//			List<Offer> list=off.getActiveOffers();
//			for (Offer offer : list) {
//				System.out.println(offer);
//			}
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
//		try {
//			List<Menu> lists=impl2.searchMenus("Nagarjuna");
//			for (Menu menu2 : lists) {
//				System.out.println(menu2);
//			}
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
	}

}
