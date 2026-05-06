package cn.org.itool.sms.resp;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

/**
 * 云信短信通用返回
 */
@Data
public class YunXinSmsCommonResp<T> {

    /**
     * 响应码。 200： 表示成功
     */
    private Integer code;

    /**
     * 响应消息。 当code!=200 时候。 错误信息
     */
    @JsonAlias("desc")
    private String msg;

    /**
     * 特定请求的返回 obj
     */
    private T obj;
}
