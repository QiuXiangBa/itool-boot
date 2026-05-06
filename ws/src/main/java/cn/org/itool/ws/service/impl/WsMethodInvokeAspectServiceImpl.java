package cn.org.itool.ws.service.impl;

import cn.org.itool.ws.service.WsMethodInvokeAspectService;
import org.springframework.stereotype.Service;

@Service
public class WsMethodInvokeAspectServiceImpl implements WsMethodInvokeAspectService {

    /**
     * 转换前处理消息
     * @param bodyStr 消息内容
     * @param router 路由地址
     * @return 处理后的内容
     */
    @Override
    public String convertValueBefore(String router, String bodyStr) {
        return bodyStr;
    }

    @Override
    public void before(String router, Object body) {
    }

    @Override
    public void after(String router, Object result) {

    }
}
