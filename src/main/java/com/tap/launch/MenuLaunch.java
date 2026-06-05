package com.tap.launch;

import java.util.List;
import java.util.Scanner;

import com.tap.daoImp.MenuDAOImp;
import com.tap.model.Menu;
import com.tap.model.Restaurant;

public class MenuLaunch {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the MenuId:");
//        int menu_id = sc.nextInt();
//        System.out.println("Enter the RestaurantId:");
//        int restaurant_id = sc.nextInt();
//        sc.nextLine();
//        System.out.println("Enter the ItemName:");
//        String itemName = sc.nextLine();
//        System.out.println("Enter the Description:");
//        String description = sc.nextLine();
//        System.out.println("Enter the Price:");
//        double price = sc.nextDouble();
//        System.out.println("Enter isAvailable(true/false):");
//        boolean isAvailable = sc.nextBoolean();
//        System.out.println("Enter the Ratings:");
//        double ratings = sc.nextDouble();
//        sc.nextLine();
//        System.out.println("Enter the ImagePath:");
//        String imagePath = sc.nextLine();
//        
//       Menu menu = new Menu(menu_id,restaurant_id,itemName,description,price,isAvailable,ratings,imagePath);
//       System.out.println("Enter the menuId:");
//		System.out.println("Enter the menuId to be updated:");
//       int menuId = sc.nextInt();
       MenuDAOImp menuImp= new MenuDAOImp();
      // menuImp.addMenu(menu);
//       Menu menu = menuImp.getMenu(menuId);
//       System.out.println(menu);
//       List<Menu> list= menuImp.getAllMenus();
//       System.out.println(list);
//       menu.setPrice(65);
//       menuImp.updateMenu(menu);
//       List<Menu> list= menuImp.getAllMenus();
//       System.out.println(list);
		System.out.println("Enter the menuId to be deleted:");
		int id = sc.nextInt();
		Menu menu = menuImp.getMenu(id);
		if (menu != null) {
		    menuImp.deleteMenu(menu);
		} else {
		    System.out.println("No menu found with ID " + id);
		}
	}

}
