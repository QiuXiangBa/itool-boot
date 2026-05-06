package cn.org.itool.demo.web.controller;

import cn.org.itool.common.context.RequestContext;
import cn.org.itool.common.resp.Out;
import cn.org.itool.demo.service.UserInfoService;
import cn.org.itool.demo.service.dto.UserInfoDTO;
import cn.org.itool.demo.web.convert.UserInfoConvert;
import cn.org.itool.demo.web.vo.UserInfoVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Resource
    private UserInfoService userInfoService;

    @GetMapping("/api/user/userId")
    public Out<UserInfoVO> userId(){
        String userId = RequestContext.getUserId();
        return Out.success(UserInfoConvert.INSTANCE.toVO(userInfoService.getByUserId(userId)));
    }
}
