package cn.org.itool.demo.service.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户信息
 */
@Data
public class UserInfoDTO implements Serializable {
    private Integer id;

    private String userId;

    private String userToken;
}