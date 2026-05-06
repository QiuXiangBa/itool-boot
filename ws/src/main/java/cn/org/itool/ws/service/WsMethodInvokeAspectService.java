package cn.org.itool.ws.service;

public interface WsMethodInvokeAspectService {

    String convertValueBefore(String router, String bodyStr);

    void before(String router, Object body);

    void after(String router, Object result);
}
