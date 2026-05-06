package cn.org.itool.demo.web.service.impl;

import cn.org.itool.demo.service.UserInfoService;
import cn.org.itool.demo.service.dto.UserInfoDTO;
import cn.org.itool.demo.web.service.LogService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class LogServiceImpl implements LogService {

    @Resource
    private UserInfoService userInfoService;

    @Override
    public String getUserIdByToken(String token) {
        UserInfoDTO dto = userInfoService.cacheByToken(token);
        if(Objects.isNull(dto)){
            return null;
        }
        return dto.getUserId();
    }
}
