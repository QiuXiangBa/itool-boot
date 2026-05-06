package cn.org.itool.open.config;

import cn.org.itool.open.interceptor.WapSignInterceptor;
import jakarta.annotation.Resource;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Configuration
@EnableConfigurationProperties({OpenProperties.class})
public class OpenConfig implements WebMvcConfigurer {

    @Resource
    private OpenProperties openProperties;

    @Bean
    public WapSignInterceptor getWapSignInterceptor() {
        return new WapSignInterceptor();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(getWapSignInterceptor()).addPathPatterns("/**")
                .excludePathPatterns(openProperties.getExcludePath());
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("*") // 允许所有来源访问，也可以指定特定的来源：如 "http://localhost:8080"
                .allowedMethods("GET", "POST", "PUT", "DELETE") // 允许所有请求方法
                .allowedHeaders("*") // 允许所有请求头
//                .allowCredentials(true) // 允许发送凭据（如 cookies）
                .maxAge(3600); // 预检请求的有效期，单位为秒
    }
}
