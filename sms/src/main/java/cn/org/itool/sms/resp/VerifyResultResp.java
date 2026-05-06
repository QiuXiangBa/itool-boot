/*
 * VerifyResult.java
 * Copyright 2021 Qunhe Tech, all rights reserved.
 * Qunhe PROPRIETARY/CONFIDENTIAL, any form of usage is subject to approval.
 */

package cn.org.itool.sms.resp;

import lombok.Data;

/**
 * @author hzzhuxiafeng
 * @version 2018-10-17
 */
@Data
public class VerifyResultResp {

    /**
     * 异常代号
     */
    private int error;
    /**
     * 错误描述信息
     */
    private String msg;
    /**
     * 二次校验结果 true:校验通过 false:校验失败
     */
    private boolean result;

    /**
     * 短信上行发送的手机号码
     * 仅限于短信上行的验证码类型
     */
    private String phone;

    /**
     * 额外字段
     */
    private String extraData;

    public VerifyResultResp() {
    }

    public static VerifyResultResp fakeFalseResult(String resp) {
        VerifyResultResp result = new VerifyResultResp();
        result.setResult(false);
        result.setError(0);
        result.setMsg(resp);
        result.setPhone("");
        return result;
    }

    public static VerifyResultResp fakeTrueResult(String resp) {
        VerifyResultResp result = new VerifyResultResp();
        result.setResult(true);
        result.setError(0);
        result.setMsg(resp);
        result.setPhone("");
        return result;
    }
}
