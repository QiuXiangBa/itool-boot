package cn.org.itool.open.template;

import cn.hutool.crypto.digest.HMac;
import cn.hutool.crypto.digest.HmacAlgorithm;
import cn.org.itool.open.service.OpenSignService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Objects;

@Log4j2
@Component
public class OpenSignTemplate {

    private final OpenSignService openSignService;

    public OpenSignTemplate(@Autowired(required = false) OpenSignService openSignService)  throws Exception  {
        if(Objects.isNull(openSignService)){
            throw new Exception("IOC容器中没有 cn.org.itool.open.service.OpenSignService 的 Bean 对象");
        }
        this.openSignService = openSignService;
    }

    public String signSecret(String appId){
        return openSignService.signSecret(appId);
    }


    public boolean signUsed(String sign, Long signExpirationTime){
        return openSignService.signUsed(sign, signExpirationTime);
    }

    /**
     * 生成签名
     */
    public static String generateSign(String signSecret, String signContent) {
        // 签名算法
        HMac hmac = new HMac(HmacAlgorithm.HmacSHA256, signSecret.getBytes(StandardCharsets.UTF_8));

        // 生成签名
        return hmac.digestHex(signContent, StandardCharsets.UTF_8);
    }

    /**
     * 校验签名
     */
    public static boolean validateSign(String signSecret, String signContent, String sign) {
        // 签名算法
        HMac hmac = new HMac(HmacAlgorithm.HmacSHA256, signSecret.getBytes(StandardCharsets.UTF_8));

        // 生成签名
        String generateSign = hmac.digestHex(signContent, StandardCharsets.UTF_8);

        // 校验签名
        return generateSign.equals(sign);
    }
}
