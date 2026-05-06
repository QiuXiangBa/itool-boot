package cn.org.itool.oss.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author 祥霸
 * @since 1.0.1
 */
@Data
@ConfigurationProperties(
        prefix = "i-tool.oss"
)
public class OssProperties {

    /**
     * 1-阿里云; 2-腾讯云
     */
    private Integer engin;

    private String regionId;

    private String accessKeyId;

    private String accessSecret;

    private String endpoint;

    private String bucketName;

    /**
     * 过期时间：单位s
     */
    private Long stsExpiration = 1800L;

    /**
     * RAM角色的RamRoleArn（阿里云）
     */
    private String roleArn;

    /**
     * 自定义角色会话名称，用来区分不同的令牌（阿里云）
     */
    private String roleSessionName;

}
