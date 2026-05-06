package cn.org.itool.ws.framework.annotation;

import org.springframework.core.annotation.AliasFor;
import org.springframework.stereotype.Component;

import java.lang.annotation.*;

/**
 * 标识类 业务处理类
 *
 * @author 祥霸
 * @since 1.0.0
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component
public @interface Handler {

    @AliasFor(annotation = Component.class)
    String value() default "";
}
