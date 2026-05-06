package cn.org.itool.ws;

import cn.org.itool.ws.framework.ws.WsServer;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.SmartLifecycle;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

/**
 * @author 祥霸
 * @since 1.0.1
 */
@Slf4j
@Component
public class WsStarter implements SmartLifecycle {

    private volatile boolean running = false;

    @Resource
    private WsServer wsServer;

    @Override
    public void start() {
        log.info("Start WS init");

        running = true;

        // 执行启动逻辑
        wsServer.start();
    }

    @Override
    public void stop() {

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        log.info("Stop boot ");
        running = false;
        // 执行停止逻辑
        wsServer.stop();

        stopWatch.stop();
        log.info("Stopped boot in {} seconds", stopWatch.getTotalTimeSeconds());
    }

    @Override
    public boolean isRunning() {
        return running;
    }

    @Override
    public int getPhase() {
        return Integer.MAX_VALUE; // 设置最高优先级，保证在停止时最后执行
    }

}

