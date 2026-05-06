package cn.org.itool.sms;


import cn.org.itool.sms.req.AuthCodeReq;
import cn.org.itool.sms.req.VerifyAuthCodeReq;
import cn.org.itool.sms.resp.AutoCodeResp;
import cn.org.itool.sms.resp.VerifyAuthCodeResp;
import cn.org.itool.sms.strategy.SmsStrategy;

/**
 * 短信接口服务
 */
public class SmsService {

    private final SmsStrategy smsStrategy;

    public SmsService(SmsStrategy smsStrategy) {
        this.smsStrategy = smsStrategy;
    }

    /**
     * 发送短信验证码
     */
    public AutoCodeResp sendAuthCode(AuthCodeReq req){
        return smsStrategy.sendAuthCode(req);
    }


    /**
     * 验证短信验证码
     */
    public VerifyAuthCodeResp verifyAuthCode(VerifyAuthCodeReq req){
        return smsStrategy.verifyAuthCode(req);
    }
}
