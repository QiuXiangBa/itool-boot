package cn.org.itool.oss.po;

import lombok.Data;

import java.io.Serializable;

/**
 * sts token
 *
 * @author 祥霸
 * @version 1.1.6
 */
@Data
public class StsTokenInfo implements Serializable {
    private String accessKeyId;
    private String accessKeySecret;
    private String securityToken;

    /**
     * 过期时间，单位:s
     */
    private Long expiration;
}
