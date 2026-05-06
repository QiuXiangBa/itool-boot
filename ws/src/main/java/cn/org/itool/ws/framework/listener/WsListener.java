package cn.org.itool.ws.framework.listener;

import cn.org.itool.ws.framework.event.CloseEvent;
import cn.org.itool.ws.framework.event.OpenEvent;

/**
 * WS事件监听接口；应用逻辑通过实现该接口，管理用户WS状态
 *
 * @author 祥霸
 * @since 1.0.0
 */
public interface WsListener {

    /**
     * 开启WS链接
     *
     * @param event 开启事件
     */
    void onOpen(OpenEvent event);

    /**
     * 关闭WS链接
     *
     * @param event 关闭事件
     */
    void onClose(CloseEvent event);

}
