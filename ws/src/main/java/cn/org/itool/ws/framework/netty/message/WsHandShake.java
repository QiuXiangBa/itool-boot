package cn.org.itool.ws.framework.netty.message;

import lombok.Data;

import java.io.Serializable;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Data
public class WsHandShake  implements Serializable {

    /**
     * 200-成功
     * response code
     */
    private int code = 200;

    private Object messageByte;

    public WsHandShake(Object messageByte) {
        this.messageByte = messageByte;
    }
}
