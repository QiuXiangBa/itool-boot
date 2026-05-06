package cn.org.itool.demo.ws.controller;

import cn.org.itool.common.resp.Out;
import cn.org.itool.demo.service.UserInfoService;
import cn.org.itool.demo.service.dto.UserInfoDTO;
import cn.org.itool.demo.ws.vo.AccountVO;
import cn.org.itool.demo.ws.vo.TokenVO;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class LoginController {

    @Resource
    private UserInfoService userInfoService;

    @PostMapping("/open/login")
    public Out<TokenVO> login(@Validated@RequestBody AccountVO vo) {
        TokenVO out = new TokenVO();
        UserInfoDTO user = userInfoService.getByAccount(vo.getAccount());
        if(Objects.isNull(user)){
            String userId = userInfoService.create(vo.getAccount());
            user = userInfoService.getByUserId(userId);
        }
        out.setToken(user.getUserToken());
        return Out.success(out);
    }
}
