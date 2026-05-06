package cn.org.itool.sms.config;

import cn.org.itool.sms.SmsBehaviorService;
import cn.org.itool.sms.SmsService;
import cn.org.itool.sms.strategy.SmsBehaviorStrategy;
import cn.org.itool.sms.strategy.SmsStrategy;
import jakarta.annotation.Resource;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@EnableConfigurationProperties(value = {SmsProperties.class})
@Configuration
public class SmsConfig {

    @Resource
    private SmsProperties smsProperties;

    @Resource
    private List<SmsStrategy> smsStrategyList;

    @Resource
    private List<SmsBehaviorStrategy> smsBehaviorStrategyList;

    @Bean
    public SmsService smsService(){
        return new SmsService(this.getSmsStrategy());
    }

    @Bean
    public SmsBehaviorService smsBehaviorService(){
        return new SmsBehaviorService(this.getSmsBehaviorStrategy());
    }


    private SmsStrategy getSmsStrategy(){
        for (SmsStrategy smsStrategy : smsStrategyList) {
            if (smsStrategy.engin().getCode().equals(smsProperties.getEngin())){
                return smsStrategy;
            }
        }

        return null;
    }

    private SmsBehaviorStrategy getSmsBehaviorStrategy(){
        for (SmsBehaviorStrategy smsBehaviorStrategy : smsBehaviorStrategyList) {
            if (smsBehaviorStrategy.engin().getCode().equals(smsProperties.getBehaviorEngin())){
                return smsBehaviorStrategy;
            }
        }

        return null;
    }
}
