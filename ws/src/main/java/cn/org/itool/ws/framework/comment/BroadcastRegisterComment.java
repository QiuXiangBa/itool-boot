package cn.org.itool.ws.framework.comment;

import cn.org.itool.ws.framework.config.WsProperties;
import cn.org.itool.ws.framework.listener.BroadcastCloseMessageListener;
import cn.org.itool.ws.framework.listener.BroadcastMessageListener;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;
import org.springframework.stereotype.Component;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Lazy(false)
@Component
public class BroadcastRegisterComment {

    @Resource
    private WsProperties wsProperties;

    @Resource
    private RedisMessageListenerContainer redisMessageListenerContainer;


    @PostConstruct
    private void init() {
        System.out.println("init BroadcastRegisterComment");

        redisMessageListenerContainer.addMessageListener(new MessageListenerAdapter(new BroadcastMessageListener()), new ChannelTopic(wsProperties.getBroadcastTopic()));
        redisMessageListenerContainer.addMessageListener(new MessageListenerAdapter(new BroadcastCloseMessageListener()), new ChannelTopic(wsProperties.getBroadcastCloseTopic()));
    }

}
