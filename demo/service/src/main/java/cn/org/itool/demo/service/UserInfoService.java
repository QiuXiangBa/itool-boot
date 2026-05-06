package cn.org.itool.demo.service;

import cn.org.itool.demo.service.dto.UserInfoDTO;

public interface UserInfoService {
    UserInfoDTO getByUserId(String userId);

    UserInfoDTO getByAccount(String account);


    UserInfoDTO cacheByToken(String token);

    String create(String account);
}
