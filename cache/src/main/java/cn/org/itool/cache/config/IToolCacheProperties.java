package cn.org.itool.cache.config;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.annotation.Order;

@Data
@ConfigurationProperties(
        prefix = "i-tool.cache"
)
@Slf4j
public class IToolCacheProperties {

    private IToolCacheRemoteProperties redis;

    /**
     * 缓存类型：REMOTE-redis; LOCAL-本地
     */
    private String cacheType = "LOCAL";

    @Data
    public static class IToolCacheRemoteProperties{
        private String host = "127.0.0.1";
        private Integer port = 6379;
        private Integer timeOut = 5000;
        private String password = "";
        private Integer database = 12;
        private String broadcastChannel = "i-tool.cache";
        private IToolCacheRemotePoolConfigProperties poolConfig = new IToolCacheRemotePoolConfigProperties();

        @Data
        public static class IToolCacheRemotePoolConfigProperties{
            private Integer minIdle = 5;
            private Integer maxIdle = 20;
            private Integer maxTotal = 50;
        }
    }
}
