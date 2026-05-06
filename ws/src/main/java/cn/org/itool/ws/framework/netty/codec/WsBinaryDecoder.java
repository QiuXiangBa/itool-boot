package cn.org.itool.ws.framework.netty.codec;

import cn.org.itool.ws.framework.protocol.service.ProtocolService;
import cn.org.itool.ws.framework.ws.WsServer;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.handler.codec.http.websocketx.BinaryWebSocketFrame;
import lombok.extern.log4j.Log4j2;

import java.util.List;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Log4j2
public class WsBinaryDecoder extends MessageToMessageDecoder<BinaryWebSocketFrame> {

    private final static ProtocolService PROTOCOL_SERVICE = WsServer.PROTOCOL_SERVICE;

    @Override
    protected void decode(ChannelHandlerContext ctx, BinaryWebSocketFrame binaryWebSocketFrame, List<Object> in) {
        // 解析数据
        PROTOCOL_SERVICE.decode(null, binaryWebSocketFrame.content(), in);
    }

}
