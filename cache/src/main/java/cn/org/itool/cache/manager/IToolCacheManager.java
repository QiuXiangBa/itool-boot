package cn.org.itool.cache.manager;

import cn.org.itool.cache.IToolCache;
import cn.org.itool.cache.build.CacheConfigBuild;
import cn.org.itool.cache.config.IToolQuickConfig;
import com.alicp.jetcache.Cache;
import com.alicp.jetcache.CacheLoader;
import com.alicp.jetcache.CacheManager;
import com.alicp.jetcache.template.QuickConfig;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;

import java.util.function.Function;

public class IToolCacheManager {

    @Resource
    private CacheManager cacheManager;

    /**
     * @param name 缓存名
     * @param loader 加载缓存function
     */
    public <K, V> IToolCache<K, V> getOrCreateCache(String name, CacheLoader<K, V> loader) {
        QuickConfig qc = CacheConfigBuild.newBuilder(name, loader).build();
        Cache<K, V> cache = this.cacheManager.getOrCreateCache(qc);
        IToolCache<K, V> iToolCache = new IToolCache<>();
        iToolCache.setCache(cache);
        return iToolCache;
    }
    /**
     * @param name 缓存名
     * @param loader 加载缓存function
     * @param keyConvertor keyConvertor
     */
    public <K, V> IToolCache<K, V> getOrCreateCache(String name, CacheLoader<K, V> loader, Function<K, Object> keyConvertor) {
        QuickConfig qc = CacheConfigBuild.newBuilder(name, loader).build();
        Cache<K, V> cache = this.cacheManager.getOrCreateCache(qc);
        cache.config().setKeyConvertor(keyConvertor);

        IToolCache<K, V> iToolCache = new IToolCache<>();
        iToolCache.setCache(cache);
        return iToolCache;
    }

    /**
     * @param iqc 缓存配置信息
     */
    public <K, V> IToolCache<K, V> getOrCreateCache(IToolQuickConfig iqc){
        QuickConfig qc;
        if(StringUtils.isNotBlank(iqc.getArea())){
            qc = QuickConfig.newBuilder(iqc.getName(), iqc.getArea())
                    .expire(iqc.getExpire())
                    .localExpire(iqc.getLocalExpire())
                    .localLimit(iqc.getLocalLimit())
                    .cacheType(iqc.getCacheType())
                    .syncLocal(iqc.getSyncLocal())
                    .keyConvertor(iqc.getKeyConvertor())
                    .valueEncoder(iqc.getValueEncoder())
                    .valueDecoder(iqc.getValueDecoder())
                    .cacheNullValue(iqc.getCacheNullValue())
                    .useAreaInPrefix(iqc.getUseAreaInPrefix())
                    .penetrationProtect(iqc.getPenetrationProtect())
                    .penetrationProtectTimeout(iqc.getPenetrationProtectTimeout())
                    .refreshPolicy(iqc.getRefreshPolicy())
                    .build();
        } else {
            qc = QuickConfig.newBuilder(iqc.getName())
                    .expire(iqc.getExpire())
                    .localExpire(iqc.getLocalExpire())
                    .localLimit(iqc.getLocalLimit())
                    .cacheType(iqc.getCacheType())
                    .syncLocal(iqc.getSyncLocal())
                    .keyConvertor(iqc.getKeyConvertor())
                    .valueEncoder(iqc.getValueEncoder())
                    .valueDecoder(iqc.getValueDecoder())
                    .cacheNullValue(iqc.getCacheNullValue())
                    .useAreaInPrefix(iqc.getUseAreaInPrefix())
                    .penetrationProtect(iqc.getPenetrationProtect())
                    .penetrationProtectTimeout(iqc.getPenetrationProtectTimeout())
                    .refreshPolicy(iqc.getRefreshPolicy())
                    .build();
        }

        Cache<K, V> cache = this.cacheManager.getOrCreateCache(qc);
        IToolCache<K, V> iToolCache = new IToolCache<>();
        iToolCache.setCache(cache);
        return iToolCache;
    }
}
