package com.example.main;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;

import com.example.utils.ConnectionUtils;

public class Program {
	public static void main(String[] args) {
		final String username = "sandeep_kulange";
		// final String password = "Sandeep@2026#";
		final String password = "' OR '1'='1";
		final String SELECT_SQL = "SELECT * FROM login_credentials WHERE user_name='" + username + "' AND secret='"
				+ password + "'";
		// final String SELECT_SQL = SELECT * FROM login_credentials WHERE
		// user_name='sandeep_kulange' AND secret='' OR '1'='1'";
		try (Connection connection = ConnectionUtils.getConnection();
				Statement statement = connection.createStatement();
				ResultSet rs = statement.executeQuery(SELECT_SQL)) {
			while (rs.next()) {
				Integer id = rs.getInt("id");
				String email = rs.getString("email");
				Integer active = rs.getInt("active");
				Timestamp createdTimestamp = rs.getTimestamp("created_at");
				Timestamp updatedTimestamp = rs.getTimestamp("updated_at");

				System.out.printf("%-5d%-30s%-5d%-30s%-30s\n", id, email, active, createdTimestamp, updatedTimestamp);
			}

		} catch (SQLException ex) {
			ex.printStackTrace();
		}
	}
}
