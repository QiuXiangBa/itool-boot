package cn.org.itool.redis.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = "i-tool.redis")
@Data
public class IToolRedisProperties {

    /**
     * 开启事务支持
     */
    private Boolean enableTransactionSupport;
}
