package cn.org.itool.cache.build;

import cn.org.itool.cache.config.IToolCacheConfig;
import com.alicp.jetcache.CacheLoader;
import com.alicp.jetcache.anno.CacheType;
import com.alicp.jetcache.template.QuickConfig;
import lombok.Getter;

import java.time.Duration;
import java.util.function.Function;

@Getter
public class CacheConfigBuild {
    private final String name;
    private Duration expire;
    private Duration localExpire;
    private Function<Object, Object> keyConvertor;
    private Boolean penetrationProtect;

    private CacheType cacheType;

    private CacheLoader<? extends Object, ? extends Object> loader;

    public CacheConfigBuild(String name, CacheLoader<? extends Object, ? extends Object> loader) {
        this.name = name;
        this.expire = Duration.ofHours(24);
        this.localExpire = Duration.ofHours(24);
        this.penetrationProtect = true;
        this.loader = loader;
        this.cacheType = IToolCacheConfig.cacheType;
    }


    public CacheConfigBuild expire(Duration expire) {
        this.expire = expire;
        return this;
    }

    public CacheConfigBuild localExpire(Duration localExpire) {
        this.localExpire = localExpire;
        return this;
    }

    public CacheConfigBuild keyConvertor(Function<Object, Object> keyConvertor) {
        this.keyConvertor = keyConvertor;
        return this;
    }

    public CacheConfigBuild penetrationProtect(Boolean penetrationProtect) {
        this.penetrationProtect = penetrationProtect;
        return this;
    }

    public CacheConfigBuild cacheType(CacheType cacheType){
        this.cacheType = cacheType;
        return this;
    }

    public QuickConfig build() {

        return QuickConfig.newBuilder(name)
                .expire(expire)
                .localExpire(localExpire)
                .penetrationProtect(penetrationProtect)
                .keyConvertor(keyConvertor)
                .cacheType(cacheType)
                .loader(loader)
                .build();
    }

    public static <K, V> CacheConfigBuild newBuilder(String name, CacheLoader<K, V> loader) {
        return new CacheConfigBuild(name, loader);
    }
}
