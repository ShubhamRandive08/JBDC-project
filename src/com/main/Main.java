package com.main;
import java.util.ArrayList;
import com.controller.UserController;
import com.userdata.User;
import com.service.UserService;
public class Main {
	public static void main(String[] args) {
		String msg = null;
		UserController controller = new UserController();
		User ur1 = new User(1, "Pranav", "Pranav@08");
		User ur2 = new User(2, "Sumit", "Sumit@08");
		User ur3 = new User(3, "Suarabh", "Saurabh@08");
		User ur4 = new User(4, "Sujay", "Sujay@08");
		User ur5 = new User(5, "Sadanand", "Sadanand@08");
		
		ArrayList<User> user = new ArrayList<User>();
		user.add(ur1);
		user.add(ur2);
		user.add(ur3);
		user.add(ur4);
		user.add(ur5);
		
//		System.out.println(controller.insertFiveUserAtATime(user));
		
		for(User u : user) {
//			System.out.println("ID : " + u.getId() + "\nUsername : " + u.getUsername() + "\nPassword : " + u.getPassword() + "\n -------------------------------------------------");
			msg = controller.insertFiveUserAtATime(u);
			System.out.println(msg);
		}
		
		
		
//		System.out.println(controller.insertFiveUserAtATime(u));
	}
}
