package cn.org.itool.ws.constant;

import lombok.Getter;

import java.util.Objects;

public interface WsEnums {

    /**
     * 通信协议: 0-wss; 1-ws
     */
    enum LinkProtocol{
        WSS(0, "wss"),
        WS(1, "ws"),
        ;

        @Getter
        private final Integer code;

        @Getter
        private final String protocol;

        LinkProtocol(Integer code, String protocol) {
            this.code = code;
            this.protocol = protocol;
        }

        public static String getProtocol(Integer code) {
            if(Objects.isNull(code)){
                return "wss";
            }
            for(LinkProtocol linkProtocol : LinkProtocol.values()){
                if(linkProtocol.code.equals(code)){
                    return linkProtocol.getProtocol();
                }
            }
            return "wss";
        }
    }
}
