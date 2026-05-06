package cn.org.itool.oss.strategy.impl;

import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.org.itool.oss.config.OssProperties;
import cn.org.itool.oss.constant.OssEnginEnums;
import cn.org.itool.oss.convert.StsTokenInfoConvert;
import cn.org.itool.oss.po.StsTokenInfo;
import cn.org.itool.oss.strategy.OssStrategy;
import cn.org.itool.oss.utils.ExcelUtils;
import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.OSSObject;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;
import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.IAcsClient;
import com.aliyuncs.auth.sts.AssumeRoleRequest;
import com.aliyuncs.auth.sts.AssumeRoleResponse;
import com.aliyuncs.profile.DefaultProfile;
import jakarta.annotation.Resource;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Log4j2
@Service
public class AliOssStrategyImpl implements OssStrategy {
    @Resource
    private OssProperties ossProperties;

    @Override
    public OssEnginEnums engin() {
        return OssEnginEnums.ALI_YUN;
    }

    @Override
    public String upload(String base64, String objectName){
        // 将Base64字符串解码为字节数组
        byte[] imageBytes = Base64.getDecoder().decode(base64);

        return this.upload(imageBytes, objectName);
    }

    @Override
    public String upload( byte[] bytes, String objectName){
        // 创建OSSClient实例。
        OSS ossClient = this.client();

        // 创建PutObjectRequest对象。
        PutObjectRequest putObjectRequest = new PutObjectRequest(ossProperties.getBucketName(), objectName, new ByteArrayInputStream(bytes));

        // 如果需要上传时设置存储类型和访问权限，请参考以下示例代码。
        // ObjectMetadata metadata = new ObjectMetadata();
        // metadata.setHeader(OSSHeaders.OSS_STORAGE_CLASS, StorageClass.Standard.toString());
        // metadata.setObjectAcl(CannedAccessControlList.Private);
        // putObjectRequest.setMetadata(metadata);

        // 设置该属性可以返回response。如果不设置，则返回的response为空。
        putObjectRequest.setProcess("true");
        // 上传字符串。
        PutObjectResult result = ossClient.putObject(putObjectRequest);
        // 如果上传成功，则返回200。
        return result.getResponse().getUri();
    }

    /**
     * 下载excel 文件
     * @param objectName 文件路径
     * @return {@link List <List<Object>>}
     */
    public <T> Map<String, List<T>> downloadExcel(String objectName, Class<T> clazz) throws IOException {
        OSS ossClient = this.client();
        // ossObject包含文件所在的存储空间名称、文件名称、文件元信息以及一个输入流。
        OSSObject ossObject = ossClient.getObject(ossProperties.getBucketName(), objectName);

        // 读取文件内容。
        InputStream inputStream = ossObject.getObjectContent();
        ExcelReader reader = ExcelUtil.getReader(inputStream);

        List<String> sheetNames = reader.getSheetNames();
        Map<String, List<T>> map = new LinkedHashMap<>();
        for (String sheetName : sheetNames) {
            reader.setSheet(sheetName);
            List<Map<String,Object>> readAllMap = reader.readAll();
            // ossObject对象使用完毕后必须关闭，否则会造成连接泄漏，导致请求无连接可用，程序无法正常工作。
            map.put(sheetName, ExcelUtils.toList(readAllMap, clazz));
        }
        reader.close();
        ossObject.close();
        return map;
    }

    public StsTokenInfo ossStsTokenPut(String dir) {
        if (StrUtil.isEmpty(dir)) {
            return null;
        }
        //common 为 oss 下建立的通用目录， 为前端不需要权限隔离的情况下。 上传图片的目录
        String policy = "{\n" +
                "    \"Version\": \"1\", \n" +
                "    \"Statement\": [\n" +
                "        {\n" +
                "            \"Action\": [\n" +
                "                \"oss:PutObject\"\n" +
                "            ], \n" +
                "            \"Resource\": [\n" +
                "                \"acs:oss:*:*:"+ossProperties.getBucketName()+"/"+ dir +"/*\" \n" +
                "            ], \n" +
                "            \"Effect\": \"Allow\"\n" +
                "        }\n" +
                "    ]\n" +
                "}";

        return ossStsToken(policy);
    }

    public StsTokenInfo ossStsTokenPutFull(String path) {
        if (StrUtil.isEmpty(path)) {
            return null;
        }
        //common 为 oss 下建立的通用目录， 为前端不需要权限隔离的情况下。 上传图片的目录
        String policy = "{\n" +
                "    \"Version\": \"1\", \n" +
                "    \"Statement\": [\n" +
                "        {\n" +
                "            \"Action\": [\n" +
                "                \"oss:PutObject\"\n" +
                "            ], \n" +
                "            \"Resource\": [\n" +
                "                \"acs:oss:*:*:"+ossProperties.getBucketName()+"/"+ path + "\" \n" +
                "            ], \n" +
                "            \"Effect\": \"Allow\"\n" +
                "        }\n" +
                "    ]\n" +
                "}";

        return ossStsToken(policy);
    }

    private StsTokenInfo ossStsToken(String policy) {

        if(StrUtil.isBlank(policy)) {
            return null;
        }

        //构建一个阿里云客户端，用于发起请求。
        //构建阿里云客户端时需要设置AccessKey ID和AccessKey Secret。
        DefaultProfile profile = DefaultProfile.getProfile(
                ossProperties.getRegionId(),
                ossProperties.getAccessKeyId(),
                ossProperties.getAccessSecret()
        );
        IAcsClient client = new DefaultAcsClient(profile);

        //构造请求，设置参数。关于参数含义和设置方法，请参见《API参考》。
        AssumeRoleRequest request = new AssumeRoleRequest();
        request.setRoleArn(ossProperties.getRoleArn());
        request.setRoleSessionName(ossProperties.getRoleSessionName());
        request.setDurationSeconds(Long.parseLong(String.valueOf(ossProperties.getStsExpiration())));

        request.setPolicy(policy);
        // 发起请求，并得到响应。
        try {
            AssumeRoleResponse response = client.getAcsResponse(request);
            return StsTokenInfoConvert.INSTANCE.toPO(
                    response.getCredentials().getAccessKeyId(),
                    response.getCredentials().getAccessKeySecret(),
                    response.getCredentials().getSecurityToken(),
                    ossProperties.getStsExpiration()
            );
        } catch (Exception e) {
            log.error("ossStsToken | ", e);
        }

        return null;
    }


    private OSS client() {
        return new OSSClientBuilder().build(ossProperties.getEndpoint(), ossProperties.getAccessKeyId(), ossProperties.getAccessSecret());
    }
}
