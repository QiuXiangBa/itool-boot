package cn.org.itool.demo.service.biz;

import cn.hutool.core.util.IdUtil;
import cn.org.itool.demo.dao.mapper.UserInfoMapper;
import cn.org.itool.demo.dao.po.UserInfo;
import com.baomidou.lock.annotation.Lock4j;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class BizUserInfoMapper extends ServiceImpl<UserInfoMapper, UserInfo> {

    @Resource
    private UserInfoMapper userInfoMapper;

    @Lock4j(name = "userInfo.create", keys = {"#account"})
    public String syncCreate(String account){
        UserInfo po = userInfoMapper.getByAccount(account);
        if(Objects.nonNull(po)){
            return po.getUserId();
        }
        po = new UserInfo();
        String userId = IdUtil.simpleUUID();
        po.setUserId(userId);
        po.setAccount(account);
        po.setUserToken(IdUtil.simpleUUID());
        userInfoMapper.insert(po);
        return po.getUserId();
    }
}
