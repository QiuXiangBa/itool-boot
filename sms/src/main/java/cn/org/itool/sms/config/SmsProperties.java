package cn.org.itool.sms.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "i-tool.sms")
@Data
public class SmsProperties {

    /**
     * appKey
     */
    private String appKey;

    /**
     * appSecret
     */
    private String appSecret;

    /**
     * 短信验证码模板id
     */
    private String authCodeTemplateId;

    /**
     * sdk app id (腾讯云)
     */
    private String sdkAppId;

    /**
     * 签名名
     */
    private String signName;

    /**
     * 1-云信; 2-阿里云; 3-腾讯云
     */
    private Integer engin;


    /**
     * 行为验证码引擎: 1-易盾
     */
    private Integer behaviorEngin;

    /**
     * 验证码id
     */
    private String behaviorCaptchaId;

    /**
     * 密钥对id
     */
    private String behaviorSecretId;
    /**
     * 密钥对key
     */
    private String behaviorSecretKey;
}
