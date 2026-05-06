package cn.org.itool.ws;

import cn.org.itool.ws.component.AESComponent;
import cn.org.itool.ws.constant.WsEnums;
import cn.org.itool.ws.framework.config.WsProperties;
import cn.org.itool.ws.framework.utils.ObjectJsonUtil;
import cn.org.itool.ws.pojo.Auth;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class WsService {

    @Resource
    private WsProperties wsProperties;

    @Resource
    private AESComponent aesComponent;

    /**
     * 获取ws连接地址
     */
    public <T extends Auth> String getWsUrl(T auth) throws Exception {
        if(Objects.isNull(auth)){
            throw new RuntimeException("auth must not be null");
        }

        String authJson = ObjectJsonUtil.toJson(auth);

        String protocol = WsEnums.LinkProtocol.getProtocol(wsProperties.getLinkProtocol());
        return protocol + "://" + wsProperties.getHost() + ":" + wsProperties.getPort() + wsProperties.getPath() + "?auth=" + aesComponent.encrypt(authJson);
    }
}
