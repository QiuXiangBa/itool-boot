package cn.org.itool.oss.strategy.impl;

import cn.org.itool.oss.config.OssProperties;
import cn.org.itool.oss.constant.OssEnginEnums;
import cn.org.itool.oss.strategy.OssStrategy;
import com.qcloud.cos.COSClient;
import com.qcloud.cos.ClientConfig;
import com.qcloud.cos.auth.BasicCOSCredentials;
import com.qcloud.cos.auth.COSCredentials;
import com.qcloud.cos.http.HttpProtocol;
import com.qcloud.cos.model.ObjectMetadata;
import com.qcloud.cos.model.PutObjectRequest;
import com.qcloud.cos.model.PutObjectResult;
import com.qcloud.cos.region.Region;
import jakarta.annotation.Resource;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.util.Base64;


@Log4j2
@Service
public class TenOssStrategyImpl implements OssStrategy {

    @Resource
    private OssProperties ossProperties;

    @Override
    public OssEnginEnums engin() {
        return OssEnginEnums.TENCENT_YUN;
    }

    @Override
    public String upload(String base64, String objectName) {
        // 将Base64字符串解码为字节数组
        byte[] imageBytes = Base64.getDecoder().decode(base64);

        return this.upload(imageBytes, objectName);
    }

    @Override
    public String upload( byte[] bytes, String objectName) {

        PutObjectRequest putObjectRequest = new PutObjectRequest(ossProperties.getBucketName(), objectName, new ByteArrayInputStream(bytes), null);
        // 创建OSSClient实例。
        PutObjectResult putObjectResult = this.cosClient().putObject(putObjectRequest);

        return "";
    }

    private COSClient cosClient(){
        // 1 初始化用户身份信息（secretId, secretKey）。
        // SECRETID 和 SECRETKEY 请登录访问管理控制台 https://console.cloud.tencent.com/cam/capi 进行查看和管理
        String secretId = ossProperties.getAccessKeyId();//用户的 SecretId，建议使用子账号密钥，授权遵循最小权限指引，降低使用风险。子账号密钥获取可参见 https://cloud.tencent.com/document/product/598/37140
        String secretKey = ossProperties.getAccessSecret();//用户的 SecretKey，建议使用子账号密钥，授权遵循最小权限指引，降低使用风险。子账号密钥获取可参见 https://cloud.tencent.com/document/product/598/37140
        COSCredentials cred = new BasicCOSCredentials(secretId, secretKey);
        // 2 设置 bucket 的地域, COS 地域的简称请参见 https://cloud.tencent.com/document/product/436/6224
        // clientConfig 中包含了设置 region, https(默认 http), 超时, 代理等 set 方法, 使用可参见源码或者常见问题 Java SDK 部分。
        Region region = new Region(ossProperties.getEndpoint());
        ClientConfig clientConfig = new ClientConfig(region);
        // 这里建议设置使用 https 协议
        // 从 5.6.54 版本开始，默认使用了 https
        clientConfig.setHttpProtocol(HttpProtocol.https);
        // 3 生成 cos 客户端。
        return new COSClient(cred, clientConfig);
    }


}
