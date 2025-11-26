package com.nyung.goalkeeper.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.nyung.goalkeeper.dto.GoalDto;
import com.nyung.goalkeeper.util.DBUtil;

public class GoalDao {

	public List<GoalDto> selectAllGoals(Integer user_id) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "SELECT * FROM goals WHERE user_id = ? ORDER BY goal_id";
		List<GoalDto> goalList = new ArrayList<>();

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setInt(1, user_id);
			rs = st.executeQuery();

			while (rs.next()) {
				GoalDto goal = makeGoal(rs);
				goalList.add(goal);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.disconnectDB(conn, st, rs);
		}

		return goalList;
	}

	private GoalDto makeGoal(ResultSet rs) {
		GoalDto goal = new GoalDto();

		try {
			goal.setGoal_id(rs.getInt("goal_id"));
			goal.setUser_id(rs.getInt("user_id"));
			goal.setStart_at(rs.getDate("start_at"));
			goal.setEnd_at(rs.getDate("end_at"));
			goal.setTarget_amount(rs.getDouble("target_amount"));
			goal.setActual_amount(rs.getDouble("actual_amount"));
			goal.setAchieved(rs.getString("achieved"));
			if (rs.getString("title") != null)
				goal.setTitle(rs.getString("title"));

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return goal;
	}

	public int insertGoal(GoalDto goal) {
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "INSERT INTO goals(user_id, title, target_amount, start_at, end_at) VALUES (?, ?, ?, ?, ?)";
		int result = 0;
		
		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setInt(1, goal.getUser_id());
			st.setString(2, goal.getTitle());
			st.setDouble(3, goal.getTarget_amount());
			st.setDate(4, goal.getStart_at());
			st.setDate(5, goal.getEnd_at());
			result = st.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.disconnectDB(conn, st, null);
		}
		
		return result;
	}

	public boolean checkUser(Integer user_id, Integer goal_id) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "SELECT COUNT(*) FROM goals WHERE user_id = ? AND goal_id = ?";
		boolean result = false;

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setInt(1, user_id);
			st.setInt(2, goal_id);
			rs = st.executeQuery();

			if (rs.next()) {
				if (rs.getInt(1) > 0)
					result = true;
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.disconnectDB(conn, st, rs);
		}

		return result;
	}

	public int updateGoal(GoalDto goal) {
		int result = 0;
		Connection conn = null;
		PreparedStatement st = null;
		StringBuffer sb = new StringBuffer("UPDATE goals SET ");
		List<Object> valueList = new ArrayList<>();

		makeStringBuffer("title", goal.getTitle(), sb, valueList);
		makeStringBuffer("target_amount", goal.getTarget_amount(), sb, valueList);
//		makeStringBuffer("start_at", goal.getStart_at(), sb, valueList);
//		makeStringBuffer("end_at", goal.getEnd_at(), sb, valueList);
		sb.deleteCharAt(sb.length() - 1); // 마지막 콤마(,) 삭제
		sb.append(" WHERE goal_id = ?");

		String sql = sb.toString();

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);

			int i = 0;
			for (; i < valueList.size(); i++) {
				st.setObject(i + 1, valueList.get(i));
			}
			st.setInt(i + 1, goal.getGoal_id());

			result = st.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.disconnectDB(conn, st, null);
		}

		return result;
	}

	private void makeStringBuffer(String colName, Object data, StringBuffer sb, List<Object> valueList) {
		if (data != null) {
			if (data instanceof String) {
				if (((String) data).equals("")) {
					return;
				}
			}
			sb.append(colName + " = ?,");
			valueList.add(data);
		}
	}

	public int deleteGoal(Integer user_id, Integer goal_id) {
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "DELETE FROM goals WHERE user_id = ? AND goal_id = ?";
		int result = 0;

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setInt(1, user_id);
			st.setInt(2, goal_id);
			result = st.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.disconnectDB(conn, st, null);
		}

		return result;
	}
}
