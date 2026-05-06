package cn.org.itool.cache;

import com.alicp.jetcache.Cache;
import lombok.Setter;

public class IToolCache<K, V> {

    @Setter
    private Cache<K, V> cache;

    public V get(K key) {
        return cache.get(key);
    }


    public boolean remove(K key) {
        return cache.remove(key);
    }
}
