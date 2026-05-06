package cn.org.itool.sms.constant;

import lombok.Getter;

public enum SmsEnginEnums {

    /**
     * 云信
     */
    YUN_XIN(1),

    /**
     * 阿里云
     */
    ALI_YUN(2),


    /**
     * 腾讯云
     */
    TENCENT_YUN(3)

    ;

    SmsEnginEnums(Integer code) {
        this.code = code;
    }

    @Getter
    private final Integer code;


}
