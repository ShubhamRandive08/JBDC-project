package com.service;
import java.util.ArrayList;

import com.dao.UserDao;
import com.userdata.User;

public class UserService {
	UserDao dao = new UserDao();
	public String insertFiveUserAtATime(User u) {
		return dao.insertFiveUserAtATime(u);
	}
}
