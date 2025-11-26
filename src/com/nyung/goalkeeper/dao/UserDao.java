package com.nyung.goalkeeper.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.nyung.goalkeeper.util.DBUtil;

public class UserDao {

	// 1. 로그인
	// -> 입력받은 ID가 존재하는지, 존재한다면 입력받은 비밀번호와 일치하는지 검사
	public Integer login(String id, String password) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "SELECT user_id, password FROM users WHERE login_id = ?";

		Integer curUserId = null;
		String curPassword = null;

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setString(1, id);
			rs = st.executeQuery();

			if (rs.next()) {
				curUserId = rs.getInt("user_id");
				curPassword = rs.getString("password");
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.disconnectDB(conn, st, rs);
		}

		if (curUserId != null && password.equals(curPassword))
			return curUserId;

		return null;
	}

	// 2. ID 중복 체크
	// -> 입력받은 ID가 기존에 존재하는 ID와 중복되는지 검사
	public int checkId(String id) {
		Connection conn = null;
		PreparedStatement st = null;
		ResultSet rs = null;
		String sql = "SELECT 1 FROM dual WHERE EXISTS (SELECT 1 FROM users WHERE login_id = ?)";
		int isExist = 0; // 중복 ID 존재 여부

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setString(1, id);
			rs = st.executeQuery();

			if (rs.next()) {
				isExist = rs.getInt(1);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.disconnectDB(conn, st, rs);
		}

		return isExist;
	}

	// 3. 회원가입
	public int signUp(String id, String password, String name) {
		Connection conn = null;
		PreparedStatement st = null;
		String sql = "INSERT INTO users(login_id, password, user_name) VALUES (?, ?, ?)";
		int isOk = 0;  // insert 성공 여부

		try {
			conn = DBUtil.connectDB();
			st = conn.prepareStatement(sql);
			st.setString(1, id);
			st.setString(2, password);
			st.setString(3, name);

			isOk = st.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			DBUtil.disconnectDB(conn, st, null);
		}

		return isOk;
	}

}