package cn.org.itool.ws.pojo;

import lombok.Data;

import java.io.Serializable;

/**
 * @author 祥霸
 * @since 1.0.0
 */
@Data
public class Auth implements Serializable {

    /**
     * 用户 token
     */
    private String token;

    /**
     * channel group name
     */
    private String groupName;
}
