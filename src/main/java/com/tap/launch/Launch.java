package com.tap.launch;
import java.util.List;
import java.util.Scanner;

import com.tap.daoImp.UserDAOImp;
import com.tap.model.User;


public class Launch {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter the id:");
//		int id = sc.nextInt();
//		sc.nextLine();
//		System.out.println("Enter the name:");
//		String name = sc.nextLine();
//		System.out.println("Enter the username:");
//		String username = sc.nextLine();
//		System.out.println("Enter the password:");
//		String password = sc.nextLine();
//		System.out.println("Enter the email:");
//		String email = sc.nextLine();
//		System.out.println("Enter the phonenumber:");
//		String phoneNumber = sc.nextLine();
//		System.out.println("Enter the Address:");
//		String address = sc.nextLine();
//		System.out.println("Enter the role:");
//		String role = sc.nextLine();
//		
//		User user= new User(id,name,username,password,email,phoneNumber,address,role);
//		
//		UserDAOImp imp1= new UserDAOImp();
//		
//		imp1.addUser(user);
//		System.out.println("Enter the id to be updated:");
//		int id = sc.nextInt();
		//UserDAOImp imp1 = new UserDAOImp();
//		User user= imp1.getUser(id);
//        user.setPassword("9515");
//        
//        imp1.updateUser(user);
//		System.out.println("Enter the id to be deleted:");
//		int id = sc.nextInt();
		UserDAOImp imp1 = new UserDAOImp();
//		User user= imp1.getUser(id);
//		imp1.deleteUser(user);
		List<User> list= imp1.getAllUsers();
		for(User x:list) {
			System.out.println(x);
		}
	}

}
