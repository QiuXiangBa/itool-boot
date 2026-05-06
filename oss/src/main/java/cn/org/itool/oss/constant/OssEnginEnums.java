package cn.org.itool.oss.constant;

import lombok.Getter;

public enum OssEnginEnums {

    /**
     * 阿里云
     */
    ALI_YUN(1),


    /**
     * 腾讯云
     */
    TENCENT_YUN(2)

    ;

    OssEnginEnums(Integer code) {
        this.code = code;
    }

    @Getter
    private final Integer code;
}
