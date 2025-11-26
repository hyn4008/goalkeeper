package com.nyung.goalkeeper.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.nyung.goalkeeper.dto.ExpenseDto;
import com.nyung.goalkeeper.util.DBUtil;

import lombok.NonNull;

public class ExpenseDao {

	// 기간별 지출 내역 조회
	public List<ExpenseDto> selectByPeriod(Integer user_id, Date startDt, Date endDt) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "SELECT * FROM expenses JOIN categories using (category_id) WHERE user_id = ? and record_date >= ? and record_date < ? ORDER BY expense_id";
		List<ExpenseDto> expenseList = new ArrayList<>();

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setInt(1, user_id);
			st.setDate(2, startDt);
			st.setDate(3, endDt);
			rs = st.executeQuery();

			while (rs.next()) {
				ExpenseDto expense = makeExpense(rs);
				expenseList.add(expense);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.disconnectDB(conn, st, rs);
		}

		return expenseList;
	}

	private ExpenseDto makeExpense(ResultSet rs) {
		ExpenseDto expense = new ExpenseDto();

		try {
			expense.setExpense_id(rs.getInt("expense_id"));
			expense.setUser_id(rs.getInt("user_id"));
			expense.setCategory_id(rs.getInt("category_id"));
			expense.setCategory_name(rs.getString("category_name"));
			expense.setRecord_date(rs.getDate("record_date"));
			expense.setAmount(rs.getDouble("amount"));
			if (rs.getString("memo") != null)
				expense.setMemo(rs.getString("memo"));

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return expense;
	}

	// 지출 내역 저장
	public int insertExpense(Integer user_id, Date dt, double amount, int category_id, String memo) {
		int result = 0;
		Connection conn = null;
		PreparedStatement st = null;
		if (memo.equals(""))
			memo = null;
		String sql = "INSERT INTO expenses(user_id, record_date, amount, category_id, memo) VALUES (?, ?, ?, ?, ?)";

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setInt(1, user_id);
			st.setDate(2, dt);
			st.setDouble(3, amount);
			st.setInt(4, category_id);
			st.setString(5, memo != "" ? memo : null);
			result = st.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.disconnectDB(conn, st, null);
		}

		return result;
	}

	// 모든 지출 기록 조회
	public List<ExpenseDto> selectAll(Integer user_id) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "SELECT * FROM expenses JOIN categories using (category_id) WHERE user_id = ? ORDER BY expense_id";
		List<ExpenseDto> expenseList = new ArrayList<>();

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setInt(1, user_id);
			rs = st.executeQuery();

			while (rs.next()) {
				ExpenseDto expense = makeExpense(rs);
				expenseList.add(expense);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.disconnectDB(conn, st, rs);
		}

		return expenseList;
	}

	public int updateExpense(ExpenseDto expense) {
		int result = 0; // sql문 실행 결과 업데이트 되는 행의 개수
		Connection conn = null;
		PreparedStatement st = null;
		StringBuffer sb = new StringBuffer("UPDATE expenses SET ");
		List<Object> valueList = new ArrayList<>();

		makeStringBuffer("record_date", expense.getRecord_date(), sb, valueList);
		makeStringBuffer("amount", expense.getAmount(), sb, valueList);
		makeStringBuffer("category_id", expense.getCategory_id(), sb, valueList);
		makeStringBuffer("memo", expense.getMemo(), sb, valueList);
		sb.deleteCharAt(sb.length() - 1); // 마지막 콤마(,) 삭제
		sb.append(" WHERE expense_id = ?");

		String sql = sb.toString();

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);

			int i = 0;
			for (; i < valueList.size(); i++) {
				st.setObject(i + 1, valueList.get(i));
			}
			st.setInt(i + 1, expense.getExpense_id());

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

	// 사용자가 해당 지출 내역의 소유자인지 검사
	public boolean checkUser(Integer user_id, int expense_id) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "SELECT COUNT(*) FROM expenses WHERE user_id = ? AND expense_id = ?";
		boolean result = false;

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setInt(1, user_id);
			st.setInt(2, expense_id);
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

	public int deleteExpense(Integer user_id, Integer expense_id) {
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "DELETE FROM expenses WHERE user_id = ? AND expense_id = ?";
		int result = 0;

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setInt(1, user_id);
			st.setInt(2, expense_id);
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