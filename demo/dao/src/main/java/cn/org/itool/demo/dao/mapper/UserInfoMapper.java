package cn.org.itool.demo.dao.mapper;

import cn.org.itool.demo.dao.po.UserInfo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

public interface UserInfoMapper extends BaseMapper<UserInfo> {
    default UserInfo getByToken(String token) {
        LambdaQueryWrapper<UserInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserInfo::getUserToken, token);
        return this.selectOne(wrapper);
    }

    default UserInfo getByUserId(String userId) {
        LambdaQueryWrapper<UserInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserInfo::getUserId, userId);
        return this.selectOne(wrapper);
    }

    default UserInfo getByAccount(String account) {
        LambdaQueryWrapper<UserInfo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserInfo::getAccount, account);
        return this.selectOne(wrapper);
    }
}