package com.nyung.goalkeeper.service;

import com.nyung.goalkeeper.dao.UserDao;

public class UserService {

	static UserDao userDao = new UserDao();
	
	public Integer login(String id, String password) {
		return userDao.login(id, password);
	}

	public int checkId(String id) {
		return userDao.checkId(id);
	}

	public int signUp(String id, String password, String name) {
		return userDao.signUp(id, password, name);
	}

}
