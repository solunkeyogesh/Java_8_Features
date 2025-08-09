package com.main.java.base64;
import java.io.*;
import java.nio.file.*;
import java.util.Base64;

public class Decoder {
    private static final String SECRET = "MySecretKey123"; // Same key used in encoding
    private static final String INPUT_FILE = "encoded-data.txt";

    public static void main(String[] args) {
        try {
            // Read encoded Base64 content
            String encoded = new String(Files.readAllBytes(Paths.get(INPUT_FILE)));

            // Decode from Base64
            String decoded = new String(Base64.getDecoder().decode(encoded));

            // Remove secret prefix
            if (decoded.startsWith(SECRET)) {
                String originalData = decoded.substring(SECRET.length());
                System.out.println("✅ Decoded Original Data: " + originalData);
            } else {
                System.out.println("❌ Secret mismatch! Cannot decode safely.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
