package cn.org.itool.cache.config;

import com.alicp.jetcache.anno.CacheConsts;
import com.alicp.jetcache.anno.CacheType;
import com.alicp.jetcache.anno.support.GlobalCacheConfig;
import com.alicp.jetcache.anno.support.JetCacheBaseBeans;
import com.alicp.jetcache.embedded.EmbeddedCacheBuilder;
import com.alicp.jetcache.embedded.LinkedHashMapCacheBuilder;
import com.alicp.jetcache.redis.RedisCacheBuilder;
import com.alicp.jetcache.support.Fastjson2KeyConvertor;
import com.alicp.jetcache.support.FastjsonKeyConvertor;
import com.alicp.jetcache.support.JavaValueDecoder;
import com.alicp.jetcache.support.JavaValueEncoder;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.util.Pool;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@Configuration
@EnableConfigurationProperties(value = {
        IToolCacheProperties.class
})
@Import(JetCacheBaseBeans.class)
@Slf4j
public class IToolCacheConfig {

    @Resource
    private IToolCacheProperties iToolCacheProperties;

    public static CacheType cacheType = CacheType.LOCAL;

    @Bean
    @ConditionalOnProperty(prefix = "i-tool.cache", name = "cache-type", havingValue = "REMOTE")
    public GlobalCacheConfig configRemote(){
        log.info("IToolCacheConfig::configRemote");

        Map localBuilders = new HashMap();
        EmbeddedCacheBuilder localBuilder = LinkedHashMapCacheBuilder
                .createLinkedHashMapCacheBuilder()
                .keyConvertor(FastjsonKeyConvertor.INSTANCE);
        localBuilders.put(CacheConsts.DEFAULT_AREA, localBuilder);

        GlobalCacheConfig globalCacheConfig = new GlobalCacheConfig();
        globalCacheConfig.setLocalCacheBuilders(localBuilders);

        Map remoteBuilders = new HashMap();
        GenericObjectPoolConfig pc = new GenericObjectPoolConfig();
        pc.setMinIdle(iToolCacheProperties.getRedis().getPoolConfig().getMinIdle());
        pc.setMaxIdle(iToolCacheProperties.getRedis().getPoolConfig().getMaxIdle());
        pc.setMaxTotal(iToolCacheProperties.getRedis().getPoolConfig().getMaxTotal());

        Pool<Jedis> pool;
        if(StringUtils.isBlank(iToolCacheProperties.getRedis().getPassword())){
            pool = new JedisPool(
                    pc,
                    iToolCacheProperties.getRedis().getHost(),
                    iToolCacheProperties.getRedis().getPort(),
                    iToolCacheProperties.getRedis().getTimeOut(),
                    (String)null,
                    iToolCacheProperties.getRedis().getDatabase()
            );
        }else {
            pool = new JedisPool(
                    pc,
                    iToolCacheProperties.getRedis().getHost(),
                    iToolCacheProperties.getRedis().getPort(),
                    iToolCacheProperties.getRedis().getTimeOut(),
                    iToolCacheProperties.getRedis().getPassword(),
                    iToolCacheProperties.getRedis().getDatabase()
            );
        }



        RedisCacheBuilder remoteCacheBuilder = RedisCacheBuilder.createRedisCacheBuilder()
                .keyConvertor(Fastjson2KeyConvertor.INSTANCE)
                .valueEncoder(JavaValueEncoder.INSTANCE)
                .valueDecoder(JavaValueDecoder.INSTANCE)
                .broadcastChannel(iToolCacheProperties.getRedis().getBroadcastChannel())
                .jedisPool(pool);
        remoteBuilders.put(CacheConsts.DEFAULT_AREA, remoteCacheBuilder);
        cacheType = CacheType.REMOTE;
        globalCacheConfig.setRemoteCacheBuilders(remoteBuilders);

        globalCacheConfig.setStatIntervalMinutes(15);
        return globalCacheConfig;
    }

    @Bean
    @ConditionalOnProperty(prefix = "i-tool.cache", name = "cache-type", havingValue = "LOCAL", matchIfMissing = true)
    public GlobalCacheConfig configLocal(){
        log.info("IToolCacheConfig::configLocal");
        Map localBuilders = new HashMap();
        EmbeddedCacheBuilder localBuilder = LinkedHashMapCacheBuilder
                .createLinkedHashMapCacheBuilder()
                .keyConvertor(FastjsonKeyConvertor.INSTANCE);
        localBuilders.put(CacheConsts.DEFAULT_AREA, localBuilder);
        GlobalCacheConfig globalCacheConfig = new GlobalCacheConfig();
        globalCacheConfig.setLocalCacheBuilders(localBuilders);
        Map remoteBuilders = new HashMap();
        globalCacheConfig.setRemoteCacheBuilders(remoteBuilders);

        globalCacheConfig.setStatIntervalMinutes(15);
        return globalCacheConfig;
    }
}
