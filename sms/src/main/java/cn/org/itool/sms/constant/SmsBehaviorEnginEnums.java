package cn.org.itool.sms.constant;


import lombok.Getter;

public enum SmsBehaviorEnginEnums {

    /**
     * 易盾
     */
    DUN(1)

    ;

    SmsBehaviorEnginEnums(Integer code) {
        this.code = code;
    }

    @Getter
    private final Integer code;


}
