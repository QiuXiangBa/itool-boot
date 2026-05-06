package cn.org.itool.oss.config;

import cn.org.itool.oss.OssService;
import cn.org.itool.oss.strategy.OssStrategy;
import jakarta.annotation.Resource;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.BindException;
import java.util.List;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Configuration
@EnableConfigurationProperties({OssProperties.class})
public class OssConfig {

    @Resource
    private List<OssStrategy> ossStrategyList;

    @Resource
    private OssProperties ossProperties;

    @Bean
    public OssService ossService(){
        return new OssService(this.getSmsStrategy());
    }

    private OssStrategy getSmsStrategy(){
        for (OssStrategy ossStrategy : ossStrategyList) {
            if(ossStrategy.engin().getCode().equals(ossProperties.getEngin())){
                return ossStrategy;
            }
        }
        throw new RuntimeException("ossStrategy impl is null");
    }
}
