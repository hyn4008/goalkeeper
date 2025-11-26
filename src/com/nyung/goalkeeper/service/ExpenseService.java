package com.nyung.goalkeeper.service;

import java.sql.Date;
import java.util.List;

import com.nyung.goalkeeper.dao.ExpenseDao;
import com.nyung.goalkeeper.dto.ExpenseDto;

public class ExpenseService {

	static ExpenseDao expenseDao = new ExpenseDao();
	
	public List<ExpenseDto> selectByPeriod(Integer user_id, Date startDt, Date endDt) {
		return expenseDao.selectByPeriod(user_id, startDt, endDt);
	}

	public int insertExpense(Integer user_id, Date dt, double amount, int category_id, String memo) {
		return expenseDao.insertExpense(user_id, dt, amount, category_id, memo);
	}
	
	public List<ExpenseDto> selectAll(Integer user_id) {
		return expenseDao.selectAll(user_id);
	}

	public int updateExpense(ExpenseDto expense) {
		return expenseDao.updateExpense(expense);
	}

	public int deleteExpense(Integer user_id, Integer expense_id) {
		return expenseDao.deleteExpense(user_id, expense_id);
	}

	public boolean checkUser(Integer user_id, Integer expense_id) {
		return expenseDao.checkUser(user_id, expense_id);
	}

}
