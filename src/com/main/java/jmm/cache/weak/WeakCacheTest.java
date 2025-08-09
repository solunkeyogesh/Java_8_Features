package com.main.java.jmm.cache.weak;
public class WeakCacheTest {
    public static void main(String[] args) throws InterruptedException {
        WeakCache<String, byte[]> cache = new WeakCache<>();

        // Put a large object in cache
        cache.put("image1", new byte[10_000_000]);

        System.out.println("Before GC: " + cache.get("image1")); // Not null

        System.gc(); // Suggest GC to collect weakly-referenced objects

        Thread.sleep(100); // Give time to GC

        System.out.println("After GC: " + cache.get("image1")); // May be null
    }
}
//Best Practices
	//Use SoftReference instead of WeakReference if:
	//You want to keep data as long as possible and only discard when memory is low.
//
//Use ReferenceQueue if:
//You want to be notified when an object is GC'd and clean up the map.