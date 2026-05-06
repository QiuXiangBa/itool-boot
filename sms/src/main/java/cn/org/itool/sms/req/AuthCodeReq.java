package cn.org.itool.sms.req;

import lombok.Data;

/**
 * 短信验证码请求 传输对象 DTO
 */
@Data
public class AuthCodeReq {

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 验证码长度
     */
    private Integer codeLen;

    /**
     * 自定义验证码. 如果填了。 codeLen 无效
     */
    private String authCode;

    /**
     * 自定义验证码. 如果填了。 验证码参数名
     */
    private String authCodeParamName;
}
