package cn.org.itool.sms.req;

import lombok.Data;

/**
 * 验证短信验证码请求 dto
 */
@Data
public class VerifyAuthCodeReq {

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 验证码
     */
    private String authCode;
}
