package com.main.java.base64;
import java.io.*;
import java.nio.file.*;
import java.util.Base64;

public class Encoder {
    private static final String SECRET = "MySecretKey123"; // Salt or shared secret
    private static final String DATA = "Confidential message to be encoded!";
    private static final String OUTPUT_FILE = "encoded-data.txt";

    public static void main(String[] args) {
        try {
            // Combine secret with actual data
            String saltedData = SECRET + DATA;

            // Encode using Base64
            String encoded = Base64.getEncoder().encodeToString(saltedData.getBytes());

            // Write to file in project directory
            Path path = Paths.get(OUTPUT_FILE);
            Files.write(path, encoded.getBytes());

            System.out.println("✅ Data encoded and written to: " + path.toAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
