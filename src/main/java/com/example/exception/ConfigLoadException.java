package com.example.exception;

public class ConfigLoadException extends RuntimeException {

	private static final long serialVersionUID = -7392821947505700907L;

	public ConfigLoadException(String message, Throwable cause) {
		super(message, cause);

	}

}
