package cn.org.itool.demo.service.impl;

import cn.org.itool.cache.IToolCache;
import cn.org.itool.cache.manager.IToolCacheManager;
import cn.org.itool.demo.dao.mapper.UserInfoMapper;
import cn.org.itool.demo.dao.po.UserInfo;
import cn.org.itool.demo.service.UserInfoService;
import cn.org.itool.demo.service.biz.BizUserInfoMapper;
import cn.org.itool.demo.service.convert.UserInfoConvert;
import cn.org.itool.demo.service.dto.UserInfoDTO;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class UserInfoServiceImpl implements UserInfoService {

    @Resource
    private UserInfoMapper userInfoMapper;

    @Resource
    private BizUserInfoMapper bizUserInfoMapper;


    @Resource
    private IToolCacheManager iToolCacheManager;

    /**
     * key : token
     */
    private IToolCache<String, UserInfoDTO> userInfoByTokenCache;

    @PostConstruct
    private void init(){
        this.userInfoByTokenCache = this.iToolCacheManager.getOrCreateCache("cache:biz:user.info.by.token:", this::load);
    }

    @Override
    public UserInfoDTO getByUserId(String userId) {
        return UserInfoConvert.INSTANCE.toDTO(userInfoMapper.getByUserId(userId));
    }

    @Override
    public UserInfoDTO getByAccount(String account) {
        return UserInfoConvert.INSTANCE.toDTO(userInfoMapper.getByAccount(account));
    }

    @Override
    public UserInfoDTO cacheByToken(String token){
        return userInfoByTokenCache.get(token);
    }

    @Override
    public String create(String account){
        UserInfo po = userInfoMapper.getByAccount(account);
        if(Objects.isNull(po)){
            return bizUserInfoMapper.syncCreate(account);
        }
        return po.getUserId();
    }

    private UserInfoDTO load(String token){
        return UserInfoConvert.INSTANCE.toDTO(userInfoMapper.getByToken(token));
    }
}
