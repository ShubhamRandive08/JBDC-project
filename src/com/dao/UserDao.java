package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.userdata.User;

import Utility.DB;

public class UserDao {
	DB db = new DB();
	Connection con = db.dataBaseConnection();
	

	// Method for insert the user at a time
	public String insertFiveUserAtATime(User u) {
		String msg = null;
		boolean isFirstCall = true;
		
		try {
			PreparedStatement pt = con.prepareStatement("insert into user values(?,?,?)");
			pt.setInt(1, u.getId());
			pt.setString(2, u.getUsername());
			pt.setString(3, u.getPassword());

			pt.executeUpdate();
			isFirstCall = false;
			msg = "5 users insert at a time succussfully";
			if (isFirstCall == true) {
				return msg;
			}

		} catch (Exception e) {
			e.getStackTrace();
		}

		
		return "";
	
	}
}
