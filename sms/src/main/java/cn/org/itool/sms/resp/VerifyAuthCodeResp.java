package cn.org.itool.sms.resp;

import lombok.Data;

@Data
public class VerifyAuthCodeResp {
    /**
     * true-成功
     */
    private boolean success;

    private String errorMsg;
}
