package cn.org.itool.demo.ws.service.impl;

import cn.org.itool.ws.framework.event.CloseEvent;
import cn.org.itool.ws.framework.event.OpenEvent;
import cn.org.itool.ws.framework.listener.WsListener;
import org.springframework.stereotype.Service;

@Service
public class BizWsListenerHandel  implements WsListener {
    @Override
    public void onClose(CloseEvent event) {
        System.out.println("<-------------------------onClose------------------------->");
    }

    @Override
    public void onOpen(OpenEvent event) {
        System.out.println("<-------------------------onOpen------------------------->");
    }
}
