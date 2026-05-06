package cn.org.itool.ws.framework.config;

import cn.org.itool.ws.framework.ws.command.CommandHandlerMethodRegistry;
import cn.org.itool.ws.framework.ws.command.impl.DefaultCommandHandlerMethodRegistry;
import cn.org.itool.ws.framework.ws.command.impl.RestControllerRegistry;
import cn.org.itool.ws.framework.ws.group.WsChannelGroup;
import cn.org.itool.ws.framework.ws.group.WsDefaultChannelGroup;
import io.netty.util.concurrent.GlobalEventExecutor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@ConditionalOnClass(io.netty.bootstrap.ServerBootstrap.class)
@EnableConfigurationProperties(WsProperties.class)
@Configuration(proxyBeanMethods = false)
public class WsConfigure {

    @Configuration(proxyBeanMethods = false)
    public static class CommonsConfigure {

        @Bean
        @ConditionalOnMissingBean(WsChannelGroup.class)
        public WsChannelGroup wsChannelGroup(){
            return new WsDefaultChannelGroup(GlobalEventExecutor.INSTANCE);
        }


        @Bean
        public CommandHandlerMethodRegistry commandHandlerMethodRegistry(){
            return new DefaultCommandHandlerMethodRegistry();
//            return new RestControllerRegistry();
        }
    }
}
