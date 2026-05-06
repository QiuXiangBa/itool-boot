package cn.org.itool.ws.framework.netty.channel;

import io.netty.buffer.ByteBufUtil;
import io.netty.channel.*;
import io.netty.handler.codec.http.*;

import static io.netty.handler.codec.http.HttpMethod.HEAD;
import static io.netty.handler.codec.http.HttpResponseStatus.*;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@ChannelHandler.Sharable
public class HttpHeartBeatHandler extends SimpleChannelInboundHandler<FullHttpRequest> {

    private final String path;

    public HttpHeartBeatHandler(String path) {
        this.path = path;
    }
    @Override
    protected void channelRead0(ChannelHandlerContext ctx, FullHttpRequest req) {
        // Handle a bad request.
        if (!req.decoderResult().isSuccess()) {
            sendHttpResponse(ctx, req, new DefaultFullHttpResponse(req.protocolVersion(), BAD_REQUEST,
                    ctx.alloc().buffer(0)));
            return;
        }
        // Allow only HEAD methods.
        if (!HEAD.equals(req.method())) {
            sendHttpResponse(ctx, req, new DefaultFullHttpResponse(req.protocolVersion(), FORBIDDEN,
                    ctx.alloc().buffer(0)));
            return;
        }
        if (path.equals(req.uri())){
            FullHttpResponse res = new DefaultFullHttpResponse(req.protocolVersion(), OK, ctx.alloc().buffer(0));
            ByteBufUtil.writeUtf8(res.content(), OK.toString());
            HttpUtil.setContentLength(res, res.content().readableBytes());
            sendHttpResponse(ctx, req, res);
        }else{
            sendHttpResponse(ctx, req, new DefaultFullHttpResponse(req.protocolVersion(), NOT_FOUND,
                    ctx.alloc().buffer(0)));
        }


    }

    private  void sendHttpResponse(ChannelHandlerContext ctx, FullHttpRequest req, FullHttpResponse res) {
        HttpResponseStatus responseStatus = res.status();
        if (responseStatus.code() != 200) {
            ByteBufUtil.writeUtf8(res.content(), responseStatus.toString());
            HttpUtil.setContentLength(res, res.content().readableBytes());
        }
        // Send the response and close the connection if necessary.
        boolean keepAlive = HttpUtil.isKeepAlive(req) && responseStatus.code() == 200;
        HttpUtil.setKeepAlive(res, keepAlive);
        ChannelFuture future = ctx.writeAndFlush(res);
        if (!keepAlive) {
            future.addListener(ChannelFutureListener.CLOSE);
        }
    }
}
