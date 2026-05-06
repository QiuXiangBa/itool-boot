package cn.org.itool.ws.framework.convert;

import cn.org.itool.ws.framework.netty.message.BizWsMessage;
import cn.org.itool.ws.framework.protocol.pomelo.Protocol;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Mapper
public interface BizWsMessageConvert {

    BizWsMessageConvert INSTANCE = Mappers.getMapper(BizWsMessageConvert.class);

    default BizWsMessage toPO(Protocol.Message vo){
        BizWsMessage  bizWsMessage = new BizWsMessage();

        return bizWsMessage;
    }
}
