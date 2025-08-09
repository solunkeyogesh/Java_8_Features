package com.main.java.jmm.cache.weak;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class WeakCache<K, V> {
    private final Map<K, WeakReference<V>> cache = new ConcurrentHashMap<>();

    public void put(K key, V value) {
        cache.put(key, new WeakReference<>(value));
    }

    public V get(K key) {
        WeakReference<V> ref = cache.get(key);
        if (ref == null) return null;
        return ref.get(); // May return null if GC has removed it
    }

    public int size() {
        return cache.size();
    }
}
