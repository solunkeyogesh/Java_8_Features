package com.main.java.jmm.cache.soft;
public class SoftCacheTest {
    public static void main(String[] args) throws InterruptedException {
        SoftCache<String, byte[]> cache = new SoftCache<>();

        // Put large object (10 MB)
        cache.put("image1", new byte[10_000_000]);

        System.out.println("✅ Before GC: " + (cache.get("image1") != null));

        // Suggest GC
        System.gc();

        Thread.sleep(100); // Give GC time

        System.out.println("⚠️ After GC: " + (cache.get("image1") != null));
    }
}
