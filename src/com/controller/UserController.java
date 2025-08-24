package com.controller;

import java.util.ArrayList;

import com.service.UserService;
import com.userdata.User;

public class UserController {
	UserService service = new UserService();
	
	public String insertFiveUserAtATime(User u) {
		return service.insertFiveUserAtATime(u);
	}
}
