package cn.org.itool.sms.resp;

import lombok.Data;

/**
 * 短信验证码返回 传输对象 DTO
 */
@Data
public class AutoCodeResp {

    /**
     * true-成功
     */
    private boolean success;

    private String errorMsg;

    /**
     * 请求序号。有短信API返回， 一般用于查询短信
     */
    private String serialNo;

    /**
     * 此次发送的验证码
     */
    private String  authCode;
}
