package cn.org.itool.ws.framework.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Data
@ConfigurationProperties(prefix = "i-tool.ws")
public class WsProperties {

    /**
     * 服务器侦探端口
     */
    private int port = 3010;

    /**
     * netty处理线程数
     */
    private int nettyThread = 2;

    /**
     * 处理业务的核心线程数
     */
    private int serviceCoreThreads = 10;

    /**
     * 处理业务任务的队列最大长度
     */
    private int serviceQueueCapacity = 500;

    /**
     * 没有接收到消息开始心跳时间
     */
    private int idleSec = 60;

    /**
     * 没有接收到消息关闭连接时间
     */
    private int idlCloseSec = 900;

    private String path = "/ws";

    /**
     * 心跳包时间: 单位秒
     */
    private Integer heartbeat = 2;

    /**
     * http探测地址
     */
    private String httpHeartbeatPath = "/";

    /**
     * 数据协议: 0-自定义; 1-pomelo
     *
     */
    private Integer protocol = 0;


    /**
     * 通信协议: 0-wss; 1-ws
     */
    private Integer linkProtocol = 0;

    /**
     * ws连接域名
     */
    private String host = "127.0.0.1";

    /**
     * AES 密钥
     */
    private String aesKey = "t@MDQmbGYx3X#VEq";

    /**
     * ws 广播消息topic
     */
    public String broadcastTopic ="cn.org.itool.sys.ws.broadcast.message.default";

    /**
     * ws 关闭广播消息topic
     */
    public String broadcastCloseTopic ="cn.org.itool.sys.ws.broadcast.close.message.default";

    /**
     * ws rpc 调用userId 的 head名
     */
    public String rpcUserIdHeadName="itool-uid";
}
