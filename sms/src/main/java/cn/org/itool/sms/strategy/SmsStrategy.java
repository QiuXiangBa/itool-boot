package cn.org.itool.sms.strategy;

import cn.org.itool.sms.constant.SmsEnginEnums;
import cn.org.itool.sms.req.AuthCodeReq;
import cn.org.itool.sms.req.VerifyAuthCodeReq;
import cn.org.itool.sms.resp.AutoCodeResp;
import cn.org.itool.sms.resp.VerifyAuthCodeResp;

public interface SmsStrategy {

    SmsEnginEnums engin();

    /**
     * 发送短信验证码
     */
    AutoCodeResp sendAuthCode(AuthCodeReq dto);


    /**
     * 验证短信验证码
     */
    VerifyAuthCodeResp verifyAuthCode(VerifyAuthCodeReq dto);
}
