package com.nyung.goalkeeper.service;

import java.util.List;

import com.nyung.goalkeeper.dao.GoalDao;
import com.nyung.goalkeeper.dto.GoalDto;

public class GoalService {
	
	GoalDao goalDao = new GoalDao();

	public List<GoalDto> selectAllGoals(Integer user_id) {
		return goalDao.selectAllGoals(user_id);
	}

	public int insertGoal(GoalDto goal) {
		return goalDao.insertGoal(goal);
	}

	public boolean checkUser(Integer user_id, Integer goal_id) {	
		return goalDao.checkUser(user_id, goal_id);
	}

	public int updateGoal(GoalDto goal) {
		return goalDao.updateGoal(goal);
	}

	public int deleteGoal(Integer user_id, Integer goal_id) {
		return goalDao.deleteGoal(user_id, goal_id);
	}

}
