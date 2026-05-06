package cn.org.itool.ws.pojo;

import lombok.Data;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Data
public class BizMessage<T> {
    private int code;

    private T msg;
}
