package cn.org.itool.ws.framework.listener;

import cn.hutool.core.collection.CollectionUtil;
import cn.org.itool.ws.framework.event.CloseEvent;
import cn.org.itool.ws.framework.event.OpenEvent;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WsListenerHandel {

    @Resource
    private List<WsListener> listenerList;

    /**
     * 开启WS链接
     *
     * @param event 开启事件
     */
    public void onOpen(OpenEvent event){
        if(CollectionUtil.isEmpty(listenerList)){
            return;
        }
        for (WsListener wsListener : listenerList) {
            wsListener.onOpen(event);
        }

    }

    /**
     * 关闭WS链接
     *
     * @param event 关闭事件
     */
    public void onClose(CloseEvent event){
        if(CollectionUtil.isEmpty(listenerList)){
            return;
        }
        for (WsListener wsListener : listenerList) {
            wsListener.onClose(event);
        }
    }
}
