package com.example.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import com.example.exception.ConfigLoadException;

public class DatabaseConfig {
	private static final String CONFIG_FILE_NAME = "config.properties";

	private static final String KEY_DB_DRIVER = "com.example.DB_DRIVER_NAME";
	private static final String KEY_DB_URL = "com.example.DB_URL";
	private static final String KEY_DB_USER = "com.example.DB_USER";
	private static final String KEY_DB_SECRET = "com.example.DB_SECRET";

	private static Properties properties;
	static {
		loadProperties();
		String driver = properties.getProperty(KEY_DB_DRIVER);
		String url = properties.getProperty(KEY_DB_URL);
		String user = properties.getProperty(KEY_DB_USER);
		String secret = properties.getProperty(KEY_DB_SECRET);
	}

	private static void loadProperties() {
		try (InputStream inputStream = DatabaseConfig.class.getClassLoader().getResourceAsStream(CONFIG_FILE_NAME)) {
			properties = new Properties();
			properties.load(inputStream);

		} catch (IOException e) {
			throw new ConfigLoadException("Fail to load " + CONFIG_FILE_NAME + "in classpath", null);
		}
	}

	public static String getDriverName() {
		return properties.getProperty(KEY_DB_DRIVER);
	}

	public static String getUrl() {
		return properties.getProperty(KEY_DB_URL);
	}

	public static String getUser() {
		return properties.getProperty(KEY_DB_USER);
	}

	public static String getSecret() {
		return properties.getProperty(KEY_DB_SECRET);
	}
}
