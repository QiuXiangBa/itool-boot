package cn.org.itool.ws.template;

import cn.org.itool.ws.service.WsLoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Objects;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Component
public class WsLoginTemplate {

    private final WsLoginService wsLoginService;

    public WsLoginTemplate(@Autowired(required = false) WsLoginService wsLoginService) throws Exception {
        if(Objects.isNull(wsLoginService)){
            throw new Exception("IOC容器中没有 cn.org.itool.ws.service.WsLoginService 的 Bean 对象");
        }
        this.wsLoginService = wsLoginService;
    }

    public String getUserIdByToken(String token){
        return wsLoginService.getUserIdByToken(token);
    }
}
