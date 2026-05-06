package cn.org.itool.sms.strategy.impl;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.digest.DigestAlgorithm;
import cn.hutool.crypto.digest.Digester;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.org.itool.common.utils.ObjectJsonUtil;
import cn.org.itool.sms.config.SmsProperties;
import cn.org.itool.sms.constant.SmsEnginEnums;
import cn.org.itool.sms.req.AuthCodeReq;
import cn.org.itool.sms.req.VerifyAuthCodeReq;
import cn.org.itool.sms.resp.AutoCodeResp;
import cn.org.itool.sms.resp.VerifyAuthCodeResp;
import cn.org.itool.sms.resp.YunXinSmsCommonResp;
import cn.org.itool.sms.strategy.SmsStrategy;
import com.fasterxml.jackson.core.type.TypeReference;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


/**
 * 云信短信服务的实现.
 * <a href="https://doc.yunxin.163.com/sms/docs/jg2NDEyMzI?platform=server">云信短信服务文档</a>
 *
 * @author 祥霸
 * @version 1.0.0
 */
@Slf4j
@Service
public class YunXinSmsStrategyImpl implements SmsStrategy {

    @Override
    public SmsEnginEnums engin() {
        return SmsEnginEnums.YUN_XIN;
    }

    /**
     * 校验验证码请求 url
     */
    private static final String VERIFY_CODE_URL = "https://api.netease.im/sms/verifycode.action";


    /**
     * 发送验证码请求 url
     */
    private static final String SEND_CODE_URL = "https://api.netease.im/sms/sendcode.action";


    @Resource
    private SmsProperties smsProperties;

    /**
     * 发送短信验证码
     */
    public AutoCodeResp sendAuthCode(AuthCodeReq dto) {
        Map<String, String> headMap = this.buildYunXinReqHeaders();
        Map<String, Object> formMap = new HashMap<>();
        formMap.put("templateid", smsProperties.getAuthCodeTemplateId());
        formMap.put("mobile", dto.getMobile());
        formMap.put("codeLen", String.valueOf(dto.getCodeLen()));

        HttpRequest request = HttpUtil.createPost(SEND_CODE_URL);
        request.headerMap(headMap, false);
        request.form(formMap);

        AutoCodeResp respDTO = new AutoCodeResp();
        try {
            HttpResponse response = request.execute();
            String body = response.body();
            log.info("YunXinSmsStrategyImpl#sendAuthCode | mobile:{} | codeLen:{} | templateId:{} | body:{}", dto.getMobile(), dto.getCodeLen(), smsProperties.getAuthCodeTemplateId(), body);
            YunXinSmsCommonResp<String> commonResp = ObjectJsonUtil.fromJson(body, new TypeReference<YunXinSmsCommonResp<String>>() {});

            if (Objects.isNull(commonResp)) {
                respDTO.setErrorMsg("发送短信验证码失败:02，请联系工作人员");
            } else {
                if(Objects.equals(200, commonResp.getCode())){
                    respDTO.setSuccess(true);
                    respDTO.setAuthCode(commonResp.getObj());
                    respDTO.setSerialNo(commonResp.getMsg());
                    return respDTO;
                }else {
                    respDTO.setErrorMsg("发送短信验证码失败:03，" + commonResp.getMsg() + "，请联系工作人员");
                }
            }

        }catch (Exception e){
            respDTO.setErrorMsg("发送短信验证码失败:01，请联系工作人员");
            log.error("YunXinSmsStrategyImpl#sendAuthCode | ", e);
        }
        return respDTO;
    }

    /**
     * 验证短信验证码
     */
    public VerifyAuthCodeResp verifyAuthCode(VerifyAuthCodeReq dto) {
        VerifyAuthCodeResp resp = new VerifyAuthCodeResp();
        Map<String, String> headMap = this.buildYunXinReqHeaders();
        Map<String, Object> params = new HashMap<>();
        params.put("mobile", dto.getMobile());
        params.put("code", dto.getAuthCode());
        try {
            HttpRequest request = HttpUtil.createPost(VERIFY_CODE_URL);
            request.headerMap(headMap, false);
            request.form(params);
            String body = request.execute().body();
            log.info("YunXinSmsStrategyImpl#verifyAuthCode | mobile:{} | code:{} | body:{}", dto.getMobile(), dto.getAuthCode(), body);
            YunXinSmsCommonResp<String> commonResp = ObjectJsonUtil.fromJson(body, new TypeReference<YunXinSmsCommonResp<String>>() {
            });
            if (Objects.isNull(commonResp)) {
                resp.setErrorMsg("验证短信验证码失败:02，请联系工作人员");
            } else {
                if (Objects.equals(200, commonResp.getCode())) {
                    resp.setSuccess(true);
                } else {
                    resp.setErrorMsg("验证短信验证码失败:03，请联系工作人员");
                }
            }
        } catch (Exception e) {
            resp.setErrorMsg("验证短信验证码失败:01，请联系工作人员");
            log.error("YunXinSmsStrategyImpl#verifyAuthCode | ", e);
        }
        return resp;
    }


    /**
     * 构建云信的请求头
     */
    public Map<String,String> buildYunXinReqHeaders() {
        //随机数
        String nonce = RandomUtil.randomNumbers(10);
        //当前时间
        String curTime = String.valueOf((System.currentTimeMillis() / 1000L));
        // CheckSum = sha1(AppSecret + Nonce + CurTime)
        String checkSumInput = smsProperties.getAppSecret() + nonce + curTime;
        Digester sha1 = new Digester(DigestAlgorithm.SHA1);
        String checkSum = sha1.digestHex(checkSumInput);
        Map<String, String> headMap = new HashMap<>(16);
        headMap.put("CheckSum", checkSum);
        headMap.put("AppKey", smsProperties.getAppKey());
        headMap.put("Nonce", nonce);
        headMap.put("CurTime", curTime);
        headMap.put("Content-Type", "application/x-www-form-urlencoded");
        return headMap;
    }
}
