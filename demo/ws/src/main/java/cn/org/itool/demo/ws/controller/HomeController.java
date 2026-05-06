package cn.org.itool.demo.ws.controller;

import cn.org.itool.common.resp.Out;
import cn.org.itool.demo.ws.vo.HelloVO;
import cn.org.itool.ws.framework.annotation.CommandMapping;
import cn.org.itool.ws.framework.annotation.Handler;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Handler
@RestController
public class HomeController {

    @RequestMapping("/health/status")
    public String health() {
        return "200";
    }

    @CommandMapping("/api/home/hello")
    public Out<String> home(@RequestBody @Validated HelloVO helloVO) {
        return Out.success("hi, ");
    }
}
