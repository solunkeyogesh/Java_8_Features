package com.main.java.designpattern.builder;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public enum AppLogger {
	INSTANCE; // Singleton instance

	private static final String LOG_FILE = "application.log";

	public void log(String message) {
		try (FileWriter fw = new FileWriter(LOG_FILE, true)) {
			fw.write(LocalDateTime.now() + " - " + message + System.lineSeparator());
			System.out.println("Logged: " + message);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
