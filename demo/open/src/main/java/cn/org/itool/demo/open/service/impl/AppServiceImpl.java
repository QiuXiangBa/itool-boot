package cn.org.itool.demo.open.service.impl;

import cn.org.itool.demo.open.service.AppService;
import org.springframework.stereotype.Service;

@Service
public class AppServiceImpl implements AppService {
    @Override
    public String signSecret(String appId) {
        return "123";
    }

    @Override
    public boolean signUsed(String sign, Long signExpirationTime) {
        return false;
    }
}
