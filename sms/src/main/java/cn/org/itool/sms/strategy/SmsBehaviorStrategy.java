package cn.org.itool.sms.strategy;

import cn.org.itool.sms.constant.SmsBehaviorEnginEnums;
import cn.org.itool.sms.resp.VerifyResultResp;

public interface SmsBehaviorStrategy {

    SmsBehaviorEnginEnums engin();

    VerifyResultResp verify(String validate, String user);
}
