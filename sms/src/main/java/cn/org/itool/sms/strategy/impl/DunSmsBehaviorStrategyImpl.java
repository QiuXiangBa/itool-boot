package cn.org.itool.sms.strategy.impl;

import cn.hutool.http.HttpUtil;
import cn.org.itool.common.utils.ObjectJsonUtil;
import cn.org.itool.sms.config.SmsProperties;
import cn.org.itool.sms.constant.SmsBehaviorEnginEnums;
import cn.org.itool.sms.resp.VerifyResultResp;
import cn.org.itool.sms.strategy.SmsBehaviorStrategy;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
@Service
public class DunSmsBehaviorStrategyImpl implements SmsBehaviorStrategy {

    private static final String VERIFY_API = "http://c.dun.163yun.com/api/v2/verify"; // verify接口地址
    private static final String VERSION = "v2";

    @Resource
    private SmsProperties smsProperties;


    @Override
    public SmsBehaviorEnginEnums engin() {
        return SmsBehaviorEnginEnums.DUN;
    }

    /**
     * 二次验证
     *
     * @param validate 验证码组件提交上来的NECaptchaValidate值
     * @param user     用户
     */
    @Override
    public VerifyResultResp verify(String validate, String user) {

        if (StringUtils.isEmpty(validate) || validate.equals("null")) {
            return VerifyResultResp.fakeFalseResult("validate data is empty");
        }
        user = (user == null) ? "" : user; // bugfix:如果user为null会出现签名错误的问题
        Map<String, Object> params = new HashMap<>();
        params.put("captchaId", smsProperties.getBehaviorCaptchaId());
        params.put("validate", validate);
        params.put("user", user);
        // 公共参数
        params.put("secretId", smsProperties.getBehaviorSecretId());
        params.put("version", VERSION);
        params.put("timestamp", String.valueOf(System.currentTimeMillis()));
        params.put("nonce", String.valueOf(ThreadLocalRandom.current().nextInt()));
        // 计算请求参数签名信息
        String signature = sign(smsProperties.getBehaviorSecretKey(), params);
        params.put("signature", signature);
        String resp = "";
        Instant start = Instant.now();
        try {
            resp = HttpUtil.post(VERIFY_API, params);
        } catch (Exception e) {
            log.error("DunSmsBehaviorStrategyImpl#verify | ", e);
        }
        long timeElapsed = Duration.between(start, Instant.now()).toMillis();
        log.info("DunSmsBehaviorStrategyImpl#verify | verify rtt {}", timeElapsed);
        return verifyRet(resp);
    }

    /**
     * 生成签名信息
     *
     * @param secretKey 验证码私钥
     * @param params    接口请求参数名和参数值map，不包括signature参数名
     */
    private String sign(String secretKey, Map<String, Object> params) {
        String[] keys = params.keySet().toArray(new String[0]);
        Arrays.sort(keys);
        StringBuilder sb = new StringBuilder();
        for (String key : keys) {
            sb.append(key).append(params.get(key));
        }
        sb.append(secretKey);
        return DigestUtils.md5Hex(sb.toString().getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 验证返回结果<br>
     * 1. 当易盾服务端出现异常或者返回异常时，优先使用返回true的结果，反之阻塞用户的后序操作<br>
     * 2. 如果想修改为返回false结果。可以调用VerifyResult.fakeFalseResult(java.lang.String)函数
     */
    private VerifyResultResp verifyRet(String resp) {
        if (StringUtils.isEmpty(resp)) {
            return VerifyResultResp.fakeTrueResult("return empty response");
        }
        try {
            return ObjectJsonUtil.fromJson(resp, VerifyResultResp.class);
        } catch (Exception ex) {
            log.error("DunSmsBehaviorStrategyImpl#verifyRet | ", ex);
            return VerifyResultResp.fakeTrueResult(resp);
        }
    }
}
