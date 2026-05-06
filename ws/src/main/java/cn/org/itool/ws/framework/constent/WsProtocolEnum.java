package cn.org.itool.ws.framework.constent;

import lombok.Getter;

/**
 * @author 祥霸
 * @since 1.0.0
 */
public enum WsProtocolEnum {
    /** 自定义 */
    BIZ(0),

    /** pomelo*/
    POMELO(1),
    ;

    @Getter
    private final Integer code;

    WsProtocolEnum(Integer code) {
        this.code = code;
    }
}
