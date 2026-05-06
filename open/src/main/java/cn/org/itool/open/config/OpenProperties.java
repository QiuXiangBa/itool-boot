package cn.org.itool.open.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author 祥霸
 * @since 1.0.8
 */
@Data
@ConfigurationProperties(
        prefix = "i-tool.open"
)
public class OpenProperties {
    /**
     * sign 的 head名
     */
    private String headSignName = "_ulSign";

    /**
     * appId 的 form table 名
     */
    private String appIdName = "appId";

    /**
     * signTimestamp 的 form table 名
     */
    private String signTimestampName = "signTimestamp";


    /**
     * 排除的校验签名的uri
     */
    private List<String> excludePath = List.of("/");

    /**
     * 签名过期时间，单位:ms
     */
    private Long signExpirationTime = 1000 * 60 * 5L;

}
