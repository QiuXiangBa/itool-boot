package cn.org.itool.ws.framework.netty.message;

import lombok.Data;

import java.io.Serializable;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Data
public class BizWsPackage  implements Serializable {

    public static final byte HAND_SHAKE = 0B00000001;
    public static final byte HAND_SHAKE_AC = 0B00000010;
    public static final byte HEART_BEAT = 0B00000011;
    public static final byte DATA = 0B00000100;

    /**
     * 0x01-客户端到服务器的握手请求以及服务器到客户端的握手响应
     * 0x02-客户端到服务器的握手ack
     * 0x03-心跳包
     * 0x04-数据包
     * 0x05-服务器主动断开连接通知
     */
    byte type;

    /**
     * 数据
     */
    Object body;
}
