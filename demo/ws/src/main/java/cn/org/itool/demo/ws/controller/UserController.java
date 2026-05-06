package cn.org.itool.demo.ws.controller;

import cn.org.itool.common.context.RequestContext;
import cn.org.itool.common.resp.Out;
import cn.org.itool.demo.service.UserInfoService;
import cn.org.itool.demo.service.dto.UserInfoDTO;
import cn.org.itool.demo.ws.convert.UserInfoConvert;
import cn.org.itool.demo.ws.vo.UserInfoVO;
import cn.org.itool.demo.ws.vo.WsVO;
import cn.org.itool.ws.WsService;
import cn.org.itool.ws.pojo.Auth;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Resource
    private UserInfoService userInfoService;

    @Resource
    private WsService wsService;

    @GetMapping("/api/user/userId")
    public Out<UserInfoVO> userId(){
        String userId = RequestContext.getUserId();
        return Out.success(UserInfoConvert.INSTANCE.toVO(userInfoService.getByUserId(userId)));
    }

    @GetMapping("/api/user/getWsAuth")
    public Out<WsVO> getWsAuth() throws Exception {
        String userId = RequestContext.getUserId();
        UserInfoDTO dto = userInfoService.getByUserId(userId);
        String groupName = "itooldemo";
        Auth auth = new Auth();
        auth.setToken(dto.getUserToken());
        auth.setGroupName(groupName);
        String wsUrl = wsService.getWsUrl(auth);
        WsVO wsVO = new WsVO();
        wsVO.setWs(wsUrl);
        return Out.success(wsVO);
    }
}
