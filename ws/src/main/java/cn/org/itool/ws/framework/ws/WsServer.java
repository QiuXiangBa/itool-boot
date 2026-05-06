package cn.org.itool.ws.framework.ws;

import cn.hutool.core.thread.GlobalThreadPool;
import cn.org.itool.ws.framework.config.WsProperties;
import cn.org.itool.ws.framework.listener.WsListenerHandel;
import cn.org.itool.ws.framework.netty.NettyServer;
import cn.org.itool.ws.framework.protocol.factory.ProtocolServiceFactory;
import cn.org.itool.ws.framework.protocol.service.ProtocolService;
import cn.org.itool.ws.framework.ws.command.CommandHandlerMethodRegistry;
import cn.org.itool.ws.service.WsMethodInvokeAspectService;
import cn.org.itool.ws.service.impl.ValidationService;
import cn.org.itool.ws.template.AuthTemplate;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StopWatch;

import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Slf4j
@Service
public class WsServer {

    @Resource
    private ValidationService validationService;

    @Resource
    private List<WsMethodInvokeAspectService> wsMethodInvokeAspectServiceList;

    public static CommandHandlerMethodRegistry METHOD_REGISTRY;

    public static AuthTemplate AUTH_TEMPLATE;

    public static WsListenerHandel WS_LISTENER_HANDEL;

    public static ProtocolService PROTOCOL_SERVICE;

    public static Integer PROTOCOL;

    public static WsProperties WS_PROPERTIES;

    public static ObjectMapper OBJECT_MAPPER;

    @Resource
    private WsProperties wsProperties;

    @Resource
    private CommandHandlerMethodRegistry commandHandlerMethodRegistry;

    private ObjectMapper objectMapper;

    @Resource
    private WsListenerHandel wsListenerHandel;

    private NettyServer nettyServer;

    @Resource
    private AuthTemplate authTemplate;

    public static ValidationService VALIDATOR;

    public static List<WsMethodInvokeAspectService> METHOD_INVOKE_ASPECT_SERVICE;

    @PostConstruct
    private void init() {
        log.info("init WsServer");

        objectMapper = JsonMapper.builder()
                .configure(MapperFeature.DEFAULT_VIEW_INCLUSION, false)
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, true)
                .configure(SerializationFeature.WRITE_DURATIONS_AS_TIMESTAMPS, true)
                .build();
        objectMapper.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));

        WS_PROPERTIES = wsProperties;
        METHOD_REGISTRY = commandHandlerMethodRegistry;
        PROTOCOL = wsProperties.getProtocol();
        AUTH_TEMPLATE = this.authTemplate;
        WS_LISTENER_HANDEL = this.wsListenerHandel;
        PROTOCOL_SERVICE = ProtocolServiceFactory.getInstance(PROTOCOL);
        VALIDATOR = validationService;
        METHOD_INVOKE_ASPECT_SERVICE = wsMethodInvokeAspectServiceList;
    }

    public void start() {
        OBJECT_MAPPER = objectMapper;

        GlobalThreadPool.execute(()->{
            StopWatch stopWatch = new StopWatch();
            stopWatch.start();
            nettyServer = new NettyServer(wsProperties.getPort());
            nettyServer.run();
            stopWatch.stop();
            log.info("WS started on port {} with path '{}'", wsProperties.getPort(), wsProperties.getPath());
            log.info("Started WS in {} ms ", stopWatch.getTotalTime(TimeUnit.MILLISECONDS));

        });
    }

    public void stop() {
        if(Objects.nonNull(nettyServer)) {
            try {
                nettyServer.stop();
            }catch (Exception e) {
                log.error("e:", e);
            }

        }
    }
}
