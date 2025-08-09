package com.main.java.jmm;
import java.util.ArrayList;
import java.util.List;

public class GCExample {
    public static void main(String[] args) {
        List<byte[]> memoryConsumers = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            memoryConsumers.add(new byte[1024 * 1024]); // ~1MB objects
            if (i % 10 == 0) {
                System.out.println("GC at step: " + i);
                System.gc();  // Request GC
            }
        }
    }
}
