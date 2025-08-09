package com.main.java.jmm.cache.referancequeue;
public class TestWeakCacheWithQueue {
    public static void main(String[] args) throws InterruptedException {
        WeakCacheWithQueue<String, byte[]> cache = new WeakCacheWithQueue<>();

        cache.put("data", new byte[10_000_000]);

        System.out.println("✅ Before GC: " + (cache.get("data") != null));

        System.gc();
        Thread.sleep(100); // Give GC time

        System.out.println("⚠️ After GC: " + (cache.get("data") != null));
    }
}
