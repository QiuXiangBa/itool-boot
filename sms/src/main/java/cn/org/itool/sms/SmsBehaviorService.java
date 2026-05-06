package cn.org.itool.sms;

import cn.org.itool.sms.resp.VerifyResultResp;
import cn.org.itool.sms.strategy.SmsBehaviorStrategy;

public class SmsBehaviorService {

    private final SmsBehaviorStrategy smsBehaviorStrategy;

    public SmsBehaviorService(SmsBehaviorStrategy smsBehaviorStrategy) {
        this.smsBehaviorStrategy = smsBehaviorStrategy;
    }

    public VerifyResultResp verify(String validate, String user){
        return smsBehaviorStrategy.verify(validate, user);
    }
}
