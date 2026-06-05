package com.tap.launch;

import java.util.List;
import java.util.Scanner;

import com.tap.daoImp.RestaurantDAOImp;
import com.tap.model.Restaurant;

public class RestaurantLaunch {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the RestaurantId:");
//		int id = sc.nextInt();
//		sc.nextLine();
//		System.out.println("Enter the RestaurantName:");
//		String name = sc.nextLine();
//		System.out.println("Enter the RestaurantAddress:");
//		String address = sc.nextLine();
//		System.out.println("Enter the PhoneNumber:");
//		String phoneNumber = sc.nextLine();
//		System.out.println("Enter the CuisineType:");
//		String cuisineType = sc.nextLine();
//		System.out.println("Enter the AdminUserId:");
//		int adminUserId = sc.nextInt();
//		System.out.println("Enter the RestaurantRating:");
//		double rating = sc.nextDouble();
//		System.out.println("Enter Active Status:(true/false):");
//		boolean isActive = sc.nextBoolean();
//		sc.nextLine();
//		System.out.println("Enter the ImagePath:");
//		String imagePath = sc.nextLine();
//		
//		Restaurant restaurant = new Restaurant(id,name,address,phoneNumber,cuisineType,adminUserId,rating,isActive,imagePath);
		
		RestaurantDAOImp imp2= new RestaurantDAOImp();
		//imp2.addRestaurant(restaurant);
//		System.out.println("Enter the RestaurantId to be Updated:");
//		int id= sc.nextInt();
//		Restaurant restaurant = imp2.getRestaurant(id);
//		System.out.println(restaurant);
//		restaurant.setActive(false);
//		
//		imp2.updateRestaurant(restaurant);
//		System.out.println(restaurant);
		
//		List<Restaurant> list= imp2.getAllRestaurants();
//		System.out.println(list);
		System.out.println("Enter the restaurantId to be deleted:");
		int id = sc.nextInt();
		Restaurant restaurant = imp2.getRestaurant(id);
		if (restaurant != null) {
		    imp2.deleteRestaurant(restaurant);
		} else {
		    System.out.println("No restaurant found with ID " + id);
		}
	}

}
