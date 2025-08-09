package com.main.java.jmm.cache.referancequeue;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class WeakCacheWithQueue<K, V> {
    private final Map<K, WeakReferenceWithKey<K, V>> cache = new ConcurrentHashMap<>();
    private final ReferenceQueue<V> refQueue = new ReferenceQueue<>();

    public void put(K key, V value) {
        cleanup();
        WeakReferenceWithKey<K, V> ref = new WeakReferenceWithKey<>(key, value, refQueue);
        cache.put(key, ref);
    }

    public V get(K key) {
        WeakReference<V> ref = cache.get(key);
        return (ref == null) ? null : ref.get();
    }

    private void cleanup() {
        WeakReferenceWithKey<K, V> ref;
        while ((ref = (WeakReferenceWithKey<K, V>) refQueue.poll()) != null) {
            cache.remove(ref.key);
        }
    }

    private static class WeakReferenceWithKey<K, V> extends WeakReference<V> {
        private final K key;

        public WeakReferenceWithKey(K key, V referent, ReferenceQueue<? super V> q) {
            super(referent, q);
            this.key = key;
        }
    }
}
