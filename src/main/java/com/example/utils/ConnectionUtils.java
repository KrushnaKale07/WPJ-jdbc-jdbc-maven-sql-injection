package com.example.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.example.config.DatabaseConfig;
import com.example.exception.DatabaseInitializationException;

public class ConnectionUtils {
	static {

		try {
			Class.forName(DatabaseConfig.getDriverName());
		} catch (ClassNotFoundException e) {
			throw new DatabaseInitializationException("Failed to load JDBC Driver", e);
		}
	}

	private ConnectionUtils() {
	}

	public static Connection getConnection() {
		try {
			return DriverManager.getConnection(DatabaseConfig.getUrl(), DatabaseConfig.getUser(),
					DatabaseConfig.getSecret());
		} catch (SQLException e) {
			throw new DatabaseInitializationException("Failed to load JDBC Driver", e);
		}

	}
}
