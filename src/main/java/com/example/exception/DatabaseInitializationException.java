package com.example.exception;

public class DatabaseInitializationException extends RuntimeException {


	private static final long serialVersionUID = 6772375858369178549L;

	public DatabaseInitializationException(String message, Throwable cause) {
		super(message, cause);

	}

}
