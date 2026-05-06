package cn.org.itool.sms.strategy.impl;

import cn.org.itool.common.constent.CodeEnum;
import cn.org.itool.common.exception.BizException;
import cn.org.itool.common.utils.ObjectJsonUtil;
import cn.org.itool.sms.config.SmsProperties;
import cn.org.itool.sms.constant.SmsEnginEnums;
import cn.org.itool.sms.req.AuthCodeReq;
import cn.org.itool.sms.req.VerifyAuthCodeReq;
import cn.org.itool.sms.resp.AutoCodeResp;
import cn.org.itool.sms.resp.VerifyAuthCodeResp;
import cn.org.itool.sms.strategy.SmsStrategy;
import com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeResponse;
import com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeResponseBody;
import com.aliyun.tea.TeaException;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


/**
 * 阿里云短信服务的实现.
 *
 * @author 祥霸
 * @version 1.0.0
 */
@Slf4j
@Service
public class AliYunSmsStrategyImpl implements SmsStrategy {

    @Override
    public SmsEnginEnums engin() {
        return SmsEnginEnums.ALI_YUN;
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
     * {
     *   "Message": "OK",
     *   "Model": {
     *     "RequestId": "9483b57b-6216-46ec-b05b-342be0afe9b2",
     *     "BizId": "968603910836776665^0"
     *   },
     *   "Code": "OK",
     *   "Success": true
     * }
     * {
     *   "RequestId": "9AA2903F-1D07-505C-B137-E694A470F90A",
     *   "HostId": "dypnsapi.aliyuncs.com",
     *   "Code": "biz.FREQUENCY",
     *   "Message": "check frequency failed",
     *   "Recommend": "<a href="https://api.aliyun.com/troubleshoot?q=biz.FREQUENCY&product=Dypnsapi&requestId=9AA2903F-1D07-505C-B137-E694A470F90A">...</a>"
     * }
     */
    public AutoCodeResp sendAuthCode(AuthCodeReq dto) {
        com.aliyun.teaopenapi.Client client = this.createClient();

        com.aliyun.teaopenapi.models.Params apiSendSmsVerifyCodeInfo = this.createApiSendSmsVerifyCodeInfo();

        com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeRequest sendSmsVerifyCodeRequest = new com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeRequest();

        sendSmsVerifyCodeRequest.setSignName(smsProperties.getSignName());
        sendSmsVerifyCodeRequest.setTemplateCode(smsProperties.getAuthCodeTemplateId());
        sendSmsVerifyCodeRequest.setPhoneNumber(dto.getMobile());

        if(StringUtils.isBlank(dto.getAuthCode())){
            throw new BizException(CodeEnum.PARAMS_BAD, "authCode is null");
        }
        if(StringUtils.isBlank(dto.getAuthCodeParamName())){
            throw new BizException(CodeEnum.PARAMS_BAD, "authCodeParamName is null");
        }

        Map<String, String> params = new HashMap<>();
        params.put(dto.getAuthCodeParamName(), dto.getAuthCode());

        // query params
        java.util.Map<String, Object> queries = new java.util.HashMap<>();
        queries.put("PhoneNumber", dto.getMobile());
        queries.put("SignName", smsProperties.getSignName());
        queries.put("TemplateCode", smsProperties.getAuthCodeTemplateId());
        queries.put("TemplateParam", ObjectJsonUtil.toJson(params));
        // runtime options
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();

        try {
            com.aliyun.teaopenapi.models.OpenApiRequest request = new com.aliyun.teaopenapi.models.OpenApiRequest()
                    .setQuery(com.aliyun.openapiutil.Client.query(queries));

            Map<String, ?> map = client.callApi(apiSendSmsVerifyCodeInfo, request, runtime);
            Map<String, ?> body =  (Map<String, ?>) map.get("body");
            String code = (String) body.get("Code");
            AutoCodeResp resp = new AutoCodeResp();
            if("OK".equals(code)) {
                resp.setSuccess(true);
            } else {
                String message = (String) map.get("Message");
                resp.setErrorMsg(message);
            }
            return resp;
        } catch (Exception _error) {
            log.error("AliYunSmsStrategyImpl#sendAuthCode | params:{}", ObjectJsonUtil.toJson(dto));
            log.error("AliYunSmsStrategyImpl#sendAuthCode | ", _error);
            throw new BizException(CodeEnum.ERROR, "验证发送失败");
        }
    }

    /**
     * 验证短信验证码
     * {
     *   "RequestId": "DBC9D71C-8121-5D7A-804F-FA0C8A71C2AE",
     *   "HostId": "dypnsapi.aliyuncs.com",
     *   "Code": "isv.ValidateFail",
     *   "Message": "验证失败",
     *   "Recommend": "<a href="https://api.aliyun.com/troubleshoot?q=isv.ValidateFail&product=Dypnsapi&requestId=DBC9D71C-8121-5D7A-804F-FA0C8A71C2AE">...</a>"
     * }
     */
    public VerifyAuthCodeResp verifyAuthCode(VerifyAuthCodeReq dto) {

        com.aliyun.dypnsapi20170525.Client client = this.createClientV2();
        com.aliyun.dypnsapi20170525.models.CheckSmsVerifyCodeRequest checkSmsVerifyCodeRequest = new com.aliyun.dypnsapi20170525.models.CheckSmsVerifyCodeRequest()
                .setPhoneNumber(dto.getMobile())
                .setVerifyCode(dto.getAuthCode());
        com.aliyun.teautil.models.RuntimeOptions runtime = new com.aliyun.teautil.models.RuntimeOptions();
        try {
            // 复制代码运行请自行打印 API 的返回值
            client.checkSmsVerifyCodeWithOptions(checkSmsVerifyCodeRequest, runtime);
        } catch (TeaException error) {
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            // 错误 message
            System.out.println(error.getMessage());
            // 诊断地址
            System.out.println(error.getData().get("Recommend"));
            com.aliyun.teautil.Common.assertAsString(error.message);
        } catch (Exception _error) {
            TeaException error = new TeaException(_error.getMessage(), _error);
            // 此处仅做打印展示，请谨慎对待异常处理，在工程项目中切勿直接忽略异常。
            // 错误 message
            System.out.println(error.getMessage());
            // 诊断地址
            System.out.println(error.getData().get("Recommend"));
            com.aliyun.teautil.Common.assertAsString(error.message);
        }

        return null;
    }

    public com.aliyun.teaopenapi.models.Params createApiSendSmsVerifyCodeInfo() {
        return new com.aliyun.teaopenapi.models.Params()
                // 接口名称
                .setAction("SendSmsVerifyCode")
                // 接口版本
                .setVersion("2017-05-25")
                // 接口协议
                .setProtocol("HTTPS")
                // 接口 HTTP 方法
                .setMethod("POST")
                .setAuthType("AK")
                .setStyle("RPC")
                // 接口 PATH
                .setPathname("/")
                // 接口请求体内容格式
                .setReqBodyType("json")
                // 接口响应体内容格式
                .setBodyType("json");
    }

    public com.aliyun.teaopenapi.Client createClient() {
        // 工程代码泄露可能会导致 AccessKey 泄露，并威胁账号下所有资源的安全性。以下代码示例仅供参考。
        // 建议使用更安全的 STS 方式，更多鉴权访问方式请参见：https://help.aliyun.com/document_detail/378657.html。
        com.aliyun.teaopenapi.models.Config config = new com.aliyun.teaopenapi.models.Config()
                .setType("access_key")
                // 必填，请确保代码运行环境设置了环境变量 ALIBABA_CLOUD_ACCESS_KEY_ID。
                .setAccessKeyId(smsProperties.getAppKey())
                // 必填，请确保代码运行环境设置了环境变量 ALIBABA_CLOUD_ACCESS_KEY_SECRET。
                .setAccessKeySecret(smsProperties.getAppSecret());
        // Endpoint 请参考 https://api.aliyun.com/product/Dypnsapi
        config.endpoint = "dypnsapi.aliyuncs.com";
        try {
            return new com.aliyun.teaopenapi.Client(config);
        } catch (Exception e){
            log.error("AliYunSmsStrategyImpl#createClient | ", e);
            throw new BizException(CodeEnum.ERROR, "创建签名失败");
        }

    }

    /**
     * 使用AK&SK初始化账号Client
     */
    public com.aliyun.dypnsapi20170525.Client createClientV2() {
        // 工程代码泄露可能会导致 AccessKey 泄露，并威胁账号下所有资源的安全性。以下代码示例仅供参考。
        // 建议使用更安全的 STS 方式，更多鉴权访问方式请参见：https://help.aliyun.com/document_detail/378657.html。
        com.aliyun.teaopenapi.models.Config config = new com.aliyun.teaopenapi.models.Config()
                // 必填，请确保代码运行环境设置了环境变量 ALIBABA_CLOUD_ACCESS_KEY_ID。
                .setType("access_key")
                // 必填，请确保代码运行环境设置了环境变量 ALIBABA_CLOUD_ACCESS_KEY_ID。
                .setAccessKeyId(smsProperties.getAppKey())
                // 必填，请确保代码运行环境设置了环境变量 ALIBABA_CLOUD_ACCESS_KEY_SECRET。
                .setAccessKeySecret(smsProperties.getAppSecret());
        // Endpoint 请参考 https://api.aliyun.com/product/Dypnsapi
        config.endpoint = "dypnsapi.aliyuncs.com";

        try {
            return new com.aliyun.dypnsapi20170525.Client(config);
        } catch (Exception e){
            log.error("AliYunSmsStrategyImpl#createClientV2 | ", e);
            throw new BizException(CodeEnum.ERROR, "创建签名失败");
        }
    }
}
