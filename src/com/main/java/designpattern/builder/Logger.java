package com.main.java.designpattern.builder;

public class Logger {

	private static final Logger instance = new Logger();

	private Logger() {
		if (instance != null) {
			throw new RuntimeException("Use getLogger() method to get the single instance");
		}

	}

	public static Logger getLogger() {
		return instance;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return new CloneNotSupportedException();
	}

}
